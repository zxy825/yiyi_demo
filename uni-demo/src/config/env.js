/**
 * Resolves the backend API base URL for local development.
 *
 * @returns {string} API base URL
 */
export function getApiBaseUrl() {
  // #ifdef H5
  return "http://localhost:8080";
  // #endif

  // #ifndef H5
  return "http://localhost:8080";
  // #endif
}

