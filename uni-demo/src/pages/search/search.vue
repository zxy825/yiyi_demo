<template>
  <view class="page-root page-muted">
    <view class="status-bar search-status-bar">
      <text>{{ statusTime }}</text>
      <view class="notch-space"></view>
      <text>5G WiFi</text>
    </view>

    <view class="page-body search-page">
      <view class="search-bar-row">
        <button class="icon-button search-back-button" @tap="handleBackNavigate">
          <text class="back-icon">‹</text>
        </button>
        <view class="search-input-wrap">
          <text class="search-prefix">搜</text>
          <input
            v-model="searchKeyword"
            class="search-input"
            :placeholder="searchData.placeholder"
            confirm-type="search"
          />
        </view>
        <button class="search-submit-button">
          <text>搜索</text>
        </button>
      </view>

      <view class="photo-card card-panel">
        <view class="photo-icon-wrap">
          <text class="photo-icon">⌘</text>
        </view>
        <view class="photo-copy">
          <text class="photo-title">{{ searchData.photoIdentify.title }}</text>
          <text class="photo-subtitle muted-text">{{ searchData.photoIdentify.subtitle }}</text>
        </view>
        <text class="photo-arrow">›</text>
      </view>

      <view class="section-block">
        <text class="section-title">{{ searchData.hotTitle }}</text>
        <view class="tag-list">
          <button
            v-for="tag in searchData.hotTags"
            :key="tag.text"
            class="hot-tag-button"
            :class="{ active: searchKeyword === tag.text }"
            @tap="handleHotTagSelect(tag.text)"
          >
            <text>{{ tag.text }}</text>
          </button>
        </view>
      </view>

      <view class="section-block">
        <view class="section-head">
          <text class="section-title">{{ searchData.recentTitle }}</text>
          <button class="clear-button" @tap="handleClearRecent">
            <text>{{ searchData.recentClearLabel }}</text>
          </button>
        </view>
        <view class="recent-panel card-panel">
          <view v-if="recentItems.length === 0" class="empty-state">
            <text class="muted-text">暂无最近搜索</text>
          </view>
          <view v-for="item in recentItems" :key="item" class="recent-item" @tap="handleHotTagSelect(item)">
            <text class="recent-icon">⌕</text>
            <text class="recent-text">{{ item }}</text>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref } from "vue";
import { appData } from "../../mock/app-data";

const statusTime = appData.statusTime;
const searchData = appData.search;
const searchKeyword = ref("");
const recentItems = ref([...searchData.recentItems]);

/**
 * 返回上一页；若当前没有可回退页面，则兜底回到首页。
 */
function handleBackNavigate() {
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
 * 选中一个热搜或历史关键词，并同步到输入框。
 */
function handleHotTagSelect(keyword) {
  searchKeyword.value = keyword;
}

/**
 * 清空最近搜索列表。
 */
function handleClearRecent() {
  recentItems.value = [];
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
.search-status-bar {
  background: #f8f8f8;
}

.search-page {
  min-height: 100vh;
  background: #f8f8f8;
}

.search-bar-row {
  display: flex;
  align-items: center;
  gap: 16rpx;
}

.search-back-button {
  background: #f2f2f2;
}

.back-icon {
  font-size: 44rpx;
  line-height: 1;
  color: #000000;
}

.search-input-wrap {
  display: flex;
  flex: 1;
  align-items: center;
  height: 80rpx;
  padding: 0 24rpx;
  border-radius: 999rpx;
  background: #f2f2f2;
}

.search-prefix {
  margin-right: 12rpx;
  font-size: 24rpx;
  color: #999999;
}

.search-input {
  flex: 1;
  height: 80rpx;
  font-size: 26rpx;
  color: #111111;
}

.search-submit-button {
  padding: 20rpx 28rpx;
  border-radius: 999rpx;
  background: #000000;
  font-size: 24rpx;
  color: #ffffff;
}

.photo-card {
  display: flex;
  align-items: center;
  gap: 20rpx;
  margin-top: 48rpx;
  padding: 28rpx;
}

.photo-icon-wrap {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 96rpx;
  height: 96rpx;
  border-radius: 24rpx;
  background: #000000;
}

.photo-icon {
  font-size: 42rpx;
  color: #ffffff;
}

.photo-copy {
  display: flex;
  flex: 1;
  flex-direction: column;
}

.photo-title {
  font-size: 32rpx;
  font-weight: 700;
  color: #111111;
}

.photo-subtitle {
  margin-top: 8rpx;
  font-size: 22rpx;
}

.photo-arrow {
  font-size: 34rpx;
  color: #9ca3af;
}

.section-block {
  margin-top: 48rpx;
}

.section-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.section-title {
  font-size: 32rpx;
  font-weight: 700;
  color: #111111;
}

.clear-button {
  font-size: 22rpx;
  color: #999999;
}

.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 16rpx;
  margin-top: 24rpx;
}

.hot-tag-button {
  padding: 18rpx 28rpx;
  border-radius: 999rpx;
  background: #f2f2f2;
  font-size: 22rpx;
  color: #374151;
}

.hot-tag-button.active {
  background: #000000;
  color: #ffffff;
}

.recent-panel {
  overflow: hidden;
  margin-top: 20rpx;
}

.recent-item {
  display: flex;
  align-items: center;
  gap: 16rpx;
  padding: 28rpx;
  border-bottom: 2rpx solid #f2f2f2;
}

.recent-item:last-child {
  border-bottom: none;
}

.recent-icon {
  font-size: 24rpx;
  color: #999999;
}

.recent-text {
  font-size: 26rpx;
  color: #111111;
}

.empty-state {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 160rpx;
}
</style>
