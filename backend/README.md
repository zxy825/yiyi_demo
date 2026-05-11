# OOTD Backend

这是当前仓库的 OOTD 发布后端服务，技术栈为 `Java 17 + Spring Boot + MySQL + Flyway`。

## 已实现能力

- `POST /api/files/upload`：上传单张 OOTD 图片到本地磁盘。
- `POST /api/ootd/ai-comment`：调用通义千问 VL 读取图片并生成穿搭哲思。
- `POST /api/ootd/posts`：发布一条 OOTD。
- `GET /api/ootd/posts`：查询公开穿搭广场列表。

## 本地启动前准备

1. 创建数据库：`yiyi_ootd`
2. 修改 `src/main/resources/application.yml` 中的 MySQL 用户名和密码
3. 配置环境变量：`QWEN_API_KEY` 或 `DASHSCOPE_API_KEY`

Flyway 会在应用启动时自动执行 `db/migration/V1__init_ootd_tables.sql` 建表。

## 本地启动

```bash
mvn spring-boot:run
```

默认端口：`8080`

默认图片静态访问前缀：`/static/ootd/**`

## 说明

- 首版按单用户 MVP 实现，`user_id` 固定写入 `1`
- `visibility` 保留 `public / friends / private` 三档，但 `friends` 首期仅存储状态
- AI 视觉识别使用通义千问 VL，并通过 Base64 直传本地上传图片内容
- AI 生成失败时，前端可选择跳过 AI 继续发布
