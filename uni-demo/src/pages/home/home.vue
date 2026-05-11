<template>
  <view class="page-root">
    <view class="status-bar">
      <text>{{ statusTime }}</text>
      <view class="notch-space"></view>
      <text>5G WiFi</text>
    </view>

    <view class="page-body home-page">
      <view class="home-header">
        <text class="page-title">{{ homeData.title }}</text>
        <view class="header-actions">
          <button class="icon-button action-button" @tap="handleSearchNavigate">
            <text class="action-icon">搜</text>
          </button>
          <button class="icon-button action-button" @tap="handlePostNavigate">
            <text class="action-icon">+</text>
          </button>
        </view>
      </view>

      <scroll-view class="category-scroll" scroll-x="true" show-scrollbar="false">
        <view class="category-row">
          <view
            v-for="category in homeData.categories"
            :key="category.id"
            class="pill-chip"
            :class="{ active: category.active }"
          >
            <text>{{ category.label }}</text>
          </view>
        </view>
      </scroll-view>

      <view class="feed-grid">
        <view v-for="item in homeData.feed" :key="item.id" class="feed-card">
          <image class="feed-image" :src="item.imageUrl" mode="widthFix"></image>
          <view class="feed-body">
            <text class="feed-title">{{ item.title }}</text>
            <view class="tag-row">
              <text v-for="tag in item.tags" :key="tag" class="tag-chip">{{ tag }}</text>
            </view>
            <view class="feed-footer">
              <view class="user-row">
                <image class="avatar-image" :src="item.avatarUrl" mode="aspectFill"></image>
                <text class="user-name">{{ item.userName }}</text>
              </view>
              <view class="like-row">
                <text class="like-icon">{{ item.liked ? "♥" : "♡" }}</text>
                <text class="like-text">{{ item.likes }}</text>
              </view>
            </view>
          </view>
        </view>
      </view>
    </view>

    <view class="tab-bar">
      <button v-for="tab in pageTabs" :key="tab.id" class="tab-item" @tap="handleTabNavigate(tab.id)">
        <image class="tab-icon" :src="tab.active ? tab.activeIcon : tab.icon" mode="aspectFit"></image>
        <text class="tab-label" :class="{ active: tab.active }">{{ tab.label }}</text>
        <view class="tab-dot" :class="{ active: tab.active }"></view>
      </button>
      <view class="bottom-safe-space"></view>
    </view>
  </view>
</template>

<script setup>
import { appData } from "../../mock/app-data";

const statusTime = appData.statusTime;
const homeData = appData.home;
const tabRouteMap = {
  square: "/pages/home/home",
  wardrobe: "/pages/wardrobe/wardrobe",
  matching: "/pages/matching/matching",
  mine: "/pages/profile/profile",
};
const pageTabs = appData.tabs.map((tab) => ({
  ...tab,
  active: tab.id === "square",
}));

/**
 * 跳转到搜索页。
 */
function handleSearchNavigate() {
  uni.navigateTo({
    url: "/pages/search/search",
  });
}

/**
 * 跳转到发布页。
 */
function handlePostNavigate() {
  uni.navigateTo({
    url: "/pages/post/post",
  });
}

/**
 * 在四个主页面之间切换。
 */
function handleTabNavigate(tabId) {
  if (tabId === "square") {
    return;
  }

  uni.reLaunch({
    url: tabRouteMap[tabId],
  });
}
</script>

<style scoped lang="scss">
.home-page {
  padding-bottom: 220rpx;
}

.home-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  /* #ifdef MP-WEIXIN */
  padding-right: 190rpx;
  /* #endif */
}

.page-title {
  font-size: 44rpx;
  font-weight: 700;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.action-button {
  background: #ffffff;
}

.action-icon {
  font-size: 32rpx;
  font-weight: 700;
  color: #000000;
}

.category-scroll {
  margin-top: 32rpx;
  white-space: nowrap;
}

.category-row {
  display: inline-flex;
  gap: 16rpx;
  padding-bottom: 8rpx;
}

.feed-grid {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  margin-top: 24rpx;
  gap: 24rpx 0;
}

.feed-card {
  width: 328rpx;
  overflow: hidden;
  border-radius: 32rpx;
  background: #ffffff;
}

.feed-image {
  width: 328rpx;
  border-radius: 32rpx;
  background: #f5f5f5;
}

.feed-body {
  padding: 20rpx 4rpx 8rpx;
}

.feed-title {
  display: -webkit-box;
  overflow: hidden;
  font-size: 28rpx;
  font-weight: 600;
  line-height: 1.45;
  color: #111111;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
}

.tag-row {
  display: flex;
  flex-wrap: wrap;
  gap: 8rpx;
  margin-top: 12rpx;
}

.tag-chip {
  padding: 6rpx 14rpx;
  border-radius: 999rpx;
  background: #f7f7f7;
  font-size: 20rpx;
  color: #666666;
}

.feed-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12rpx;
  margin-top: 20rpx;
}

.user-row {
  display: flex;
  flex: 1;
  align-items: center;
  min-width: 0;
}

.avatar-image {
  width: 48rpx;
  height: 48rpx;
  border-radius: 999rpx;
  background: #e5e7eb;
}

.user-name {
  margin-left: 10rpx;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-size: 22rpx;
  color: #4b5563;
}

.like-row {
  display: flex;
  align-items: center;
  gap: 6rpx;
  font-size: 22rpx;
  color: #4b5563;
}

.like-icon {
  font-size: 24rpx;
}

.tab-bar {
  position: fixed;
  right: 0;
  bottom: 0;
  left: 0;
  background: #ffffff;
  border-top: 2rpx solid #f1f5f9;
}

.tab-item {
  display: inline-flex;
  width: 25%;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding-top: 16rpx;
}

.tab-label {
  font-size: 22rpx;
  color: #9ca3af;
}

.tab-label.active {
  color: #000000;
  font-weight: 600;
}

.tab-dot {
  width: 8rpx;
  height: 8rpx;
  margin-top: 8rpx;
  border-radius: 999rpx;
  background: transparent;
}

.tab-dot.active {
  background: #000000;
}
</style>
