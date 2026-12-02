<div align="center">

# **省钱兄 JAVA 预约理发系统全套开源（JAVA + Uni-app + Vue）**

**服务端 · 管理端 · 用户端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-功能说明.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.11-6DB33F.svg)](docs/服务端-功能说明.md)
[![Vue](https://img.shields.io/badge/Vue-3.5-42b883.svg)](lifadian-admin/package.json)
[![uni-app](https://img.shields.io/badge/uni--app-用户端-2b9939.svg)](lifadian-uniapp/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄预约理发系统全套开源**是一套面向 **美发门店预约、发型师接单、多门店加盟与平台运营** 场景的 **同城预约理发平台**，内置 **门店与服务展示、发型师预约、服务详情下单、订单核销、商家中心、理发师中心、VIP 会员、钱包与优惠券、U 礼卡、加盟与招聘、在线客服与消息** 等能力，采用前后端分离架构，**服务端、管理端与 C 端用户应用** 源码完整开放。

服务端基于 **Spring Boot 2.6.11**（**Java 8**）与 **MyBatis-Plus** 构建，采用多模块单体工程，负责 REST 接口、定时任务、数据库访问，以及短信、对象存储、支付、WebSocket、文件上传等外部能力。  
管理端基于 **Vue 3 + Element Plus + Vite** 开发，供平台运营在电脑浏览器中维护 **门店与服务、发型师与预约、订单与用户、会员与营销、财务与系统配置、首页装修** 等。  
用户端基于 **uni-app（Vue）** 开发，应用名「**码兄理发店**」，覆盖 **H5** 与微信小程序：浏览门店与服务、预约发型师、下单支付、加盟与理发师入驻、钱包与 VIP 等。底部导航为 **首页 · 发型师 · 我的**。


- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **开源计划**：[https://opensource.xiansqx.cn](https://opensource.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-lifadian.git](https://gitee.com/maxiaodong1996/sqx-lifadian.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-lifadian.git](https://github.com/yuyang7816/sqx-lifadian.git)


## **2. 移动端界面预览**

<div align="center">

<table>
<tr>
<td align="center" style="padding:4px 6px;"><img src="https://lfd.xianmaxiong.com/upload/2026/11/20/79515b22-a757-4880-a1c2-830293f00513.png" width="148" alt="首页" style="display:block;border-radius:6px;" /><br/>首页</td>
<td align="center" style="padding:4px 6px;"><img src="https://lfd.xianmaxiong.com/upload/2026/11/20/86439538-b015-4e2a-9d0d-871f9ba43de7.png" width="148" alt="发型师" style="display:block;border-radius:6px;" /><br/>发型师</td>
<td align="center" style="padding:4px 6px;"><img src="https://lfd.xianmaxiong.com/upload/2026/11/20/a96070f4-1388-4c1f-a3aa-f9e091e6b4b1.png" width="148" alt="服务详情" style="display:block;border-radius:6px;" /><br/>服务详情</td>
<td align="center" style="padding:4px 6px;"><img src="https://lfd.xianmaxiong.com/upload/2026/11/20/9a992d11-049a-4e1f-9fac-9de893bd46c4.png" width="148" alt="发型师详情" style="display:block;border-radius:6px;" /><br/>发型师详情</td>
<td align="center" style="padding:4px 6px;"><img src="https://lfd.xianmaxiong.com/upload/2026/11/20/6dbabdf3-f47c-4fae-abb1-3e9ad339d210.png" width="148" alt="我的" style="display:block;border-radius:6px;" /><br/>我的</td>
</tr>
</table>

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端。** 管理端和移动端都要等服务端已经启动，才能登录和加载数据。

**说明：** 仓库里**不包含** `node_modules`（体积大、随系统生成）。克隆或下载后，在 **`lifadian-admin`**、**`lifadian-uniapp`** 目录下按需执行 `npm install`。详细步骤见下方与 [docs](docs/管理端-运行教程.md) 中的运行教程。

### **4.1 服务端**

安装 **JDK 8**、**Maven 3.8+**、**MySQL 8**。新建数据库（示例库名 **`lfd`**，与 `application-dev.yml` 示例一致），导入 [`lifadian-server/db/lfd.sql`](lifadian-server/db/lfd.sql)。本地连接信息在 **`lifadian-server/sqx-application/src/main/resources/application-dev.yml`** 中配置，**JDBC 里的库名须与建库名相同**。

默认配置文件 [`application.yml`](lifadian-server/sqx-application/src/main/resources/application.yml) 中默认 **端口 9292**，上下文路径 **`/sqx_fast`**。请按本机环境修改 `spring.profiles` 与数据源账号密码（本地建议将 `spring.profiles.active` 设为 `dev`）。

在 `lifadian-server` 目录执行 Maven 打包后，运行 **`com.sqx.SqxApplication`**（入口模块 `sqx-application`）。控制台出现 Spring Boot 启动完成及 **「初始化系统配置...」** 日志即表示启动完成。接口文档（Knife4j / SpringDoc）：`http://127.0.0.1:9292/sqx_fast/doc.html`。

Redis 在 `application.yml` 中可按需开启（`sqx.redis.open`）。若打开 Redis 缓存，请同步修改 `redisson` / Redis 相关配置。

更完整的模块划分与接口约定见 [服务端功能说明](docs/服务端-功能说明.md)。

### **4.2 管理端**

安装 **Node.js**（建议 18+ / 20+ LTS）。进入 `lifadian-admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd lifadian-admin
npm install
npm run dev
```

开发站点默认端口 **8888**（见 `vite.config.js`）。请将 [`comment/httpUrl.js`](lifadian-admin/comment/httpUrl.js) 中的 `ROOTPATH` 指向本机服务端（`http://127.0.0.1:9292/sqx_fast`），或通过 Vite 代理联调。

演示管理端账号：`admin` / `123456`（以库中数据为准）。登录页名称为「**省钱兄预约理发系统**」。

### **4.3 用户端（C 端）**

**HBuilderX（推荐）：** 打开 `lifadian-uniapp` 目录，运行到浏览器或微信开发者工具。应用名称是「**码兄理发店**」，底部为 **首页 · 发型师 · 我的**。

**依赖安装（样式异常时）：**

```bash
cd lifadian-uniapp
npm install
```

开发时请确认 [`lifadian-uniapp/common/config.js`](lifadian-uniapp/common/config.js) 中的接口地址指向本机或已部署的服务端（线上演示为 `https://lfd.xianmaxiong.com/sqx_fast`）。本地联调可改为 `http://127.0.0.1:9292/sqx_fast`。

用户端账号以导入的 `lfd.sql` 为准。

短信、微信、支付、对象存储、地图等密钥需自行申请，并在管理端相关配置页填写。

## **5. 文档**

| 想做的事 | 打开哪一份 |
|---|---|
| 把服务端跑起来 | [服务端运行教程](docs/服务端-运行教程.md) |
| 看服务端能做什么 | [服务端功能说明](docs/服务端-功能说明.md) |
| 把管理端跑起来 | [管理端运行教程](docs/管理端-运行教程.md) |
| 看管理端能做什么 | [管理端功能说明](docs/管理端-功能说明.md) |
| 把用户端跑起来 | [用户端运行教程](docs/用户端-运行教程.md) |
| 看用户端能做什么 | [用户端功能说明](docs/用户端-功能说明.md) |

## **6. 目录结构**

仓库根目录只放三端代码、说明和协议。编译出来的 `target`、`dist`、`unpackage`、`node_modules` 是运行时生成的，不需要提交。

### **6.1 仓库根目录**

| 路径 | 是什么 |
|---|---|
| `lifadian-server` | **服务端**。接口、权限、支付、消息、理发预约业务 |
| `lifadian-admin` | **管理端**。平台运营在电脑浏览器里打开的后台 |
| `lifadian-uniapp` | **用户端（C 端）**。首页、发型师、订单与个人中心（含商家/理发师端页面） |
| `docs` | 功能说明、运行教程与说明配图 |
| `LICENSE` | Apache License 2.0 全文 |

### **6.2 服务端 `lifadian-server`**

| 路径 | 是什么 |
|---|---|
| `sqx-application/src/main/java/com/sqx/SqxApplication.java` | 启动入口（`sqx-application` 模块） |
| `sqx-modules/sqx-app` | 业务模块：门店、服务项目、发型师、预约订单、会员营销等 |
| `sqx-modules/sqx-system` | 系统模块：登录、配置、文件等 |
| `sqx-domain` | 实体、Mapper 与仓储 |
| `sqx-application/src/main/resources` | `application.yml`、`application-dev.yml` 等 |
| `db/lfd.sql` | 数据库脚本（开源已脱敏） |

### **6.3 管理端 `lifadian-admin`**

| 路径 | 是什么 |
|---|---|
| `src/pages/Home` | 数据中心 / 运营看板 |
| `src/pages/courseManagement` | 服务项目管理 |
| `src/pages/dynamic` | 商户管理、发型师管理等 |
| `src/pages/orderCenter` | 订单中心、预约管理 |
| `src/pages/campus` | 优惠券、积分相关 |
| `src/pages/vipPrivilege` | 会员特权与会员配置 |
| `src/pages/bannerList` | 首页装修 |
| `src/pages/allocationList` | 系统配置 |
| `comment/httpUrl.js` | 接口地址 |
| `vite.config.js` | 开发端口、代理配置 |

### **6.4 用户端 `lifadian-uniapp`**

| 路径 | 是什么 |
|---|---|
| `pages/index` | 首页：门店信息、服务分类与列表、VIP 入口 |
| `pages/hairstyle` | 发型师列表与搜索预约 |
| `pages/my` | 我的：订单、会员、钱包、加盟与工具 |
| `subpackage/fuwuDetail` | 服务详情与预约入口 |
| `subpackage/hairstyleDetail` | 发型师详情、作品、确认下单 |
| `subpackage/orderList` | 用户订单列表 |
| `shopViews` | 商家中心：服务、员工、核销订单 |
| `employeeVIews` | 理发师中心：接单与服务详情 |
| `my` | VIP、钱包、优惠券、U 礼卡、加盟、招聘、客服等 |
| `pages/public` | 登录、注册、找回密码 |
| `common/config.js` | 接口地址 |
| `pages.json` | 页面路由与底部导航 |
| `manifest.json` | 应用名称「码兄理发店」、小程序与 H5 配置 |

界面组件使用 **uView Plus**，覆盖门店浏览、发型师预约、支付、会员、商家/理发师端与客服等完整 C 端流程。

## **7. 核心特性与技术栈**

### **7.1 核心特性**

· **首页门店展示、服务分类（理发/烫发/染发等）与服务列表**  
· **更多门店切换、营业时间、电话与导航**  
· **发型师列表、搜索、最早可约时间与预约人数**  
· **服务详情：价格 / VIP 价、时长、门店信息、立即预约**  
· **发型师详情：标签简介、作品展示、服务项目、客户评价**  
· **在线预约下单、订单状态（待付款 / 待使用 / 已完成）**  
· **商家入驻加盟、商家中心（服务与员工、订单核销）**  
· **发型师招聘入驻、理发师中心接单服务**  
· **VIP 会员、钱包余额、优惠券、U 礼卡**  
· **邀请好友、帮助中心、意见反馈、设置中心**  
· **管理端门店/服务/发型师/预约/订单/用户/营销/装修/系统配置**  
· **图片上传至对象存储或本机（`POST /sqx_fast/file/upload`）**

业务细节见 [服务端功能说明](docs/服务端-功能说明.md) 与 Knife4j `doc.html`。  
图片上传接口：`POST /sqx_fast/file/upload`，表单字段 `file`（已匿名放行，无需登录）。

版本以仓库里的配置文件为准。没写死版本号的，按上文快速开始安装对应大版本即可。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端 |
| 框架 | **Spring Boot** | **2.6.11** | 提供网页接口，默认端口 `9292`，路径 `/sqx_fast` |
| 持久化 | **MyBatis-Plus** | 随工程 | 读写 MySQL |
| 构建 | **Maven** | 3.8 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 8.0 及以上 | 业务数据，脚本见 `db/lfd.sql` |
| 连接池 | **Druid** | 随工程 | 管理数据库连接 |
| 缓存 | **Redis** | 可选 | 登录态、缓存等 |
| 接口文档 | **Knife4j / SpringDoc** | 随工程 | 浏览器打开 `doc.html` |
| 安全 | **Shiro + JWT** | 随工程 | 管理端与 App 认证 |
| 对象存储 | 本地 / **阿里云 OSS** 等 | 随工程 | 封面、相册、聊天图等 |
| 支付 | 微信、支付宝等 | 随工程 | 订单、会员。密钥需自行申请 |
| 实时 | **WebSocket** | 随工程 | 客服与聊天 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 18+ / 20+ 推荐 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | **3.5** | 后台每一个页面 |
| 构建 | **Vite** | **7.x** | 开发时热更新，默认端口 `8888` |
| 界面组件 | **Element Plus** | **2.11** | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | **4.x** | 登录页、看板和各业务页的地址 |
| 状态 | **Pinia** | **3.x** | 记住登录等信息 |
| 请求 | **Axios** | **1.x** | 把操作发给服务端 |

### **7.4 用户端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app** | Vue 语法 | 同一套页面可运行到浏览器、微信小程序、App |
| 开发工具 | **HBuilderX** 或 CLI | 正式版 | 编译并运行 |
| 界面组件 | **uView Plus** | 随工程 | 按钮、表单、轮播、弹窗等 |
| 浏览器预览 | H5 | 以控制台为准 | 电脑上看用户端 |
| 微信小程序 | 微信开发者工具 | 可选 | 需自己的小程序 AppId |

## **8. 开源与安全说明**

本仓库为**对外开源**版本，已对敏感信息做过处理，提交前请自查：

| 类型 | 处理方式 |
|---|---|
| 生产数据库账号 | `application-prod.yml` 仅为占位或需本机私有配置，**上线前必须修改** |
| JWT 密钥 | `application.yml` 中为占位字符串，**上线前必须修改** |
| `db/lfd.sql` | 请自查并清空支付/短信/OSS 等密钥后再对外发布 |
| 管理端 / 用户端默认接口 | 仓库可能指向演示域名；本地联调请改为 `127.0.0.1:9292`，勿把含内网 IP、生产密钥的私有配置提交到 Git |

若你曾在公开仓库误提交过密码，请**立即轮换**数据库、微信、支付宝、OSS 等全部密钥。

## **9. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **10. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付、对象存储等密钥需要自行申请，并在管理端系统配置中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>
