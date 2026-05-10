# 静态资源

原型页默认使用 `js/mock-data.js` 中的远程占位图（picsum）。若要改为本地图片：

1. 将图片放入本目录。
2. 在 `mock-data.js` 里把对应条目的 `imageUrl` 改为相对路径，例如 `../assets/your-photo.jpg`。

工作区内若已有 Figma 导出 PNG，可按文件名替换 `imageUrl`。
