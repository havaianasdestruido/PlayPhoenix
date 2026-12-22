import { createServer } from 'node:http';
import { handlePlayPhoenixRequest } from './serverless.js';

const host = process.env.HOST ?? '0.0.0.0';
const port = Number(process.env.PORT ?? 3000);
const server = createServer(async (request, response) => {
  try {
    const url = new URL(request.url ?? '/', `http://${request.headers.host ?? 'localhost'}`);
    const webRequest = new Request(url, { method: request.method, headers: request.headers });
    const result = await handlePlayPhoenixRequest(webRequest);
    response.writeHead(result.status, Object.fromEntries(result.headers));
    response.end(request.method === 'HEAD' ? undefined : Buffer.from(await result.arrayBuffer()));
  } catch (error) {
    response.writeHead(500, { 'content-type': 'application/json; charset=utf-8' });
    response.end(JSON.stringify({ error: error.message || 'server error' }));
  }
});

server.listen(port, host, () => process.stdout.write(`PlayPhoenixSrv catalog mode listening at http://${host}:${port}\n`));
