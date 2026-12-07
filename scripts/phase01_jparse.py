#!/usr/bin/env python3
"""String/comment-aware Java class-declaration scanner (stdlib only).

parse_decls(text) -> list of Decl(name, parents, start, end, indent),
start/end are 0-based line indices of the header line and closing brace line.
"""
import re
from dataclasses import dataclass

@dataclass
class Decl:
    name: str
    parents: tuple
    start: int
    end: int
    indent: str

DECL_RE = re.compile(r'\b(?:class|interface|enum)\s+(\w+)')

def parse_decls(text):
    n = len(text)
    decls = []
    stack = []          # (name, depth_before_open, header_line, header_idx)
    depth = 0
    state = 'code'      # code, line_comment, block_comment, string, char
    pending = None      # (name, line, indent, header_idx)
    headers = []        # (name, line, indent) consumed flags via index
    line = 0
    j = 0
    while j < n:
        ch = text[j]
        nxt = text[j+1] if j + 1 < n else ''
        if state == 'line_comment':
            if ch == '\n':
                line += 1
                state = 'code'
            j += 1
            continue
        if state == 'block_comment':
            if ch == '*' and nxt == '/':
                state = 'code'
                j += 2
                continue
            if ch == '\n':
                line += 1
            j += 1
            continue
        if state == 'string':
            if ch == '\\':
                j += 2
                continue
            if ch == '"':
                state = 'code'
            if ch == '\n':
                line += 1
            j += 1
            continue
        if state == 'char':
            if ch == '\\':
                j += 2
                continue
            if ch == "'":
                state = 'code'
            if ch == '\n':
                line += 1
            j += 1
            continue
        # code state
        if ch == '/' and nxt == '/':
            state = 'line_comment'
            j += 2
            continue
        if ch == '/' and nxt == '*':
            state = 'block_comment'
            j += 2
            continue
        if ch == '"':
            state = 'string'
            j += 1
            continue
        if ch == "'":
            state = 'char'
            j += 1
            continue
        m = DECL_RE.match(text, j)
        if m and (j == 0 or not (text[j-1].isalnum() or text[j-1] in '_.\'"')):
            name = m.group(1)
            ls = text.rfind('\n', 0, j) + 1
            prefix = text[ls:j]
            ws = re.match(r'\s*', prefix)
            indent = ws.group(0) if ws else ''
            # header must be the first thing on the line (only modifiers/annotations before)
            if prefix.strip() == '' or re.fullmatch(r'[\w\s.@,\[\]"]*', prefix):
                pending = (name, line, indent, len(headers))
                headers.append([name, line, indent, False])
            j = m.end()
            continue
        if ch == '{':
            if pending is not None:
                nm, hl, hind, hi = pending
                stack.append((nm, depth, hl, hi))
                headers[hi][3] = True
                pending = None
            depth += 1
            j += 1
            continue
        if ch == '}':
            depth -= 1
            if stack and depth <= stack[-1][1]:
                nm, d0, hl, hi = stack.pop()
                hline = headers[hi][1]
                hind = headers[hi][2]
                # end line = current line (line of '}')
                # but '}' may be mid-line; closing line is `line`
                decls.append(Decl(nm, tuple(s[0] for s in stack), hl, line, hind))
                # consume header so a later '{' doesn't re-pair
                headers[hi][0] = None
            j += 1
            continue
        if ch == '\n':
            line += 1
        j += 1
    return decls

if __name__ == '__main__':
    import sys, pathlib
    p = sys.argv[1]
    ds = parse_decls(pathlib.Path(p).read_text())
    print(len(ds), "decls")
    for d in ds[:20]:
        print(f"  {d.name} parents={d.parents} lines {d.start+1}-{d.end+1} ind={len(d.indent)}")
