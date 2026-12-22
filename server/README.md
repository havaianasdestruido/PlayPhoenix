# PlayPhoenixSrv

PlayPhoenixSrv is a small Node.js API for audio files the operator owns or is licensed to share. It does not scrape or proxy third-party catalogues. Choose a deployment mode based on where the audio files live:

[![Deploy to Vercel](https://vercel.com/button)](https://vercel.com/new/clone?repository-url=https%3A%2F%2Fgithub.com%2Fhavaianasdestruido%2FPlayPhoenix&root-directory=server) [![Deploy to Netlify](https://www.netlify.com/img/deploy/button.svg)](https://app.netlify.com/start/deploy?repository=https%3A%2F%2Fgithub.com%2Fhavaianasdestruido%2FPlayPhoenix&base=server)

- **Home server, VPS, Docker, or a persistent disk host:** serve a local directory with `PHOENIX_MUSIC_DIR`.
- **Vercel, Netlify, or another serverless host:** use catalog mode with a JSON manifest and object storage. Function filesystems are not a dependable place for a personal music library; PlayPhoenixSrv returns tracks and redirects audio requests to the storage URL, so the function does not carry audio bandwidth.

Both modes expose the same API v1 endpoints.

## Quick deploy to Vercel

1. Import this repository in Vercel and set the project root directory to `server`.
2. Deploy. The included `vercel.json` sends `/v1/*` to the shared Node.js function.
3. Add `PHOENIX_TRACKS_URL` as a project environment variable. Set it to an HTTPS URL that returns the JSON manifest described below, then redeploy.
4. Open `https://your-project.vercel.app/v1/ping`; expect a JSON response identifying `PlayPhoenixSrv`.
5. In PlayPhoenix, open Settings → PlayPhoenixSrv, enter the deployment URL, test it, then choose Browse tracks.

Vercel Node.js functions have read-only filesystems apart from temporary `/tmp` storage. Keep audio in object storage such as S3, Cloudflare R2, or Vercel Blob and put its HTTPS object URLs in the manifest. The stream endpoint responds with an HTTP redirect to the object, including signed URLs where needed. [Vercel filesystem documentation](https://vercel.com/docs/functions/runtimes#file-system-support)

## Quick deploy to Netlify

1. Import this repository as a Netlify project and set the base directory to `server`.
2. The included `netlify.toml` configures `netlify/functions` and the function entry at `netlify/functions/playphoenix.mjs` handles `/v1/*`.
3. Add `PHOENIX_TRACKS_URL` in Site configuration → Environment variables. Use an HTTPS manifest URL, then trigger a deploy.
4. Confirm `/v1/ping`, then add the deployed base URL in PlayPhoenix settings and choose Browse tracks.

Netlify packages functions for serverless execution; the same external manifest and object storage setup works there. The function only returns JSON or a short redirect, not the audio bytes. [Netlify Functions documentation](https://docs.netlify.com/build/functions/get-started/)

## Track manifest for hosted deployments

Set either `PHOENIX_TRACKS_URL` to a public HTTPS JSON document or `PHOENIX_TRACKS_JSON` to the JSON text itself. The URL option is easier to maintain and keeps the deployment configuration small. Each track needs an ID, title, and HTTPS media URL:

```json
{
  "tracks": [
    {
      "id": "sample-1",
      "title": "Example audio file",
      "url": "https://storage.example.com/music/example.mp3",
      "mimeType": "audio/mpeg",
      "size": 1234567
    }
  ]
}
```

See [`tracks.example.json`](tracks.example.json). IDs must be simple values without slashes. URLs should be public or signed object URLs that allow the player to issue byte-range requests. PlayPhoenixSrv fetches the manifest on a cold function instance and caches it in memory for 30 seconds. Object URLs are returned to the player through a 307 redirect. Do not put storage credentials in the manifest; use time-limited signed URLs if the objects should not be public.

For a frictionless starter, upload a project-owned audio file and the manifest to the same object storage bucket, set `PHOENIX_TRACKS_URL`, deploy, and paste the new service URL into the app. No database or storage SDK is required.

## Generic Node.js host

For Render and other Node services that do not have a persistent music directory, deploy the repository's root `render.yaml` Blueprint or run catalog mode:

```sh
cd server
PHOENIX_TRACKS_URL=https://storage.example.com/tracks.json npm run start:catalog
```

The service listens on the host's `PORT` and serves the same stateless catalog API. Set `HOST` only when the host requires a specific bind address. For a host with a persistent disk, the standard local-directory mode is simpler:

```sh
PHOENIX_MUSIC_DIR=/data/music npm start
```

## Local development

Requires Node.js 20 or newer. For local files, set `PHOENIX_MUSIC_DIR`, `HOST` (default `0.0.0.0`), and optionally `PORT` (default `3000`). Keep the music directory read-only to the server process where practical.

```sh
cd server
PHOENIX_MUSIC_DIR=/path/to/your/legal/audio npm start
```

## API v1

| Method/path | Result |
| --- | --- |
| `GET /v1/ping` | Service name, version and health status |
| `GET /v1/capabilities` | API version and supported library features |
| `GET /v1/tracks` | `{ "tracks": [...] }` track index |
| `GET /v1/tracks?q=term` | Case-insensitive title/ID search |
| `GET /v1/tracks/{id}/stream` | Local bytes with range support, or a 307 redirect to hosted media |

Local mode scans MP3, M4A, AAC, OGG, OPUS, FLAC and WAV files recursively. It omits symlinks and non-audio files and resolves requested paths beneath `PHOENIX_MUSIC_DIR`.

## Security and limits

Hosted mode requires HTTPS for public media URLs. The API catalog is public unless the hosting provider protects it; anyone who can read a track record can follow its stream redirect. Signed media URLs appear in redirect responses and should have lifetimes suitable for streaming. No login or user accounts are built in. Use object-storage access controls or a trusted reverse proxy if the instance must be private.

## Tests

```sh
npm test
```

Tests cover local file listing, search, byte ranges, traversal and symlinks, plus serverless ping, catalog search, redirects, route rewrites, and HTTPS URL validation.
