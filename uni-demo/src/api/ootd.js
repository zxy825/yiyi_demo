import { request, uploadFile } from "../utils/request";

/**
 * Uploads one OOTD image file.
 *
 * @param {string} filePath local file path
 * @returns {Promise<any>} upload result
 */
export function uploadOotdImage(filePath) {
  return uploadFile(filePath);
}

/**
 * Requests one AI-generated OOTD comment.
 *
 * @param {object} payload generation payload
 * @returns {Promise<any>} AI generation result
 */
export function generateOotdAiComment(payload) {
  return request({
    url: "/api/ootd/ai-comment",
    method: "POST",
    data: payload,
  });
}

/**
 * Publishes one OOTD post.
 *
 * @param {object} payload publish payload
 * @returns {Promise<any>} publish result
 */
export function publishOotdPost(payload) {
  return request({
    url: "/api/ootd/posts",
    method: "POST",
    data: payload,
  });
}

/**
 * Fetches the public OOTD square feed.
 *
 * @returns {Promise<any>} square feed data
 */
export function fetchPublicOotdPosts() {
  return request({
    url: "/api/ootd/posts",
    method: "GET",
  });
}
