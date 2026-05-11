import { getApiBaseUrl } from "../config/env";

const API_BASE_URL = getApiBaseUrl();

/**
 * Sends a standard HTTP request to the backend API.
 *
 * @param {object} options request options
 * @returns {Promise<any>} resolved business payload
 */
export function request(options) {
  return new Promise((resolve, reject) => {
    uni.request({
      url: `${API_BASE_URL}${options.url}`,
      method: options.method || "GET",
      data: options.data,
      header: {
        "Content-Type": "application/json",
        ...(options.header || {}),
      },
      success: (response) => {
        const { statusCode, data } = response;
        if (statusCode < 200 || statusCode >= 300) {
          reject(new Error(data?.message || "请求失败"));
          return;
        }

        if (data?.success === false) {
          reject(new Error(data?.message || "请求失败"));
          return;
        }

        resolve(data?.data);
      },
      fail: (error) => {
        reject(new Error(error?.errMsg || "网络异常，请稍后重试"));
      },
    });
  });
}

/**
 * Uploads one image file to the backend API.
 *
 * @param {string} filePath local file path
 * @returns {Promise<any>} upload response payload
 */
export function uploadFile(filePath) {
  return new Promise((resolve, reject) => {
    uni.uploadFile({
      url: `${API_BASE_URL}/api/files/upload`,
      filePath,
      name: "file",
      success: (response) => {
        if (response.statusCode < 200 || response.statusCode >= 300) {
          reject(new Error("图片上传失败"));
          return;
        }

        try {
          const data = JSON.parse(response.data);
          if (data?.success === false) {
            reject(new Error(data?.message || "图片上传失败"));
            return;
          }
          resolve(data?.data);
        } catch (error) {
          reject(new Error("图片上传结果解析失败"));
        }
      },
      fail: (error) => {
        reject(new Error(error?.errMsg || "图片上传失败"));
      },
    });
  });
}

