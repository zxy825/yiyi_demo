const svgToBase64 = (svg) => `data:image/svg+xml;utf8,${encodeURIComponent(svg)}`;

const squareInactive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#9ca3af" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="4" y="4" width="6" height="6" rx="1"/><rect x="14" y="4" width="6" height="6" rx="1"/><rect x="4" y="14" width="6" height="6" rx="1"/><rect x="14" y="14" width="6" height="6" rx="1"/></svg>');
const squareActive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#000000" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><rect x="4" y="4" width="6" height="6" rx="1"/><rect x="14" y="4" width="6" height="6" rx="1"/><rect x="4" y="14" width="6" height="6" rx="1"/><rect x="14" y="14" width="6" height="6" rx="1"/></svg>');

const wardrobeInactive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#9ca3af" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M20.66 6.98l-3.23-1.62A3.01 3.01 0 0016.09 5H7.91a3.01 3.01 0 00-1.34.36L3.34 6.98a1.5 1.5 0 00-.58 2.06l.8 1.4a1.5 1.5 0 002.06.58L6 10.8V19a2 2 0 002 2h8a2 2 0 002-2v-8.2l.38.22a1.5 1.5 0 002.06-.58l.8-1.4a1.5 1.5 0 00-.58-2.06z"/></svg>');
const wardrobeActive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#000000" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M20.66 6.98l-3.23-1.62A3.01 3.01 0 0016.09 5H7.91a3.01 3.01 0 00-1.34.36L3.34 6.98a1.5 1.5 0 00-.58 2.06l.8 1.4a1.5 1.5 0 002.06.58L6 10.8V19a2 2 0 002 2h8a2 2 0 002-2v-8.2l.38.22a1.5 1.5 0 002.06-.58l.8-1.4a1.5 1.5 0 00-.58-2.06z"/></svg>');

const matchingInactive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#9ca3af" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M12 2l1.09 3.26L16 6l-3 2.18L14 12l-2-1.5L10 12l1-3.82L8 6l2.91-.74L12 2z"/><path d="M20 14l.54 1.63L22 16l-1.46.37L20 18l-.54-1.63L18 16l1.46-.37L20 14z"/></svg>');
const matchingActive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#000000" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 2l1.09 3.26L16 6l-3 2.18L14 12l-2-1.5L10 12l1-3.82L8 6l2.91-.74L12 2z"/><path d="M20 14l.54 1.63L22 16l-1.46.37L20 18l-.54-1.63L18 16l1.46-.37L20 14z"/></svg>');

const mineInactive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#9ca3af" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="8" r="4"/><path d="M5 20c1.5-3 4-4 7-4s5.5 1 7 4"/></svg>');
const mineActive = svgToBase64('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#000000" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="8" r="4"/><path d="M5 20c1.5-3 4-4 7-4s5.5 1 7 4"/></svg>');

export const appData = {
  statusTime: "9:41",
  home: {
    title: "穿搭广场",
    categories: [
      { id: "rec", label: "推荐", active: true },
      { id: "min", label: "极简", active: false },
      { id: "commute", label: "通勤", active: false },
      { id: "retro", label: "复古", active: false },
      { id: "street", label: "街头", active: false },
    ],
    feed: [
      {
        id: "1",
        imageUrl: "https://picsum.photos/seed/outfit1/400/520",
        title: "温柔紫色系秋日通勤穿搭 ✨",
        tags: ["#通勤", "#温柔系"],
        userName: "小樱花 🌸",
        avatarUrl: "https://picsum.photos/seed/ava1/80/80",
        likes: "2.3k",
        liked: false,
      },
      {
        id: "2",
        imageUrl: "https://picsum.photos/seed/outfit2/400/480",
        title: "极简黑白｜一周不重样",
        tags: ["#极简", "#黑白"],
        userName: "阿树",
        avatarUrl: "https://picsum.photos/seed/ava2/80/80",
        likes: "891",
        liked: true,
      },
      {
        id: "3",
        imageUrl: "https://picsum.photos/seed/outfit3/400/560",
        title: "复古格纹西装穿搭",
        tags: ["#复古", "#西装"],
        userName: "周一",
        avatarUrl: "https://picsum.photos/seed/ava3/80/80",
        likes: "1.1k",
        liked: false,
      },
      {
        id: "4",
        imageUrl: "https://picsum.photos/seed/outfit4/400/500",
        title: "街头风卫衣叠穿",
        tags: ["#街头", "#叠穿"],
        userName: "Kiki",
        avatarUrl: "https://picsum.photos/seed/ava4/80/80",
        likes: "456",
        liked: false,
      },
    ],
  },
  search: {
    placeholder: "搜索穿搭、单品、品牌...",
    photoIdentify: {
      title: "拍照识衣",
      subtitle: "拍摄/导入图片，识别服饰单品",
    },
    hotTitle: "热搜榜",
    hotTags: [
      { text: "小个子显高穿搭", highlight: true },
      { text: "通勤ins风", highlight: true },
      { text: "法式碎花裙", highlight: true },
      { text: "针织开衫穿搭", highlight: false },
      { text: "夏日清凉look", highlight: false },
      { text: "约会穿搭", highlight: false },
    ],
    recentTitle: "最近搜索",
    recentClearLabel: "清除",
    recentItems: ["通勤穿搭", "ZARA", "碎花裙"],
  },
  post: {
    navTitle: "发布 OOTD",
    publishLabel: "发布",
    uploadHint: "点击上传今日穿搭",
    uploadingText: "图片上传中...",
    aiLoadingText: "AI 正在生成专属穿搭哲思...",
    aiRetryLabel: "重新生成",
    aiSkipLabel: "跳过 AI 继续发布",
    aiFailedText: "AI 暂时没有给出灵感，你可以重试，或直接发布今日穿搭。",
    storyPlaceholder: "写下你和今日穿搭的小故事...",
    locationLabel: "所在位置",
    locationAction: "自动获取 >",
    visibilityLabel: "谁可以看",
    visibilityOptions: [
      { id: "public", label: "公开", selected: true },
      { id: "friends", label: "好友", selected: false },
      { id: "private", label: "私密", selected: false },
    ],
  },
  wardrobe: {
    title: "我的衣橱",
    summary: "8件衣物 · 1件心愿",
    reportLabel: "衣橱报告",
    primaryCta: "AI拍照录入",
    secondaryCta: "批量导入",
    categories: [
      { id: "all", label: "全部", count: null, active: true },
      { id: "top", label: "上衣", count: 3, active: false },
      { id: "pants", label: "裤子", count: 0, active: false },
      { id: "skirt", label: "裙子", count: 3, active: false },
      { id: "coat", label: "外套", count: 1, active: false },
      { id: "acc", label: "配件", count: 2, active: false },
    ],
    items: [
      {
        id: "w1",
        imageUrl: "https://picsum.photos/seed/ward1/400/480",
        name: "米白针织开衫",
        tags: ["#百搭", "#显瘦"],
        wearCount: 28,
        price: "¥199",
        status: "在穿",
      },
      {
        id: "w2",
        imageUrl: "https://picsum.photos/seed/ward2/400/440",
        name: "高腰直筒牛仔裤",
        tags: ["#通勤", "#显瘦"],
        wearCount: 12,
        price: "¥299",
        status: "",
      },
      {
        id: "w3",
        imageUrl: "https://picsum.photos/seed/ward3/400/500",
        name: "法式碎花半裙",
        tags: ["#约会"],
        wearCount: 6,
        price: "¥159",
        status: "",
      },
      {
        id: "w4",
        imageUrl: "https://picsum.photos/seed/ward4/400/460",
        name: "黑色西装外套",
        tags: ["#通勤", "#百搭"],
        wearCount: 15,
        price: "¥459",
        status: "在穿",
      },
    ],
  },
  matching: {
    title: "智能搭配",
    subtitle: "AI 助力高效穿搭",
    aiCard: {
      title: "AI 一键穿搭",
      subtitle: "基于衣橱自动生成最佳方案",
    },
    diyCard: {
      title: "DIY 手动搭配",
      subtitle: "拖拽衣物自由组合搭配",
    },
    planTitle: "穿搭计划",
    calendar: {
      year: 2026,
      month: 5,
      monthLabel: "2026年5月",
      selectedDay: 4,
      dottedDays: [5, 6, 7],
      lastDayShown: 23,
    },
  },
  profile: {
    nickname: "穿搭爱好者",
    bio: "记录每一天的好品味",
    avatarUrl: "https://picsum.photos/seed/profile/120/120",
    menu: [
      { label: "我的收藏", meta: "" },
      { label: "浏览历史", meta: "" },
      { label: "设置", meta: "" },
    ],
  },
  tabs: [
    { id: "square", label: "穿搭广场", activeKey: "square", icon: squareInactive, activeIcon: squareActive },
    { id: "wardrobe", label: "我的衣橱", activeKey: "wardrobe", icon: wardrobeInactive, activeIcon: wardrobeActive },
    { id: "matching", label: "智能搭配", activeKey: "matching", icon: matchingInactive, activeIcon: matchingActive },
    { id: "mine", label: "我的", activeKey: "mine", icon: mineInactive, activeIcon: mineActive },
  ],
};
