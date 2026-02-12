## Library Management System

本仓库包含一个完整的图书管理系统，包含三个子项目：

- **library-backend**：后端（Spring Boot 2.7.x, Java 17, Spring Data JPA, MySQL 8, Spring Security + JWT）
- **library-user**：用户端前端（Vue 3 + Vite + Element-Plus + Pinia + Vue Router + Axios）
- **library-admin**：管理端前端（Vue 3 + Vite + Element-Plus + Pinia + Vue Router + Axios + ECharts）

### 目录结构

- `library-backend/`：后端服务
- `library-user/`：用户端前端
- `library-admin/`：管理端前端
- `init.sql`：数据库初始化脚本（含管理员账号 `admin/admin123`）

### 后端运行

1. 确保本地安装了 **JDK 17** 与 **Maven 3.8+**。
2. 确保本地安装并启动 **MySQL 8.0+**，创建数据库（例如 `library_db`）。
3. 根据本地环境修改 `library-backend/src/main/resources/application.yml` 中的数据源配置。
4. 执行：

   ```bash
   cd library-backend
   mvn spring-boot:run
   ```

### 前端运行（library-user / library-admin）

1. 确保本地安装了 **Node.js 16+** 和 **npm** 或 **pnpm/yarn**。
2. 分别进入子目录安装依赖并启动开发服务器：

   ```bash
   cd library-user
   npm install
   npm run dev

   cd ../library-admin
   npm install
   npm run dev
   ```

### 数据库初始化

1. 在 MySQL 中创建数据库，例如：

   ```sql
   CREATE DATABASE library_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. 在该数据库中执行根目录下的 `init.sql` 脚本。
3. 初始化管理员账号为：`admin / admin123`。

