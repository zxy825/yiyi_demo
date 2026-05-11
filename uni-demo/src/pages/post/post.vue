<template>
  <view class="page-root">
    <view class="page-body post-page">
      <view class="post-header">
        <button class="close-button" @tap="handleCloseNavigate">
          <text class="close-text">×</text>
        </button>
        <text class="post-title">{{ postData.navTitle }}</text>
        <button class="publish-button" :class="{ active: isPublishEnabled }" :disabled="!isPublishEnabled" @tap="handlePublish">
          <text>{{ publishing ? "发布中" : postData.publishLabel }}</text>
        </button>
      </view>

      <view class="upload-card" @tap="handleChooseImage">
        <template v-if="selectedImage">
          <image class="selected-image" :src="selectedImage" mode="aspectFit"></image>

          <view v-if="aiStatus === AI_STATUS.SUCCESS" class="ai-bubble">
            <text class="ai-badge">AI</text>
            <text class="ai-comment-text">{{ aiComment }}</text>
          </view>

          <view v-else-if="aiStatus === AI_STATUS.PENDING || uploading" class="loading-mask">
            <view class="loading-spinner"></view>
            <text class="loading-text">{{ loadingText }}</text>
          </view>

          <view v-else-if="aiStatus === AI_STATUS.FAILED" class="failed-mask" @tap.stop>
            <text class="failed-title">{{ postData.aiFailedText }}</text>
            <view class="failed-actions">
              <button class="secondary-action" @tap="handleRetryAi">{{ postData.aiRetryLabel }}</button>
              <button class="primary-action" @tap="handleSkipAi">{{ postData.aiSkipLabel }}</button>
            </view>
          </view>

          <button class="replace-button" @tap.stop="handleChooseImage">更换图片</button>
        </template>

        <template v-else>
          <view class="upload-icon-wrap">
            <text class="upload-icon">▣</text>
          </view>
          <text class="upload-hint muted-text">{{ postData.uploadHint }}</text>
        </template>
      </view>

      <textarea
        v-model="storyText"
        class="story-input"
        :placeholder="postData.storyPlaceholder"
        maxlength="300"
        auto-height
      />

      <view class="divider-line"></view>

      <view class="setting-row">
        <view class="setting-copy">
          <text class="setting-icon">⌖</text>
          <text class="setting-label">{{ postData.locationLabel }}</text>
        </view>
        <text class="setting-action muted-text">{{ postData.locationAction }}</text>
      </view>

      <view class="setting-row">
        <view class="setting-copy">
          <text class="setting-icon">◌</text>
          <text class="setting-label">{{ postData.visibilityLabel }}</text>
        </view>
        <view class="visibility-group">
          <button
            v-for="option in visibilityOptions"
            :key="option.id"
            class="visibility-button"
            :class="{ active: option.selected }"
            @tap="handleVisibilityChange(option.id)"
          >
            <text>{{ option.label }}</text>
          </button>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup>
import { computed, ref } from "vue";
import { generateOotdAiComment, publishOotdPost, uploadOotdImage } from "../../api/ootd";
import { appData } from "../../mock/app-data";

const AI_STATUS = {
  IDLE: "IDLE",
  UPLOADING: "UPLOADING",
  PENDING: "PENDING",
  SUCCESS: "SUCCESS",
  FAILED: "FAILED",
  SKIPPED: "SKIPPED",
};

const REFRESH_STORAGE_KEY = "ootdSquareShouldRefresh";

const postData = appData.post;
const storyText = ref("");
const selectedImage = ref("");
const uploading = ref(false);
const publishing = ref(false);
const aiStatus = ref(AI_STATUS.IDLE);
const aiComment = ref("");
const uploadedFile = ref(null);
const visibilityOptions = ref(
  postData.visibilityOptions.map((option) => ({
    ...option,
  })),
);

const isPublishEnabled = computed(() => {
  return (
    Boolean(selectedImage.value) &&
    Boolean(uploadedFile.value?.fileUrl) &&
    !uploading.value &&
    !publishing.value &&
    [AI_STATUS.SUCCESS, AI_STATUS.FAILED, AI_STATUS.SKIPPED].includes(aiStatus.value)
  );
});

const loadingText = computed(() => {
  if (uploading.value) {
    return postData.uploadingText;
  }
  return postData.aiLoadingText;
});

/**
 * 关闭当前页面；若当前没有可回退页面，则兜底回到首页。
 */
function handleCloseNavigate() {
  if (getCurrentPages().length > 1) {
    uni.navigateBack({
      delta: 1,
      fail: () => {
        redirectToHome();
      },
    });
    return;
  }

  redirectToHome();
}

/**
 * 触发图片选择，并在选择后自动上传和请求 AI 文案。
 */
function handleChooseImage() {
  if (uploading.value || publishing.value) {
    return;
  }

  uni.chooseImage({
    count: 1,
    sizeType: ["compressed"],
    sourceType: ["album", "camera"],
    success: async (result) => {
      const tempFilePath = extractSelectedFilePath(result);
      if (!tempFilePath) {
        return;
      }

      resetUploadState();
      selectedImage.value = tempFilePath;
      await uploadAndGenerate(tempFilePath);
    },
    fail: (error) => {
      if (!String(error?.errMsg || "").includes("cancel")) {
        uni.showToast({
          title: "图片选择失败",
          icon: "none",
        });
      }
    },
  });
}

/**
 * 重新请求 AI 生成穿搭哲思。
 */
async function handleRetryAi() {
  if (!uploadedFile.value?.fileUrl || uploading.value || publishing.value) {
    return;
  }

  await requestAiComment();
}

/**
 * 将当前帖子标记为跳过 AI，允许直接发布。
 */
function handleSkipAi() {
  aiStatus.value = AI_STATUS.SKIPPED;
  aiComment.value = "";
}

/**
 * 更新“谁可以看”的选中状态。
 */
function handleVisibilityChange(optionId) {
  visibilityOptions.value = visibilityOptions.value.map((option) => ({
    ...option,
    selected: option.id === optionId,
  }));
}

/**
 * 提交发布请求，并在成功后返回广场页刷新列表。
 */
async function handlePublish() {
  if (!isPublishEnabled.value) {
    return;
  }

  publishing.value = true;
  try {
    await publishOotdPost({
      imageUrl: uploadedFile.value.fileUrl,
      imagePath: uploadedFile.value.filePath,
      manualText: storyText.value.trim(),
      aiComment: aiComment.value,
      aiStatus: aiStatus.value,
      visibility: getSelectedVisibility(),
    });

    uni.setStorageSync(REFRESH_STORAGE_KEY, "1");
    uni.showToast({
      title: "发布成功",
      icon: "success",
    });

    setTimeout(() => {
      handleCloseNavigate();
    }, 500);
  } catch (error) {
    uni.showToast({
      title: error.message || "发布失败",
      icon: "none",
    });
  } finally {
    publishing.value = false;
  }
}

/**
 * 上传图片并在成功后立即请求 AI 评价。
 *
 * @param {string} tempFilePath 本地图片路径
 */
async function uploadAndGenerate(tempFilePath) {
  uploading.value = true;
  aiStatus.value = AI_STATUS.UPLOADING;

  try {
    uploadedFile.value = await uploadOotdImage(tempFilePath);
    uploading.value = false;
    await requestAiComment();
  } catch (error) {
    uploading.value = false;
    aiStatus.value = AI_STATUS.FAILED;
    aiComment.value = "";
    uni.showToast({
      title: error.message || "图片上传失败",
      icon: "none",
    });
  }
}

/**
 * 调用后端 AI 接口，并将成功或失败结果映射到页面状态。
 */
async function requestAiComment() {
  if (!uploadedFile.value?.fileUrl) {
    return;
  }

  aiStatus.value = AI_STATUS.PENDING;

  try {
    const response = await generateOotdAiComment({
      imageUrl: uploadedFile.value.fileUrl,
      imagePath: uploadedFile.value.filePath,
      manualText: storyText.value.trim(),
    });

    aiStatus.value = response.aiStatus || AI_STATUS.FAILED;
    aiComment.value = response.aiComment || "";

    if (aiStatus.value === AI_STATUS.FAILED) {
      uni.showToast({
        title: response.failReason || "AI 暂时不可用",
        icon: "none",
      });
    }
  } catch (error) {
    aiStatus.value = AI_STATUS.FAILED;
    aiComment.value = "";
    uni.showToast({
      title: error.message || "AI 生成失败",
      icon: "none",
    });
  }
}

/**
 * 重置与上传和 AI 相关的临时状态。
 */
function resetUploadState() {
  uploadedFile.value = null;
  aiStatus.value = AI_STATUS.IDLE;
  aiComment.value = "";
}

/**
 * 获取当前选中的可见范围值。
 *
 * @returns {string} 可见范围
 */
function getSelectedVisibility() {
  return visibilityOptions.value.find((option) => option.selected)?.id || "public";
}

/**
 * 从 uni.chooseImage 返回结构中提取单张图片路径。
 *
 * @param {object} result 选择结果
 * @returns {string} 临时文件路径
 */
function extractSelectedFilePath(result) {
  return result?.tempFilePaths?.[0] || result?.tempFiles?.[0]?.path || "";
}

/**
 * 兜底跳转到首页。
 */
function redirectToHome() {
  uni.reLaunch({
    url: "/pages/home/home",
  });
}
</script>

<style scoped lang="scss">
.post-page {
  padding-top: calc(var(--status-bar-height, 20px) + 24rpx);
  padding-bottom: 64rpx;
}

.post-header {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 88rpx;
  /* #ifdef MP-WEIXIN */
  padding-right: 180rpx;
  /* #endif */
}

.close-button {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 64rpx;
  height: 64rpx;
  z-index: 1;
}

.close-text {
  font-size: 48rpx;
  line-height: 1;
  color: #111111;
}

.post-title {
  flex: 1;
  font-size: 32rpx;
  font-weight: 700;
  color: #111111;
  text-align: center;
  /* #ifdef MP-WEIXIN */
  margin-left: 116rpx;
  /* #endif */
}

.publish-button {
  padding: 16rpx 28rpx;
  border-radius: 999rpx;
  background: #e5e7eb;
  font-size: 24rpx;
  color: #ffffff;
  z-index: 1;
}

.publish-button.active {
  background: #111111;
}

.upload-card {
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  min-height: 860rpx;
  margin-top: 36rpx;
  overflow: hidden;
  border-radius: 32rpx;
  background: #f5f5f5;
}

.selected-image {
  width: 100%;
  height: 860rpx;
  background: #f5f5f5;
  display: block;
}

.upload-icon-wrap {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 128rpx;
  height: 128rpx;
  border-radius: 999rpx;
  background: #ebebeb;
}

.upload-icon {
  font-size: 52rpx;
  color: #999999;
}

.upload-hint {
  margin-top: 24rpx;
  font-size: 24rpx;
}

.loading-mask,
.failed-mask {
  position: absolute;
  right: 24rpx;
  bottom: 24rpx;
  left: 24rpx;
  z-index: 2;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 320rpx;
  padding: 48rpx 40rpx;
  border-radius: 28rpx;
  background: rgba(255, 255, 255, 0.94);
}

.loading-spinner {
  width: 72rpx;
  height: 72rpx;
  border: 6rpx solid #d1d5db;
  border-top-color: #4b5563;
  border-radius: 999rpx;
  animation: spin 0.8s linear infinite;
}

.loading-text {
  margin-top: 36rpx;
  font-size: 30rpx;
  font-weight: 600;
  color: #6b4e2b;
  text-align: center;
}

.ai-bubble {
  position: absolute;
  top: 28rpx;
  left: 28rpx;
  z-index: 2;
  display: flex;
  align-items: flex-start;
  gap: 16rpx;
  width: calc(100% - 56rpx);
  padding: 28rpx 24rpx;
  border-radius: 28rpx;
  background: rgba(255, 255, 255, 0.96);
  box-sizing: border-box;
}

.ai-badge {
  padding: 10rpx 16rpx;
  border-radius: 20rpx;
  background: #111111;
  font-size: 24rpx;
  font-weight: 700;
  line-height: 1;
  color: #ffffff;
}

.ai-comment-text {
  flex: 1;
  font-size: 34rpx;
  font-weight: 600;
  line-height: 1.6;
  color: #2b2b2b;
}

.failed-title {
  font-size: 26rpx;
  line-height: 1.7;
  color: #4b5563;
  text-align: center;
}

.failed-actions {
  display: flex;
  gap: 16rpx;
  margin-top: 28rpx;
}

.primary-action,
.secondary-action,
.replace-button {
  padding: 16rpx 24rpx;
  border-radius: 999rpx;
  font-size: 24rpx;
}

.primary-action {
  background: #111111;
  color: #ffffff;
}

.secondary-action {
  background: #f3f4f6;
  color: #111111;
}

.replace-button {
  position: absolute;
  right: 24rpx;
  bottom: 24rpx;
  z-index: 3;
  background: rgba(17, 17, 17, 0.8);
  color: #ffffff;
}

.story-input {
  width: 100%;
  min-height: 220rpx;
  margin-top: 40rpx;
  font-size: 26rpx;
  line-height: 1.6;
  color: #111111;
}

.setting-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24rpx;
  padding: 28rpx 0;
}

.setting-copy {
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.setting-icon {
  font-size: 28rpx;
  color: #111111;
}

.setting-label {
  font-size: 28rpx;
  color: #111111;
}

.setting-action {
  font-size: 24rpx;
}

.visibility-group {
  display: flex;
  align-items: center;
  padding: 8rpx;
  border-radius: 999rpx;
  background: #f2f2f2;
}

.visibility-button {
  padding: 16rpx 24rpx;
  border-radius: 999rpx;
  font-size: 22rpx;
  color: #6b7280;
}

.visibility-button.active {
  background: #ffffff;
  color: #111111;
  box-shadow: 0 8rpx 16rpx rgba(15, 23, 42, 0.08);
}

@keyframes spin {
  from {
    transform: rotate(0deg);
  }

  to {
    transform: rotate(360deg);
  }
}
</style>
