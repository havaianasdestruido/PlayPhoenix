#!/usr/bin/env python3
"""Phase01 recovery: nested proto stubs from ECJ type-errors + dex field/enum injection."""
import json, re, sys, pathlib
from collections import defaultdict

ROOT = pathlib.Path(__file__).resolve().parent.parent
LOG = ROOT / 'build/p01-ecj.log'
DEX = ROOT / 'build/dex-index.json'
SKIP_ROOTS = ('com', 'android', 'java', 'javax', 'org', 'okio', 'junit', 'repackaged', 'logs', 'dalvik')

def desc_to_java(d):
    dims = ''
    while d.startswith('['):
        dims += '[]'; d = d[1:]
    prim = {'Z':'boolean','B':'byte','C':'char','S':'short','I':'int','J':'long','F':'float','D':'double','V':'void'}
    if d in prim: return prim[d] + dims
    if d.startswith('L') and d.endswith(';'):
        return d[1:-1].replace('/', '.').replace('$', '.') + dims
    return 'Object' + dims

def parse_type_errors(log_text):
    """-> dict type_simple_root -> set of nested chains (e.g. Common -> {('Image',), ('SubscriptionTerms',)})"""
    errs = defaultdict(set)
    for m in re.finditer(r'ERROR in .*?\n\s*\d+\. ERROR in \S+ \(at line \d+\):[^\n]*\n[^\n]*\n\s*\^+\n\s*(\S+(?:\.\S+)?) cannot be resolved to a type', log_text):
        pass  # fallback below
    blocks = re.split(r'(?m)^\s*\d+\. ERROR in ', log_text)[1:]
    for b in blocks:
        lines = b.splitlines()
        m = re.match(r'(\S+) \(at line (\d+)\)', lines[0])
        if not m: continue
        msg = ''
        for i, l in enumerate(lines[1:], 1):
            if set(l.strip()) <= {'^'} and l.strip():
                msg = lines[i+1].strip(); break
        m2 = re.match(r'([\w.]+) cannot be resolved to a type$', msg)
        if not m2: continue
        fqn = m2.group(1)
        parts = fqn.split('.')
        if parts[0] in SKIP_ROOTS: continue
        # root = first part; chain = rest
        errs[parts[0]].append if False else None
        errs[parts[0]].add(tuple(parts[1:]))
    return errs

def find_source_for_root(root):
    """locate ALL files declaring top-level class `root`."""
    hits = list((ROOT/'sources').rglob(root + '.java'))
    if hits: return hits
    out = []
    for p in (ROOT/'sources').rglob('*.java'):
        try:
            head = p.read_text()[:2000]
        except Exception:
            continue
        if re.search(r'\bclass ' + re.escape(root) + r'\b', head):
            out.append(p)
    return out

def insert_stub(path, chain):
    """insert nested static stubs for `chain` inside nearest existing ancestor."""
    text = path.read_text()
    lines = text.splitlines(keepends=True)
    # build nesting via depth stack
    stack = []; depth = 0
    decls = []  # (idx, name, parents, depth_before)
    for i, l in enumerate(lines):
        m = re.search(r'\b(?:class|interface|enum) (\w+)', l)
        opens = l.count('{'); closes = l.count('}')
        if m and opens > 0:
            stack.append((m.group(1), depth))
            decls.append((i, m.group(1), [s[0] for s in stack[:-1]], depth))
        depth += opens - closes
        while stack and depth <= stack[-1][1]:
            stack.pop()
    # find deepest existing ancestor matching prefix of chain
    existing = {(tuple(d[2]) + (d[1],)) for d in decls}
    # try progressively longer prefixes
    target_parents = None
    for k in range(len(chain), 0, -1):
        # ancestor path = unknown package-less path; match by suffix of names
        want = chain[:k]
        for path_tuple in existing:
            if path_tuple[-len(want):] == want and len(path_tuple) >= len(want):
                # candidate ancestor
                target_parents = path_tuple
                break
        if target_parents: break
    if target_parents is None:
        # root itself should exist: chain root = first element
        if len(chain) >= 1:
            want = (chain[0],)
            for path_tuple in existing:
                if path_tuple[-1] == chain[0]:
                    target_parents = path_tuple
                    break
    if target_parents is None:
        return False
    # find decl idx of ancestor
    anc_idx = None
    for i, name, parents, d in decls:
        if tuple(parents) + (name,) == target_parents:
            anc_idx = i
    if anc_idx is None: return False
    # locate ancestor body end
    depth = 0; end = None
    for j in range(anc_idx, len(lines)):
        depth += lines[j].count('{') - lines[j].count('}')
        if depth == 0 and j > anc_idx:
            end = j; break
    if end is None: return False
    # remaining chain beyond ancestor
    anc_names = set(target_parents)
    remaining = [c for c in chain if c not in anc_names] if False else None
    # compute remaining: chain minus ancestor suffix
    # ancestor corresponds to some prefix of chain (by name suffix match) — find offset
    # simplest: remaining = chain elements not in ancestor path, preserving order
    remaining = [c for c in chain if c not in target_parents]
    if not remaining:
        return False
    indent = re.match(r'\s*', lines[anc_idx]).group(0) + '    '
    # dedup: if deepest already exists, skip that level
    # check existing deepest
    deepest_path = target_parents + tuple(remaining)
    if deepest_path in existing:
        return False
    # build stubs nested
    stub_lines = []
    cur_indent = indent
    for idx, cls in enumerate(remaining):
        stub_lines.append(f'{cur_indent}/* Phase01: decompiler dropped this nested proto message; structural stub */\n')
        stub_lines.append(f'{cur_indent}public static final class {cls} extends ExtendableMessageNano<{cls}> {{\n')
        stub_lines.append(f'{cur_indent}    public {cls} clear() {{\n')
        stub_lines.append(f'{cur_indent}        return this;\n')
        stub_lines.append(f'{cur_indent}    }}\n\n')
        stub_lines.append(f'{cur_indent}    @Override\n')
        stub_lines.append(f'{cur_indent}    public {cls} mergeFrom(CodedInputByteBufferNano input) throws IOException {{\n')
        stub_lines.append(f'{cur_indent}        return this;\n')
        stub_lines.append(f'{cur_indent}    }}\n')
        cur_indent += '    '
    for _ in remaining:
        stub_lines.append(cur_indent + '}\n')
        cur_indent = cur_indent[:-4]
    lines[end:end] = stub_lines
    path.write_text(''.join(lines))
    return True

def inject_dex(path):
    """inject missing fields + rebuild enum stubs from dex (nano/plain lookup)."""
    dex = json.load(open(DEX))
    dex_fields = dex['fields']
    text = path.read_text()
    pkg_m = re.search(r'package ([\w.]+);', text[:500])
    if not pkg_m: return (0, 0)
    pkg = pkg_m.group(1)
    lines = text.splitlines(keepends=True)
    plain_lines = [l.rstrip('\n') for l in lines]
    # nesting on plain lines
    stack = []; depth = 0
    decls = []
    for i, l in enumerate(plain_lines):
        m = re.search(r'\b(?:class|interface|enum) (\w+)', l)
        opens = l.count('{'); closes = l.count('}')
        if m and opens > 0:
            stack.append((m.group(1), depth))
            decls.append((i, m.group(1), [s[0] for s in stack[:-1]]))
        depth += opens - closes
        while stack and depth <= stack[-1][1]:
            stack.pop()
    def lookup(chain):
        k1 = 'L' + pkg.replace('.', '/') + '/' + '$'.join(chain) + ';'
        v = dex_fields.get(k1)
        if v: return v
        if pkg.endswith('.nano'):
            base = pkg[:-5]
            k2 = 'L' + base.replace('.', '/') + '/' + '$'.join(chain) + ';'
            return dex_fields.get(k2)
        else:
            k2 = 'L' + (pkg + '.nano').replace('.', '/') + '/' + '$'.join(chain) + ';'
            return dex_fields.get(k2)
    added = 0; enums = 0
    for decl_idx, cls, parents in sorted(decls, key=lambda x: -x[0]):
        flds = lookup(parents + [cls])
        if not flds: continue
        # body end
        d = 0; end = None
        for j in range(decl_idx, len(plain_lines)):
            d += plain_lines[j].count('{') - plain_lines[j].count('}')
            if d == 0 and j > decl_idx:
                end = j; break
        if end is None: continue
        body = '\n'.join(plain_lines[decl_idx+1:end])
        if any(f[0] == '$VALUES' for f in flds) and ('structural stub' in body or 'extends ExtendableMessageNano' in body):
            consts = []
            seen = set()
            for name, typ in flds:
                if name in ('$VALUES','values','valueOf','valueMap','internalValueMap') or name in seen: continue
                seen.add(name); consts.append(name)
            if consts:
                ind = re.match(r'\s*', plain_lines[decl_idx]).group(0)
                new = [f'{ind}/* Phase01: decompiler dropped enum; rebuilt from dex */',
                       f'{ind}public enum {cls} {{']
                for k, c in enumerate(consts):
                    new.append(f'{ind}    {c}{"," if k < len(consts)-1 else ";"}')
                new.append(f'{ind}}}')
                plain_lines[decl_idx:end+1] = new
                enums += 1
                continue
        def _has_decl(body, name, ind=''):
            pat = r'(?m)^' + re.escape(ind + '    ') + r'(?:public |private |protected |static |final |volatile |transient |abstract )*\w+(?:\[\])*\s+' + name + r'\s*(?:=[^;]*)?;'
            return re.search(pat, body) is not None
        existing = set()  # per-name test below
        ind = re.match(r'\s*', plain_lines[decl_idx]).group(0)
        adds = []
        for name, typ in flds:
            if name in ('$VALUES','values','valueOf','valueMap','internalValueMap','serialVersionUID'): continue
            if _has_decl(body, name, ind): continue
            jt = desc_to_java(typ)
            if jt == 'void': continue
            adds.append(f'{ind}    public {jt} {name};')
            existing.add(name)
        if adds:
            plain_lines[decl_idx+1:decl_idx+1] = [a + '\n' for a in adds]
            added += len(adds)
    if added or enums:
        path.write_text('\n'.join(plain_lines) + ('\n' if text.endswith('\n') else ''))
    return (added, enums)

def main():
    log = LOG.read_text(errors='replace')
    type_errs = parse_type_errors(log)
    stub_files = set()
    n_stubs = 0
    for root, chains in type_errs.items():
        srcs = find_source_for_root(root)
        if not srcs:
            continue
        for src in srcs:
            for chain in chains:
                full = (root,) + chain
                if insert_stub(src, full):
                    n_stubs += 1
                    stub_files.add(src)
    print(f"stubs inserted: {n_stubs} in {len(stub_files)} files")
    # dex injection on all files touched + nano/finsky files
    targets = set(stub_files)
    for pat in ('**/protos/nano/*.java', '**/nano/*.java', '**/PlayLoggingClient.java'):
        targets |= set((ROOT/'sources').glob('sources/' + pat)) if False else set(ROOT.glob('sources/' + pat))
    # glob from sources root
    targets = set(stub_files)
    for p in (ROOT/'sources').rglob('*.java'):
        if '/nano/' in str(p) or 'protos/nano' in str(p) or p.name == 'PlayLoggingClient.java':
            targets.add(p)
    ta = te = 0
    if True:
        print('field injection disabled'); return
    for p in sorted(targets):
        try:
            a, e = inject_dex(p)
            ta += a; te += e
        except Exception as ex:
            print("inject fail", p, ex)
    print(f"dex fields added: {ta}, enums rebuilt: {te}")

if __name__ == '__main__':
    main()
