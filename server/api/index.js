import { handlePlayPhoenixRequest } from '../src/serverless.js';

export default {
  fetch(request) {
    return handlePlayPhoenixRequest(request);
  },
};
