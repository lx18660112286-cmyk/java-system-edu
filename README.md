# Web Project

本仓库包含两个子项目：

## web-ai-02

Spring Boot 员工管理系统，包含：
- 部门管理（DeptController）
- 员工管理（EmpController）
- 文件上传（UploadController，阿里云 OSS）
- MyBatis 数据访问层
- 日志记录（Logback）

技术栈：Spring Boot + MyBatis + MySQL + 阿里云 OSS

## nginx-1.22.0-web

Nginx 1.22.0 Windows 版本，用于部署前端静态页面。
- `conf/` — Nginx 配置文件
- `html/` — 前端静态资源（HTML/CSS/JS/图片）
- `nginx.exe` — Nginx 可执行文件
