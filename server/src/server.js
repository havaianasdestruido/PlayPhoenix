import { createReadStream } from 'node:fs';
import { readdir, realpath, stat } from 'node:fs/promises';
import { createServer } from 'node:http';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const AUDIO_EXTENSIONS = new Set(['.mp3', '.m4a', '.aac', '.ogg', '.opus', '.flac', '.wav']);
const MIME_TYPES = new Map([
  ['.mp3', 'audio/mpeg'], ['.m4a', 'audio/mp4'], ['.aac', 'audio/aac'],
  ['.ogg', 'audio/ogg'], ['.opus', 'audio/ogg'], ['.flac', 'audio/flac'], ['.wav', 'audio/wav'],
]);

function json(res, status, value) {
  const body = Buffer.from(JSON.stringify(value));
  res.writeHead(status, { 'content-type': 'application/json; charset=utf-8', 'content-length': body.length });
  res.end(body);
}

function encodePathSegment(value) {
  return encodeURIComponent(value).replaceAll('%2F', '%252F');
}

async function walkAudio(root, dir = root) {
  const entries = await readdir(dir, { withFileTypes: true });
  const tracks = [];
  for (const entry of entries.sort((a, b) => a.name.localeCompare(b.name))) {
    const candidate = path.join(dir, entry.name);
    if (entry.isSymbolicLink()) continue;
    if (entry.isDirectory()) tracks.push(...await walkAudio(root, candidate));
    else if (entry.isFile() && AUDIO_EXTENSIONS.has(path.extname(entry.name).toLowerCase())) {
      const info = await stat(candidate);
      const relative = path.relative(root, candidate).split(path.sep).join('/');
      tracks.push({ id: relative, title: path.basename(entry.name, path.extname(entry.name)),
        path: relative, size: info.size, mimeType: MIME_TYPES.get(path.extname(entry.name).toLowerCase()),
        streamUrl: `/v1/tracks/${relative.split('/').map(encodePathSegment).join('/')}/stream` });
    }
  }
  return tracks;
}

export function createPlayPhoenixServer({ musicDir, host = '127.0.0.1', port = 3000 } = {}) {
  if (!musicDir) throw new TypeError('musicDir is required');
  const rootPromise = realpath(path.resolve(musicDir));
  const server = createServer(async (req, res) => {
    try {
      const root = await rootPromise;
      const url = new URL(req.url ?? '/', `http://${req.headers.host ?? 'localhost'}`);
      if (req.method === 'GET' && url.pathname === '/v1/ping') return json(res, 200, { status: 'ok', service: 'PlayPhoenixSrv', version: '0.1.0' });
      if (req.method === 'GET' && url.pathname === '/v1/capabilities') {
        return json(res, 200, { apiVersion: 1, capabilities: ['local-library', 'search', 'audio-stream'], sections: ['tracks'] });
      }
      if (req.method === 'GET' && url.pathname === '/v1/tracks') {
        const q = (url.searchParams.get('q') ?? '').trim().toLocaleLowerCase();
        const all = await walkAudio(root);
        const tracks = q ? all.filter(t => `${t.title} ${t.path}`.toLocaleLowerCase().includes(q)) : all;
        return json(res, 200, { tracks });
      }
      const match = url.pathname.match(/^\/v1\/tracks\/(.+)\/stream$/);
      if (req.method === 'GET' && match) {
        let relative;
        try { relative = match[1].split('/').map(decodeURIComponent).join('/'); }
        catch { return json(res, 400, { error: 'invalid track path' }); }
        if (relative.includes('\\') || relative.split('/').some(part => part === '..' || part === '.')) return json(res, 400, { error: 'invalid track path' });
        const target = path.resolve(root, relative);
        if (!target.startsWith(root + path.sep) || !AUDIO_EXTENSIONS.has(path.extname(target).toLowerCase())) return json(res, 404, { error: 'track not found' });
        let resolved;
        try { resolved = await realpath(target); } catch { return json(res, 404, { error: 'track not found' }); }
        if (!resolved.startsWith(root + path.sep)) return json(res, 404, { error: 'track not found' });
        const info = await stat(resolved);
        if (!info.isFile()) return json(res, 404, { error: 'track not found' });
        const range = req.headers.range;
        if (range) {
          const parsed = /^bytes=(\d*)-(\d*)$/.exec(range);
          if (!parsed) { res.writeHead(416, { 'content-range': `bytes */${info.size}` }).end(); return; }
          const start = parsed[1] ? Number(parsed[1]) : Math.max(0, info.size - Number(parsed[2]));
          const end = parsed[2] && parsed[1] ? Math.min(info.size - 1, Number(parsed[2])) : info.size - 1;
          if (start > end || start >= info.size) { res.writeHead(416, { 'content-range': `bytes */${info.size}` }).end(); return; }
          res.writeHead(206, { 'content-type': MIME_TYPES.get(path.extname(resolved).toLowerCase()), 'accept-ranges': 'bytes', 'content-range': `bytes ${start}-${end}/${info.size}`, 'content-length': end - start + 1 });
          const stream = createReadStream(resolved, { start, end });
          stream.on('error', error => res.destroy(error));
          stream.pipe(res);
        } else {
          res.writeHead(200, { 'content-type': MIME_TYPES.get(path.extname(resolved).toLowerCase()), 'accept-ranges': 'bytes', 'content-length': info.size });
          const stream = createReadStream(resolved);
          stream.on('error', error => res.destroy(error));
          stream.pipe(res);
        }
        return;
      }
      json(res, 404, { error: 'not found' });
    } catch (error) {
      if (!res.headersSent) json(res, 500, { error: 'server error' });
      else res.destroy(error);
    }
  });
  return { server, host, port, async listen() { await new Promise((resolve, reject) => { server.once('error', reject); server.listen(port, host, resolve); }); return server.address(); }, async close() { await new Promise((resolve, reject) => server.close(error => error ? reject(error) : resolve())); } };
}

if (process.argv[1] && path.resolve(process.argv[1]) === fileURLToPath(import.meta.url)) {
  const musicDir = process.env.PHOENIX_MUSIC_DIR;
  if (!musicDir) throw new Error('Set PHOENIX_MUSIC_DIR to a directory containing audio you own or may legally share.');
  const port = Number(process.env.PORT ?? 3000);
  const host = process.env.HOST ?? '0.0.0.0';
  const app = createPlayPhoenixServer({ musicDir, host, port });
  await app.listen();
  process.stdout.write(`PlayPhoenixSrv listening at http://${host}:${port}\n`);
}
