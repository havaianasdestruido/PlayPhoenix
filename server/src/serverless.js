const SERVICE = 'PlayPhoenixSrv';
const VERSION = '0.1.0';
let cachedCatalog;
let cachedAt = 0;

function json(value, status = 200) {
  return new Response(JSON.stringify(value), {
    status,
    headers: { 'content-type': 'application/json; charset=utf-8', 'cache-control': 'no-store' },
  });
}

function routeUrl(requestUrl) {
  const url = new URL(requestUrl);
  if (url.pathname === '/api') {
    const route = url.searchParams.get('route') ?? '';
    url.searchParams.delete('route');
    url.pathname = `/v1/${route.replace(/^\/+/, '')}`;
  }
  return url;
}

function validateCatalog(value, requestUrl) {
  if (!value || !Array.isArray(value.tracks)) throw new Error('Catalog JSON must contain a tracks array.');
  const request = new URL(requestUrl);
  return value.tracks.map((entry, index) => {
    const id = String(entry.id ?? '');
    const title = String(entry.title ?? '');
    const target = String(entry.url ?? entry.streamUrl ?? '');
    if (!id || !title || !target || id.includes('/') || id.includes('\\')) {
      throw new Error(`Track ${index + 1} must have a simple id, title, and url.`);
    }
    const media = new URL(target, request);
    const localHttp = media.protocol === 'http:' && ['localhost', '127.0.0.1'].includes(media.hostname);
    if (media.protocol !== 'https:' && !localHttp) throw new Error(`Track ${id} must use HTTPS media storage.`);
    return {
      id,
      title,
      size: Number.isFinite(Number(entry.size)) ? Number(entry.size) : undefined,
      mimeType: String(entry.mimeType ?? 'application/octet-stream'),
      redirectUrl: media.toString(),
    };
  });
}

async function loadCatalog(requestUrl) {
  if (cachedCatalog && Date.now() - cachedAt < 30_000) return cachedCatalog;
  let catalog;
  if (process.env.PHOENIX_TRACKS_JSON) {
    catalog = JSON.parse(process.env.PHOENIX_TRACKS_JSON);
  } else if (process.env.PHOENIX_TRACKS_URL) {
    const catalogUrl = new URL(process.env.PHOENIX_TRACKS_URL);
    const localHttp = catalogUrl.protocol === 'http:' && ['localhost', '127.0.0.1'].includes(catalogUrl.hostname);
    if (catalogUrl.protocol !== 'https:' && !localHttp) throw new Error('PHOENIX_TRACKS_URL must use HTTPS.');
    const response = await fetch(catalogUrl, { signal: AbortSignal.timeout(8000) });
    if (!response.ok) throw new Error(`Catalog URL returned HTTP ${response.status}.`);
    catalog = await response.json();
  } else {
    catalog = { tracks: [] };
  }
  cachedCatalog = validateCatalog(catalog, requestUrl);
  cachedAt = Date.now();
  return cachedCatalog;
}

/** Web Request/Response handler shared by Vercel, Netlify, and other edge adapters. */
export async function handlePlayPhoenixRequest(request, options = {}) {
  try {
    const url = routeUrl(request.url);
    const pathname = options.pathname ?? url.pathname;
    if (request.method !== 'GET' && request.method !== 'HEAD') return json({ error: 'method not allowed' }, 405);
    if (pathname === '/v1/ping') return json({ status: 'ok', service: SERVICE, version: VERSION });
    if (pathname === '/v1/capabilities') {
      return json({ apiVersion: 1, capabilities: ['remote-library', 'search', 'audio-stream'], sections: ['tracks'] });
    }
    const catalog = await (options.loadCatalog ?? loadCatalog)(request.url);
    if (pathname === '/v1/tracks') {
      const query = (url.searchParams.get('q') ?? '').trim().toLocaleLowerCase();
      const tracks = catalog.filter(track => !query || `${track.title} ${track.id}`.toLocaleLowerCase().includes(query))
        .map(({ redirectUrl, ...track }) => ({ ...track, streamUrl: `/v1/tracks/${encodeURIComponent(track.id)}/stream` }));
      return json({ tracks });
    }
    const match = pathname.match(/^\/v1\/tracks\/([^/]+)\/stream$/);
    if (match) {
      let id;
      try { id = decodeURIComponent(match[1]); } catch { return json({ error: 'invalid track id' }, 400); }
      const track = catalog.find(candidate => candidate.id === id);
      if (!track) return json({ error: 'track not found' }, 404);
      return new Response(null, { status: 307, headers: { location: track.redirectUrl, 'cache-control': 'no-store' } });
    }
    return json({ error: 'not found' }, 404);
  } catch (error) {
    return json({ error: error.message || 'server error' }, 500);
  }
}

export function createCatalogLoader(catalog) {
  const normalized = Array.isArray(catalog) ? { tracks: catalog } : catalog;
  return async requestUrl => validateCatalog(normalized, requestUrl);
}

export function clearCatalogCacheForTests() {
  cachedCatalog = undefined;
  cachedAt = 0;
}
