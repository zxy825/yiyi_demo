<template>
  <view class="page-root page-muted">
    <view class="status-bar matching-status-bar">
      <text>{{ statusTime }}</text>
      <view class="notch-space"></view>
      <text>5G WiFi</text>
    </view>

    <view class="page-body matching-page">
      <text class="page-title">{{ matchingData.title }}</text>
      <text class="page-subtitle muted-text">{{ matchingData.subtitle }}</text>

      <view class="feature-card feature-card-dark">
        <view class="feature-icon feature-icon-dark">
          <text class="feature-icon-text">AI</text>
        </view>
        <view class="feature-copy">
          <text class="feature-title feature-title-dark">{{ matchingData.aiCard.title }}</text>
          <text class="feature-subtitle feature-subtitle-dark">{{ matchingData.aiCard.subtitle }}</text>
        </view>
      </view>

      <view class="feature-card feature-card-light">
        <view class="feature-icon feature-icon-light">
          <text class="feature-icon-text feature-icon-text-dark">搭</text>
        </view>
        <view class="feature-copy">
          <text class="feature-title">{{ matchingData.diyCard.title }}</text>
          <text class="feature-subtitle muted-text">{{ matchingData.diyCard.subtitle }}</text>
        </view>
      </view>

      <view class="section-head">
        <text class="section-title">{{ matchingData.planTitle }}</text>
        <view class="section-actions">
          <view class="round-action">
            <text class="round-action-text">衣</text>
          </view>
          <view class="round-action">
            <text class="round-action-text">铃</text>
          </view>
        </view>
      </view>

      <view class="calendar-card card-panel">
        <text class="calendar-month">{{ calendar.monthLabel }}</text>
        <view class="week-row">
          <text v-for="day in weekdayLabels" :key="day" class="week-label">{{ day }}</text>
        </view>
        <view class="calendar-grid">
          <view v-for="cell in calendarCells" :key="cell.key" class="calendar-cell" :class="{ empty: cell.empty }">
            <template v-if="!cell.empty">
              <view class="day-circle" :class="{ active: cell.selected }">
                <text class="day-text" :class="{ active: cell.selected }">{{ cell.day }}</text>
              </view>
              <view class="day-dot" :class="{ active: cell.dotted }"></view>
            </template>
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
const matchingData = appData.matching;
const calendar = matchingData.calendar;
const weekdayLabels = ["日", "一", "二", "三", "四", "五", "六"];
const tabRouteMap = {
  square: "/pages/home/home",
  wardrobe: "/pages/wardrobe/wardrobe",
  matching: "/pages/matching/matching",
  mine: "/pages/profile/profile",
};
const pageTabs = appData.tabs.map((tab) => ({
  ...tab,
  active: tab.id === "matching",
}));
const calendarCells = buildCalendarCells(calendar);

/**
 * 生成带空白占位的日历单元。
 */
function buildCalendarCells(source) {
  const cells = [];
  const firstWeekDay = new Date(source.year, source.month - 1, 1).getDay();
  const dottedDays = new Set(source.dottedDays);

  for (let index = 0; index < firstWeekDay; index += 1) {
    cells.push({
      key: `empty-${index}`,
      empty: true,
    });
  }

  for (let day = 1; day <= source.lastDayShown; day += 1) {
    cells.push({
      key: `day-${day}`,
      day,
      empty: false,
      selected: day === source.selectedDay,
      dotted: dottedDays.has(day),
    });
  }

  return cells;
}

/**
 * 在四个主页面之间切换。
 */
function handleTabNavigate(tabId) {
  if (tabId === "matching") {
    return;
  }

  uni.reLaunch({
    url: tabRouteMap[tabId],
  });
}
</script>

<style scoped lang="scss">
.matching-status-bar {
  background: #f9f9f9;
}

.matching-page {
  min-height: 100vh;
  padding-bottom: 220rpx;
  background: #f9f9f9;
}

.page-title {
  display: block;
  font-size: 48rpx;
  font-weight: 700;
  color: #1a1a1a;
}

.page-subtitle {
  display: block;
  margin-top: 10rpx;
  font-size: 24rpx;
}

.feature-card {
  display: flex;
  align-items: center;
  gap: 24rpx;
  margin-top: 32rpx;
  padding: 32rpx;
  border-radius: 32rpx;
}

.feature-card-dark {
  background: #000000;
  color: #ffffff;
  box-shadow: 0 16rpx 36rpx rgba(15, 23, 42, 0.18);
}

.feature-card-light {
  background: #ffffff;
  border: 2rpx solid #e5e7eb;
}

.feature-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 112rpx;
  height: 112rpx;
  border-radius: 24rpx;
  flex-shrink: 0;
}

.feature-icon-dark {
  background: rgba(255, 255, 255, 0.1);
}

.feature-icon-light {
  background: #f3f4f6;
}

.feature-icon-text {
  font-size: 30rpx;
  font-weight: 700;
  color: #ffffff;
}

.feature-icon-text-dark {
  color: #111111;
}

.feature-copy {
  display: flex;
  flex: 1;
  flex-direction: column;
}

.feature-title {
  font-size: 34rpx;
  font-weight: 700;
  color: #1a1a1a;
}

.feature-title-dark {
  color: #ffffff;
}

.feature-subtitle {
  margin-top: 8rpx;
  font-size: 24rpx;
  line-height: 1.5;
}

.feature-subtitle-dark {
  color: #9ca3af;
}

.section-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24rpx;
  margin-top: 48rpx;
}

.section-title {
  font-size: 32rpx;
  font-weight: 700;
  color: #1a1a1a;
}

.section-actions {
  display: flex;
  gap: 12rpx;
}

.round-action {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 72rpx;
  height: 72rpx;
  border: 2rpx solid #e5e7eb;
  border-radius: 999rpx;
  background: #ffffff;
}

.round-action-text {
  font-size: 22rpx;
  color: #4b5563;
}

.calendar-card {
  margin-top: 24rpx;
  padding: 28rpx;
}

.calendar-month {
  display: block;
  font-size: 26rpx;
  font-weight: 600;
  color: #1a1a1a;
}

.week-row {
  display: flex;
  margin-top: 28rpx;
}

.week-label,
.calendar-cell {
  width: 14.2857%;
  text-align: center;
}

.week-label {
  font-size: 20rpx;
  font-weight: 500;
  color: #9ca3af;
}

.calendar-grid {
  display: flex;
  flex-wrap: wrap;
  margin-top: 14rpx;
}

.calendar-cell {
  display: flex;
  flex-direction: column;
  align-items: center;
  min-height: 84rpx;
  padding-top: 10rpx;
}

.calendar-cell.empty {
  justify-content: center;
}

.day-circle {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 64rpx;
  height: 64rpx;
  border-radius: 999rpx;
}

.day-circle.active {
  background: #000000;
}

.day-text {
  font-size: 24rpx;
  color: #1a1a1a;
}

.day-text.active {
  color: #ffffff;
  font-weight: 600;
}

.day-dot {
  width: 8rpx;
  height: 8rpx;
  margin-top: 8rpx;
  border-radius: 999rpx;
  background: transparent;
}

.day-dot.active {
  background: #000000;
}
</style>
