# PlayPhoenixSrv

PlayPhoenixSrv is a small, dependency-free Node.js server for audio files the operator owns or is licensed to share. It does not scrape, ingest, or proxy third-party music catalogues. It is intended for a trusted home LAN; it has no user authentication or TLS layer, so do not expose it directly to the public internet.

## Run

Requires Node.js 20 or newer.

```sh
cd server
PHOENIX_MUSIC_DIR=/path/to/your/legal/audio npm start
```

Set `HOST` (default `0.0.0.0`) and `PORT` (default `3000`) to configure the listener. Keep the music directory read-only to the server process where practical.

## API v1

| Method/path | Result |
| --- | --- |
| `GET /v1/ping` | Service name, version and health status |
| `GET /v1/capabilities` | API version and supported local-library features |
| `GET /v1/tracks` | `{ "tracks": [...] }` audio index |
| `GET /v1/tracks?q=term` | Case-insensitive title/path search |
| `GET /v1/tracks/{relative-path}/stream` | Audio bytes with HTTP range support |

Track records contain stable relative-path IDs, title, size, MIME type and a stream URL. Supported extensions: MP3, M4A, AAC, OGG, OPUS, FLAC and WAV. Symlinks and non-audio files are omitted. Paths are resolved beneath `PHOENIX_MUSIC_DIR` before serving.

## Tests

```sh
npm test
```

The test suite uses Node's built-in test runner and temporary, synthetic audio bytes; it includes API, search, range, traversal and symlink coverage.
