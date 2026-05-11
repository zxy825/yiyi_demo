<template>
  <view class="page-root">
    <view class="status-bar">
      <text>{{ statusTime }}</text>
      <view class="notch-space"></view>
      <text>5G WiFi</text>
    </view>

    <view class="page-body wardrobe-page">
      <view class="wardrobe-header">
        <view class="header-copy">
          <text class="page-title">{{ wardrobeData.title }}</text>
          <text class="page-summary muted-text">{{ wardrobeData.summary }}</text>
        </view>
        <button class="report-button">
          <text>{{ wardrobeData.reportLabel }}</text>
        </button>
      </view>

      <view class="cta-row">
        <button class="primary-cta">
          <text>{{ wardrobeData.primaryCta }}</text>
        </button>
        <button class="secondary-cta">
          <text>{{ wardrobeData.secondaryCta }}</text>
        </button>
      </view>

      <scroll-view class="category-scroll" scroll-x="true" show-scrollbar="false">
        <view class="category-row">
          <view
            v-for="category in wardrobeData.categories"
            :key="category.id"
            class="pill-chip"
            :class="{ active: category.active }"
          >
            <text>{{ formatCategoryLabel(category) }}</text>
          </view>
        </view>
      </scroll-view>

      <view class="item-grid">
        <view v-for="item in wardrobeData.items" :key="item.id" class="item-card">
          <view class="image-wrap">
            <image class="item-image" :src="item.imageUrl" mode="aspectFill"></image>
            <view v-if="item.status" class="status-badge">
              <text>{{ item.status }}</text>
            </view>
          </view>
          <view class="item-body">
            <text class="item-name">{{ item.name }}</text>
            <view class="item-row">
              <view class="tag-row">
                <text v-for="tag in item.tags" :key="tag" class="item-tag">{{ tag }}</text>
              </view>
              <text class="wear-count">穿{{ item.wearCount }}次</text>
            </view>
            <text class="item-price">{{ item.price }}</text>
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
const wardrobeData = appData.wardrobe;
const tabRouteMap = {
  square: "/pages/home/home",
  wardrobe: "/pages/wardrobe/wardrobe",
  matching: "/pages/matching/matching",
  mine: "/pages/profile/profile",
};
const pageTabs = appData.tabs.map((tab) => ({
  ...tab,
  active: tab.id === "wardrobe",
}));

/**
 * 拼接分类文案和数量。
 */
function formatCategoryLabel(category) {
  if (category.count == null) {
    return category.label;
  }

  return `${category.label} ${category.count}`;
}

/**
 * 在四个主页面之间切换。
 */
function handleTabNavigate(tabId) {
  if (tabId === "wardrobe") {
    return;
  }

  uni.reLaunch({
    url: tabRouteMap[tabId],
  });
}
</script>

<style scoped lang="scss">
.wardrobe-page {
  padding-bottom: 220rpx;
}

.wardrobe-header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 16rpx;
}

.header-copy {
  min-width: 0;
}

.page-title {
  font-size: 40rpx;
  font-weight: 700;
  color: #111111;
}

.page-summary {
  display: block;
  margin-top: 10rpx;
  font-size: 24rpx;
}

.report-button {
  flex-shrink: 0;
  padding: 16rpx 24rpx;
  border-radius: 999rpx;
  background: #f3f4f6;
  font-size: 22rpx;
  color: #1f2937;
}

.cta-row {
  display: flex;
  gap: 16rpx;
  margin-top: 36rpx;
}

.primary-cta,
.secondary-cta {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 88rpx;
  border-radius: 999rpx;
  font-size: 24rpx;
  font-weight: 600;
}

.primary-cta {
  flex: 7;
  background: #000000;
  color: #ffffff;
}

.secondary-cta {
  flex: 3;
  border: 2rpx solid #e5e7eb;
  background: #ffffff;
  color: #111111;
}

.category-scroll {
  margin-top: 36rpx;
  white-space: nowrap;
}

.category-row {
  display: inline-flex;
  gap: 16rpx;
  padding-bottom: 8rpx;
}

.item-grid {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  gap: 24rpx 0;
  margin-top: 24rpx;
}

.item-card {
  width: 328rpx;
}

.image-wrap {
  position: relative;
  overflow: hidden;
  border-radius: 24rpx;
  background: #f3f4f6;
}

.item-image {
  width: 328rpx;
  height: 410rpx;
}

.status-badge {
  position: absolute;
  top: 16rpx;
  right: 16rpx;
  padding: 8rpx 16rpx;
  border-radius: 999rpx;
  background: #000000;
  font-size: 18rpx;
  color: #ffffff;
}

.item-body {
  padding: 18rpx 4rpx 8rpx;
}

.item-name {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  line-height: 1.45;
  color: #111111;
}

.item-row {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12rpx;
  margin-top: 14rpx;
}

.tag-row {
  display: flex;
  flex-wrap: wrap;
  gap: 8rpx;
  min-width: 0;
}

.item-tag {
  padding: 6rpx 14rpx;
  border-radius: 999rpx;
  background: #f9fafb;
  font-size: 18rpx;
  color: #6b7280;
}

.wear-count {
  flex-shrink: 0;
  font-size: 18rpx;
  color: #9ca3af;
}

.item-price {
  display: block;
  margin-top: 14rpx;
  font-size: 26rpx;
  font-weight: 700;
  color: #111111;
}
</style>
