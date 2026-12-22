import { handlePlayPhoenixRequest } from '../../src/serverless.js';

export default async request => handlePlayPhoenixRequest(request);

export const config = { path: '/v1/*' };
