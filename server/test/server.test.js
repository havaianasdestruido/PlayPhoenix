import { after, before, test } from 'node:test';
import assert from 'node:assert/strict';
import { mkdtemp, mkdir, rm, symlink, writeFile } from 'node:fs/promises';
import os from 'node:os';
import path from 'node:path';
import { createPlayPhoenixServer } from '../src/server.js';

let root;
let outside;
let app;
let base;
before(async () => {
  root = await mkdtemp(path.join(os.tmpdir(), 'phoenix-audio-'));
  outside = await mkdtemp(path.join(os.tmpdir(), 'phoenix-outside-'));
  await mkdir(path.join(root, 'album'));
  await writeFile(path.join(root, 'album', 'track one.wav'), Buffer.from('0123456789'));
  await writeFile(path.join(root, 'ignore.txt'), 'x');
  await writeFile(path.join(outside, 'secret.wav'), 'secret');
  try { await symlink(path.join(outside, 'secret.wav'), path.join(root, 'leak.wav')); } catch {}
  app = createPlayPhoenixServer({ musicDir: root, host: '127.0.0.1', port: 0 });
  const addr = await app.listen();
  base = `http://127.0.0.1:${addr.port}`;
});
after(async () => { await app?.close(); await rm(root, { recursive: true, force: true }); await rm(outside, { recursive: true, force: true }); });

test('ping and capabilities expose API contract', async () => {
  assert.equal((await (await fetch(`${base}/v1/ping`)).json()).service, 'PlayPhoenixSrv');
  const caps = await (await fetch(`${base}/v1/capabilities`)).json();
  assert.equal(caps.apiVersion, 1);
  assert.ok(caps.capabilities.includes('audio-stream'));
});
test('lists audio, skips unsupported files and symlinks, and supports search', async () => {
  const list = await (await fetch(`${base}/v1/tracks`)).json();
  assert.equal(list.tracks.length, 1);
  assert.equal(list.tracks[0].title, 'track one');
  assert.equal((await (await fetch(`${base}/v1/tracks?q=one`)).json()).tracks.length, 1);
  assert.equal((await (await fetch(`${base}/v1/tracks?q=absent`)).json()).tracks.length, 0);
});
test('serves full audio and byte ranges', async () => {
  const stream = await fetch(`${base}/v1/tracks/album/track%20one.wav/stream`);
  assert.equal(stream.status, 200);
  assert.equal(await stream.text(), '0123456789');
  const partial = await fetch(`${base}/v1/tracks/album/track%20one.wav/stream`, { headers: { range: 'bytes=2-5' } });
  assert.equal(partial.status, 206);
  assert.equal(partial.headers.get('content-range'), 'bytes 2-5/10');
  assert.equal(await partial.text(), '2345');
});
test('rejects path traversal and missing files', async () => {
  assert.equal((await fetch(`${base}/v1/tracks/%2e%2e/secret.wav/stream`)).status, 404);
  assert.equal((await fetch(`${base}/v1/tracks/missing.wav/stream`)).status, 404);
});
test('rejects invalid ranges and unsupported methods', async () => {
  const invalid = await fetch(`${base}/v1/tracks/album/track%20one.wav/stream`, { headers: { range: 'bytes=99-100' } });
  assert.equal(invalid.status, 416);
  assert.equal((await fetch(`${base}/v1/tracks`, { method: 'POST' })).status, 404);
});
