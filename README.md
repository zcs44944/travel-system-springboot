<div align="center">

# 🎓 travel-system-springboot · 基于 Spring Boot 的旅游系统

**毕业设计整理 · Spring Boot + MyBatis-Plus + Vue 前后端分离**

<img src="https://img.shields.io/badge/Java-8-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="java" />
<img src="https://img.shields.io/badge/Spring%20Boot-2.2.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="springboot" />
<img src="https://img.shields.io/badge/MyBatis--Plus-2.3-C71A36?style=for-the-badge" alt="mybatis-plus" />
<img src="https://img.shields.io/badge/Vue-2.x%20%2B%20Element%20UI-4FC08D?style=for-the-badge&logo=vuedotjs&logoColor=white" alt="vue" />
<img src="https://img.shields.io/badge/MySQL-5.7%20%2F%208-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="mysql" />

</div>

## 📖 项目简介

`springboot3y0sa1ey` 是一个 **旅游主题的前后端分离系统**（原系统标题：`基于 SpringBoot 的旅游系统设计与实现`），包含 **用户端（front）** 与 **管理端（admin）** 两套 Vue 2 页面和一套 Spring Boot 后端接口。

系统围绕吃、住、行、游做文章：用户端可以浏览景点、酒店、餐厅、旅游攻略与路线规划，收藏、评论、评分、下单（酒店预订、美食订单、门票订单、旅游计划）；管理端负责所有业务数据的维护与订单处理。

> 📦 仓库体积较大（约 330MB），其中绝大部分是 `src/main/resources/static/upload/` 下的演示图片素材，clone 时请耐心等待。

## ✨ 功能模块

### 用户端（front）

- 🏠 首页：轮播图、推荐景点 / 酒店 / 餐厅 / 攻略、新闻公告
- 🏞 景点信息：分类浏览、景点详情、评分与评论、收藏
- 🗺 路线规划：路线分类、路线列表与详情
- 🍜 餐厅信息 & 美食：美食分类、餐厅列表、美食订单
- 🏨 酒店信息：酒店列表、酒店详情、酒店预订订单
- 📝 旅游攻略：攻略分类、攻略列表与详情
- 🎫 旅游计划 & 门票订单：计划列表、下单、订单记录
- 👤 用户注册、登录、个人中心、我的收藏、我的订单、评价
- 💳 支付页面（模拟支付）

### 管理端（admin）

- 🔑 管理员登录（Token 拦截鉴权）
- 👥 管理员管理、用户（游客）管理
- 🏞 景点信息 / 景点分类、🏨 酒店信息、🍜 餐厅信息 / 美食分类
- 🗺 路线规划 / 路线分类、📝 旅游攻略 / 攻略分类
- 🧾 订单：酒店订单、美食订单、门票订单、旅游计划
- ⭐ 评分信息、💬 评论信息（景点 / 酒店 / 路线攻略）、📌 收藏信息
- 📰 新闻资讯 / 新闻分类、🔗 友情链接、ℹ️ 关于我们、系统简介
- 🖼 首页轮播图配置（`config`）、📊 数据统计看板

## 🧱 技术栈

| 分类 | 技术 |
| :--- | :--- |
| 后端框架 | Spring Boot 2.2.2、MyBatis-Plus 2.3、MyBatis、Hutool 4.0.12、Fastjson 1.2.8 |
| 权限认证 | 自定义 Token 拦截器（`AuthorizationInterceptor`），登录后返回 Token 校验 |
| 数据库 | MySQL 5.7 / 8（`mysql-connector-java`，库名 `springboot3y0sa1ey`） |
| 管理端前端 | Vue 2.6 + Element UI 2.15 + Axios + Vue Router + ECharts |
| 用户端前端 | Vue 2.6 + Element UI + Swiper + Axios + 富文本 |
| 构建 / 运行 | Maven、JDK 8、Node.js（仅重新构建前端时需要） |

## 📁 目录结构

```text
travel-system-springboot/
├── pom.xml
├── db/
│   └── springboot3y0sa1ey.sql              # 数据库脚本（自动建库）
└── src/main/
    ├── java/com/
    │   ├── SpringbootSchemaApplication.java # 启动类
    │   ├── config/                          # MyBatis-Plus、拦截器、支付宝等配置
    │   ├── controller/                      # 28 个控制器（景点/酒店/餐厅/攻略/订单/用户…）
    │   ├── dao/ · entity/ · service/        # 分层代码
    │   └── interceptor/ · utils/            # 登录拦截、通用工具
    └── resources/
        ├── application.yml                  # 端口、数据源、MyBatis-Plus 配置
        ├── mapper/*.xml                     # SQL 映射
        ├── admin/admin/                     # 管理端 Vue 源码 + 已构建的 dist
        ├── front/front/                     # 用户端 Vue 源码 + 已构建的 dist
        └── static/upload/                   # 演示图片素材（约 950 张，325MB）
```

## 🚀 快速开始

### 1. 准备环境

- JDK 8
- Maven 3.6+
- MySQL 5.7 / 8（推荐 MySQL 8 或 5.7，`sql_mode` 建议非严格模式）
- 前后端不分离部署，无需安装 Node（`dist` 已预构建）

### 2. 导入数据库

`db/springboot3y0sa1ey.sql` 会自动创建数据库 `springboot3y0sa1ey` 并导入 27 张表及演示数据。直接执行即可：

```bash
mysql -uroot -p < db/springboot3y0sa1ey.sql
```

### 3. 修改后端配置

编辑 `src/main/resources/application.yml`，按本机情况修改：

```yaml
server:
  port: 8080
  servlet:
    context-path: /springboot3y0sa1ey   # 上下文路径，前端请求地址与此对应

spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/springboot3y0sa1ey?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=GMT%2B8
    username: root
    password: 123456
```

> ⚠️ 原配置连接的是 **3307** 端口、密码 `123456`，请改成自己的 MySQL 端口（通常为 3306）和密码。

### 4. 启动项目

方式一（IDEA）：直接运行 `com.SpringbootSchemaApplication` 的 `main` 方法。  
方式二（命令行）：

```bash
mvn spring-boot:run
# 或打包后运行
mvn clean package -DskipTests
java -jar target/springboot3y0sa1ey-0.0.1-SNAPSHOT.jar
```

### 5. 访问地址

| 入口 | 地址 |
| :--- | :--- |
| 用户端首页 | http://localhost:8080/springboot3y0sa1ey/front/front/dist/index.html |
| 管理端后台 | http://localhost:8080/springboot3y0sa1ey/admin/admin/dist/index.html |

> 若访问 404，请确认 `src/main/resources/front/front/dist/index.html`、`admin/admin/dist/index.html` 存在；`InterceptorConfig` 已把 `classpath:/front/`、`classpath:/admin/` 映射为静态资源目录。
> 重新打包前端：进入 `src/main/resources/front/front`（或 `admin/admin`）执行 `npm install && npm run build`。原项目自带的 `0-install.bat / 1-run.bat / 2-build.bat` 也可以参考。

### 6. 内置账号

| 角色 | 账号 | 密码 | 入口 |
| :--- | :--- | :--- | :--- |
| 管理员 | `admin` | `admin` | 管理端 `/admin/admin/dist/index.html` |
| 普通用户 | `账号1`（或 `账号2`、`账号3`…） | `123456` | 用户端 `/front/front/dist/index.html` |

## ⚠️ 注意事项 / 已知问题

- 这是一个 **毕业设计 / 课程设计参考项目**，代码生成器痕迹明显（控制器与 Vue 页面高度模板化），适合用来学习前后端分离项目的整体结构、订单/收藏/评论等业务写法；**请勿直接原样提交作为自己的毕业设计**。
- 技术栈较旧（Spring Boot 2.2 + Vue 2，`pom.xml` 中保留但未启用的 Shiro 1.3.2 依赖存在历史漏洞），**不要直接部署到公网**。
- 原配置数据库端口为 `3307`，未改会报 `Connection refused`。
- `application.yml` 中上传限制较大（300MB），演示素材放在 `static/upload/`；仓库已剔除 `target/` 与前端 `*.map` 以减小体积。
- 支付相关（`pay.vue` / `AlipayConfig`）未接入真实支付，`AlipayConfig` 为空实现。
- 前端 `publicPath` 为相对路径 `././`，必须通过上述完整 URL 访问 dist 页面，直接打开文件或部署到其他路径可能白屏。

## 📜 声明

- 本项目为个人在校期间的毕业设计整理存档，**仅供学习交流**，请勿用于商业用途。
- 项目中的图片素材、代码模板来自公开资源，版权归原作者所有；如有侵权请联系删除。

## ☕ 支持一下

<p align="center">
  <i>代码不易，如果这个项目帮到了你，欢迎请我喝杯咖啡、给我加个油 ⚡</i>
</p>

<p align="center">
  <img src="./assets/reward-code.png" width="190" alt="微信赞赏码" />
</p>

<p align="center">
  <sub>📱 微信扫一扫 · 金额随意 · 感谢每一份支持 💛</sub>
</p>

---

<div align="center"><sub>整理自在校毕业设计 · 仓库维护：<a href="https://github.com/zcs44944">zcs44944</a></sub></div>
