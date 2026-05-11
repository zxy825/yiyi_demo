<template>
  <view class="page-root">
    <view class="page-body post-page">
      <view class="post-header">
        <button class="close-button" @tap="handleCloseNavigate">
          <text class="close-text">×</text>
        </button>
        <text class="post-title">{{ postData.navTitle }}</text>
        <button class="publish-button" disabled>
          <text>{{ postData.publishLabel }}</text>
        </button>
      </view>

      <view class="upload-card">
        <view class="upload-icon-wrap">
          <text class="upload-icon">▣</text>
        </view>
        <text class="upload-hint muted-text">{{ postData.uploadHint }}</text>
      </view>

      <textarea
        v-model="storyText"
        class="story-input"
        :placeholder="postData.storyPlaceholder"
        maxlength="300"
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
import { ref } from "vue";
import { appData } from "../../mock/app-data";

const postData = appData.post;
const storyText = ref("");
const visibilityOptions = ref(
  postData.visibilityOptions.map((option) => ({
    ...option,
  })),
);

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
 * 更新“谁可以看”的选中状态。
 */
function handleVisibilityChange(optionId) {
  visibilityOptions.value = visibilityOptions.value.map((option) => ({
    ...option,
    selected: option.id === optionId,
  }));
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
  font-size: 32rpx;
  font-weight: 700;
  color: #111111;
  flex: 1;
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

.upload-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  aspect-ratio: 1 / 1;
  margin-top: 36rpx;
  border-radius: 32rpx;
  background: #f5f5f5;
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
</style>
