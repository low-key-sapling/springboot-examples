# Spring Boot Examples (Maven 多模块示例)

一个基于 **Spring Boot 3.3 + Maven 多模块结构** 的学习与演示项目，适合用于整理和管理多个 Spring Boot 示例应用。  
统一依赖管理、模块独立运行、公共组件可复用。

---

## 📁 项目结构

```
springboot-examples/
│
├── pom.xml                 # 父项目：统一管理依赖和版本
│
├── common/                 # 公共模块（工具类、通用返回体等）
│   └── com.lowkey.common
│
├── example-web/            # Web 示例模块
│   ├── WebExampleApplication.java
│   └── HelloController.java
│
└── example-redis/          # Redis 示例模块
    ├── RedisExampleApplication.java
    └── RedisController.java
```

---

## ⚙️ 环境要求

| 工具 | 版本 |
|------|------|
| JDK  | 17+ |
| Maven | 3.8+ |
| Spring Boot | 3.3.2 |
| Redis | 本地或远程 Redis 服务（用于 example-redis 模块） |

---

## 🚀 快速开始

### 1. 导入项目

在 IDEA 中：
- 打开根目录 `springboot-examples/pom.xml`
- 等待 Maven 自动加载所有模块

### 2. 构建所有模块
```bash
mvn clean install
```

---

## 🧩 模块说明

### 🧱 common 模块
通用模块，提供：
- `Result<T>` 通用响应封装；
- 可扩展通用异常、工具类、配置等。

---

### 🌐 example-web 模块
基础 Web 应用示例。

**启动类：**
```java
com.lowkey.web.WebExampleApplication
```

**测试接口：**
```
GET http://localhost:8080/hello
```
**返回示例：**
```json
{
  "code": 200,
  "message": "success",
  "data": "Hello from example-web!"
}
```

---

### 🧠 example-redis 模块
Redis 操作示例。

**启动类：**
```java
com.lowkey.redis.RedisExampleApplication
```

**测试接口：**
| 操作 | 方法 | URL | 示例 |
|------|------|------|------|
| 写入键值 | POST | `/redis/set?key=name&value=lowkey` | 设置数据 |
| 获取键值 | GET | `/redis/get?key=name` | 返回 `"lowkey"` |

> ⚠️ 请确保本地 Redis 已启动（默认端口 6379）。

---

## 🧰 常见命令

```bash
# 构建整个项目
mvn clean install

# 仅运行 Web 模块
mvn -pl example-web spring-boot:run

# 仅运行 Redis 模块
mvn -pl example-redis spring-boot:run
```

---

## 📦 未来扩展示例
你可以轻松添加新的模块：
- `example-jpa`：Spring Data JPA 数据库操作  
- `example-security`：JWT + Spring Security  
- `example-task`：定时任务与异步任务  

添加步骤：
1. 在父 `pom.xml` 中添加 `<module>example-xxx</module>`
2. 在对应目录创建模块 pom 和启动类即可。

---

## 🧑‍💻 作者信息
**Author:** lowkey  
**Package:** `com.lowkey`  
**Version:** 1.0.0  
**Created:** 2025-11

---

> 💬 这是一个非常适合个人学习、团队演示和内部培训的 Spring Boot 多模块模板工程。
> 你可以用它快速组织和管理不同场景的 Spring Boot 示例。
