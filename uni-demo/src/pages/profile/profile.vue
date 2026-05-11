<template>
  <view class="page-root">
    <view class="status-bar">
      <text>{{ statusTime }}</text>
      <view class="notch-space"></view>
      <text>5G WiFi</text>
    </view>

    <view class="page-body profile-page">
      <view class="profile-head">
        <image class="avatar-image" :src="profileData.avatarUrl" mode="aspectFill"></image>
        <text class="nickname">{{ profileData.nickname }}</text>
        <text class="bio muted-text">{{ profileData.bio }}</text>
      </view>

      <view class="menu-panel card-panel">
        <view v-for="item in profileData.menu" :key="item.label" class="menu-item">
          <text class="menu-label">{{ item.label }}</text>
          <text class="menu-arrow">›</text>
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
const profileData = appData.profile;
const tabRouteMap = {
  square: "/pages/home/home",
  wardrobe: "/pages/wardrobe/wardrobe",
  matching: "/pages/matching/matching",
  mine: "/pages/profile/profile",
};
const pageTabs = appData.tabs.map((tab) => ({
  ...tab,
  active: tab.id === "mine",
}));

/**
 * 在四个主页面之间切换。
 */
function handleTabNavigate(tabId) {
  if (tabId === "mine") {
    return;
  }

  uni.reLaunch({
    url: tabRouteMap[tabId],
  });
}
</script>

<style scoped lang="scss">
.profile-page {
  padding-top: 48rpx;
  padding-bottom: 220rpx;
}

.profile-head {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.avatar-image {
  width: 192rpx;
  height: 192rpx;
  border-radius: 999rpx;
  background: #f3f4f6;
}

.nickname {
  display: block;
  margin-top: 28rpx;
  font-size: 40rpx;
  font-weight: 700;
  color: #111111;
}

.bio {
  display: block;
  margin-top: 14rpx;
  font-size: 24rpx;
  line-height: 1.6;
  text-align: center;
}

.menu-panel {
  overflow: hidden;
  margin-top: 56rpx;
}

.menu-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 28rpx 32rpx;
  border-bottom: 2rpx solid #f3f4f6;
}

.menu-item:last-child {
  border-bottom: none;
}

.menu-label {
  font-size: 28rpx;
  color: #111111;
}

.menu-arrow {
  font-size: 30rpx;
  color: #d1d5db;
}
</style>
