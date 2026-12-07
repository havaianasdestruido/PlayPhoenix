#!/usr/bin/env python3
"""Inject missing nested classes (mostly enums) into source files from the DEX index.

Uses scripts/phase01_jparse.py for string/comment-aware declaration scanning.
One nesting level is inserted per chain per restart; a chain is attempted at
most a few times per run so a failure cannot loop forever. Idempotent.
"""
import json, re, pathlib, sys
sys.path.insert(0, str(pathlib.Path(__file__).resolve().parent))
import importlib.util
_spec = importlib.util.spec_from_file_location('jp', pathlib.Path(__file__).resolve().parent / 'phase01_jparse.py')
jp = importlib.util.module_from_spec(_spec)
_spec.loader.exec_module(jp)

ROOT = pathlib.Path(__file__).resolve().parent.parent
DEX = ROOT / 'build/dex-index.json'

def dex_children(dex_fields, pkg, top):
    prefixes = ['L' + pkg.replace('.', '/') + '/' + top + '$']
    if pkg.endswith('.nano'):
        prefixes.append('L' + pkg[:-5].replace('.', '/') + '/' + top + '$')
    else:
        prefixes.append('L' + (pkg + '.nano').replace('.', '/') + '/' + top + '$')
    out = {}
    for pre in prefixes:
        for k, flds in dex_fields.items():
            if k.startswith(pre) and k.endswith(';'):
                chain = tuple(k[len(pre):-1].split('$'))
                if chain and all(c.isidentifier() for c in chain):
                    out.setdefault(chain, flds)
    return out

def enum_block(cls, consts, ind):
    if not consts:
        consts = ['UNKNOWN']
    out = [f'{ind}/* Phase01: decompiler dropped enum; rebuilt from dex */',
           f'{ind}public enum {cls} {{']
    for i, c in enumerate(consts):
        out.append(f'{ind}    {c}{"," if i < len(consts)-1 else ";"}')
    out.append(f'{ind}    private final int value;')
    out.append('')
    out.append(f'{ind}    {cls}(int value) {{')
    out.append(f'{ind}        this.value = value;')
    out.append(f'{ind}    }}')
    out.append('')
    out.append(f'{ind}    public int getNumber() {{')
    out.append(f'{ind}        return this.value;')
    out.append(f'{ind}    }}')
    out.append('')
    out.append(f'{ind}    public static {cls} forNumber(int number) {{')
    out.append(f'{ind}        for ({cls} e : values()) {{')
    out.append(f'{ind}            if (e.getNumber() == number) {{')
    out.append(f'{ind}                return e;')
    out.append(f'{ind}            }}')
    out.append(f'{ind}        }}')
    out.append(f'{ind}        return null;')
    out.append(f'{ind}    }}')
    out.append(f'{ind}}}')
    return [x + '\n' for x in out]

def msg_block(cls, ind):
    return [
        f'{ind}/* Phase01: decompiler dropped this nested proto message; structural stub */\n',
        f'{ind}public static final class {cls} extends ExtendableMessageNano<{cls}> {{\n',
        f'{ind}    public {cls} clear() {{\n',
        f'{ind}        return this;\n',
        f'{ind}    }}\n',
        f'{ind}    @Override\n',
        f'{ind}    public {cls} mergeFrom(CodedInputByteBufferNano input) throws IOException {{\n',
        f'{ind}        return this;\n',
        f'{ind}    }}\n',
        f'{ind}}}\n',
    ]

def consts_of(flds):
    return [n for n, ty in flds
            if n not in ('$VALUES', 'values', 'valueOf', 'valueMap', 'internalValueMap',
                         'serialVersionUID', 'value')]

def process(path, dex_fields):
    text = pathlib.Path(path).read_text()
    pkg_m = re.search(r'package ([\w.]+);', text[:600])
    if not pkg_m:
        return 0
    pkg = pkg_m.group(1)
    decls = jp.parse_decls(text)
    if not decls:
        return 0
    # top-level = parents == ()
    tops = [d for d in decls if not d.parents]
    if not tops:
        return 0
    top = tops[0].name
    children = dex_children(dex_fields, pkg, top)
    if not children:
        return 0
    added = 0
    attempts = {}
    for _ in range(4000):
        text = pathlib.Path(path).read_text()
        lines = text.splitlines(keepends=True)
        decls = jp.parse_decls(text)
        existing = {}
        for d in decls:
            chain = tuple(x for x in d.parents if x != top) + (d.name,)
            existing[chain] = d
        progress = False
        for chain, flds in sorted(children.items(), key=lambda kv: len(kv[0])):
            if chain in existing:
                continue
            attempts[chain] = attempts.get(chain, 0) + 1
            if attempts[chain] > 3:
                continue
            k = 0
            while k < len(chain) and chain[:k+1] in existing:
                k += 1
            if k == 0 or k >= len(chain):
                continue
            anc = existing[chain[:k]]
            nxt = chain[k]
            # guard: insert right before anc's closing brace line (anc.end), inside body
            ind = anc.indent + '    '
            if k + 1 == len(chain) and any(f[0] == '$VALUES' for f in flds):
                blk = enum_block(nxt, consts_of(flds), ind)
            else:
                blk = msg_block(nxt, ind)
            # insert before closing line of anc: lines[anc.end] should be the '}' line
            pos = anc.end  # closing brace line index; put stubs before it
            # safety: verify line at anc.end contains '}'
            if '}' not in lines[anc.end]:
                # search downward for closing brace at same indent
                cand = None
                for j2 in range(anc.end, min(anc.end + 5, len(lines))):
                    if lines[j2].strip() == '}':
                        cand = j2; break
                if cand is None:
                    continue
                pos = cand
            lines[pos:pos] = blk
            pathlib.Path(path).write_text(''.join(lines))
            added += 1
            progress = True
            break
        if not progress:
            break
    return added

def main():
    dex = json.load(open(DEX))
    dex_fields = dex['fields']
    targets = []
    for p in (ROOT / 'sources').rglob('*.java'):
        s = str(p)
        if '/nano/' in s or 'protos/nano' in s or p.name in (
                'PlayMusicLogClient.java', 'MusicClientEvent.java', 'PlayLoggingClient.java',
                'Metalog.java'):
            targets.append(p)
    total = 0
    for p in sorted(set(targets)):
        try:
            a = process(str(p), dex_fields)
            total += a
            if a:
                print(f"  {p.relative_to(ROOT)}: +{a}")
        except Exception as e:
            print("ERR", p, type(e).__name__, e)
    print("total nested stubs inserted:", total)

if __name__ == '__main__':
    main()
