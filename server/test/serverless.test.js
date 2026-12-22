import { test } from 'node:test';
import assert from 'node:assert/strict';
import { clearCatalogCacheForTests, createCatalogLoader, handlePlayPhoenixRequest } from '../src/serverless.js';

const origin = 'https://phoenix.example';
const loadCatalog = createCatalogLoader({ tracks: [
  { id: 'track-1', title: 'Blue Sky', url: 'https://cdn.example/audio/blue.mp3', mimeType: 'audio/mpeg', size: 500 },
  { id: 'track-2', title: 'Red Moon', url: 'https://cdn.example/audio/red.mp3' },
] });

test('serverless handler serves ping, capabilities, and searchable track records', async () => {
  const ping = await handlePlayPhoenixRequest(new Request(`${origin}/v1/ping`), { loadCatalog });
  assert.equal((await ping.json()).service, 'PlayPhoenixSrv');
  const caps = await handlePlayPhoenixRequest(new Request(`${origin}/v1/capabilities`), { loadCatalog });
  assert.ok((await caps.json()).capabilities.includes('remote-library'));
  const tracksResponse = await handlePlayPhoenixRequest(new Request(`${origin}/v1/tracks?q=blue`), { loadCatalog });
  const tracks = (await tracksResponse.json()).tracks;
  assert.equal(tracks.length, 1);
  assert.equal(tracks[0].title, 'Blue Sky');
  assert.equal(tracks[0].streamUrl, '/v1/tracks/track-1/stream');
});

test('stream endpoint redirects clients to external media without proxying bytes', async () => {
  const response = await handlePlayPhoenixRequest(new Request(`${origin}/v1/tracks/track-1/stream`, { headers: { range: 'bytes=0-99' } }), { loadCatalog });
  assert.equal(response.status, 307);
  assert.equal(response.headers.get('location'), 'https://cdn.example/audio/blue.mp3');
});

test('vercel rewrite route and missing tracks are handled', async () => {
  const response = await handlePlayPhoenixRequest(new Request(`${origin}/api?route=tracks%2Ftrack-unknown%2Fstream`), { loadCatalog });
  assert.equal(response.status, 404);
});

test('catalog loader rejects insecure public media URLs', async () => {
  const loadInvalid = createCatalogLoader({ tracks: [{ id: 'unsafe', title: 'Unsafe', url: 'http://cdn.example/audio.mp3' }] });
  const response = await handlePlayPhoenixRequest(new Request(`${origin}/v1/tracks`), { loadCatalog: loadInvalid });
  assert.equal(response.status, 500);
  assert.match((await response.json()).error, /HTTPS/);
});

test('configured manifest URL must use HTTPS', async () => {
  const previous = process.env.PHOENIX_TRACKS_URL;
  process.env.PHOENIX_TRACKS_URL = 'http://catalog.example/tracks.json';
  clearCatalogCacheForTests();
  try {
    const response = await handlePlayPhoenixRequest(new Request(`${origin}/v1/tracks`));
    assert.equal(response.status, 500);
    assert.match((await response.json()).error, /PHOENIX_TRACKS_URL must use HTTPS/);
  } finally {
    if (previous === undefined) delete process.env.PHOENIX_TRACKS_URL;
    else process.env.PHOENIX_TRACKS_URL = previous;
    clearCatalogCacheForTests();
  }
});
