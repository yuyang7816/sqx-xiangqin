<div align="center">

# **省钱兄JAVA儿女相亲项目全套开源系统（JAVA+Uni-app+Vue3）**

**服务端 · 管理端 · 用户端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://www.apache.org/licenses/LICENSE-2.0)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-运行教程.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.11-6DB33F.svg)](docs/服务端-运行教程.md)
[![Vue](https://img.shields.io/badge/Vue-2-42b883.svg)](docs/管理端-运行教程.md)
[![uni-app](https://img.shields.io/badge/uni--app-用户端-2b9939.svg)](docs/用户端-运行教程.md)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---

⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄儿女相亲项目全套开源系统**是一套婚恋相亲业务系统，采用前后端分离架构，服务端、管理端、用户端全套代码开源。

服务端基于 **Spring Boot 2.6.11**（**Java 8**）构建，负责接口、数据库，以及支付、短信、图片存储等外部能力。管理端基于 **Vue 2** 开发，供运营人员在电脑浏览器中使用。用户端基于 **uni-app** 开发，覆盖手机网页和微信小程序，用来看嘉宾、聊天、认证和会员。

本仓库为服务端、管理端、用户端全套源码。

- **官方网站**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **开源计划**：[https://opensource.xiansqx.cn](https://opensource.xiansqx.cn)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-xiangqin.git](https://gitee.com/maxiaodong1996/sqx-xiangqin.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-xiangqin.git](https://github.com/yuyang7816/sqx-xiangqin.git)

## **2. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **3. 移动端界面预览**

<div align="center">

| 首页 | 消息 | 相亲资料 | 开通会员 | 个人中心 |
| :---: | :---: | :---: | :---: | :---: |
| <img src="docs/images/user-home.png" width="160" alt="首页" /> | <img src="docs/images/user-message.png" width="160" alt="消息" /> | <img src="docs/images/user-profile.png" width="160" alt="相亲资料" /> | <img src="docs/images/user-vip.png" width="160" alt="开通会员" /> | <img src="docs/images/user-mine.png" width="160" alt="个人中心" /> |

</div>


## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端。** 管理端和用户端都要等服务端已经启动，才能登录和加载数据。

当前代码里的接口地址还指向原来的线上域名。在自己电脑上跑时，要改成 `http://127.0.0.1:8099/sqx_fast`。改哪些文件，写在对应的运行教程里。

### **4.1 服务端**

安装 JDK 8、Maven、MySQL、Redis。导入 [`ernvxiangqin-server/db/hongniang.sql`](ernvxiangqin-server/db/hongniang.sql)，再启动服务端。  
详细步骤见 [服务端运行教程](docs/服务端-运行教程.md)。

### **4.2 管理端**

安装 Node.js 18 或更高版本，在 `ernvxiangqin-admin2` 里执行安装并启动。  
详细步骤见 [管理端运行教程](docs/管理端-运行教程.md)。

### **4.3 用户端**

用 HBuilderX 打开 `ernvxiangqin-uniapp`，运行到浏览器。  
详细步骤见 [用户端运行教程](docs/用户端-运行教程.md)。

后台演示账号：**admin** / **123456**。  
短信、微信、支付宝、图片存储等密钥需要自行申请。申请入口写在 [用户端功能说明](docs/用户端-功能说明.md) 末尾。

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

仓库根目录只放三端代码和说明。编译出来的 `target`、`dist`、`unpackage`、`node_modules` 是运行时生成的，不需要改。

### **6.1 仓库根目录**

| 路径 | 是什么 |
|---|---|
| `ernvxiangqin-server` | **服务端**。接口、数据库脚本、支付和短信都在这里 |
| `ernvxiangqin-admin2` | **管理端**。运营人员在电脑浏览器里打开的后台 |
| `ernvxiangqin-uniapp` | **用户端**。看嘉宾、聊天、会员用的手机应用 |
| `docs` | 三端的功能说明和运行教程 |

### **6.2 服务端 `ernvxiangqin-server`**

| 路径 | 是什么 |
|---|---|
| `src/main/java/com/sqx/SqxApplication.java` | 启动入口。控制台出现「婚恋相亲启动成功」才算起来 |
| `src/main/resources/application.yml` | 端口、Redis、当前使用哪一份环境配置 |
| `src/main/resources/application-prod.yml` | 数据库地址、账号和密码。当前默认用的就是这一份 |
| `src/main/java/com/sqx/modules` | 业务代码。用户、资料、动态、聊天、活动、支付、会员、红娘都在这里 |
| `db/hongniang.sql` | 要导入的数据库文件 |

### **6.3 管理端 `ernvxiangqin-admin2`**

| 路径 | 是什么 |
|---|---|
| `src/views` | 后台页面。用户、资料、订单、会员、装修、财务、聊天记录 |
| `src/router` | 页面地址 |
| `src/utils/httpRequest.js` | 请求服务端的地址 |
| `config/index.js` | 开发时代理到哪一台服务端，端口默认 `8001` |
| `static/config` | 打包后使用的接口地址 |
| `package.json` | 安装和启动命令 |

### **6.4 用户端 `ernvxiangqin-uniapp`**

| 路径 | 是什么 |
|---|---|
| `pages` | 底部三个主入口：首页、消息、我的，以及登录注册 |
| `my` | 资料、认证、会员、钱包、邀请、喜欢和关注 |
| `package` | 嘉宾详情、牵线、动态、反馈、帮助 |
| `common/config.js` | 接口地址和聊天连接地址 |
| `pages.json` | 有哪些页面、底部导航怎么排 |
| `uview-ui` | 按钮、输入框、弹窗等界面组件 |

## **7. 核心特性与技术栈**

### **7.1 核心特性**

· **首页看嘉宾，进详情再了解**  
· **喜欢、关注、牵线和动态**  
· **消息里直接聊天**  
· **资料填写和实名、学历认证**  
· **会员、钱包和邀请**  
· **后台管用户、资料、订单、会员和首页装修**  
· **服务端统一处理登录、支付和短信**

每项怎么用，见 [用户端功能说明](docs/用户端-功能说明.md)、[管理端功能说明](docs/管理端-功能说明.md)、[服务端功能说明](docs/服务端-功能说明.md)。

版本以仓库里的配置文件为准。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端。不能换成 11 或 17 |
| 框架 | **Spring Boot** | **2.6.11** | 提供接口，端口 `8099`，路径 `/sqx_fast` |
| 构建 | **Maven** | 3.6 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 5.7 或 8.0 | 业务数据。导入文件是 `db/hongniang.sql` |
| 数据库访问 | **MyBatis-Plus** | 3.2.0 | 读写表 |
| 连接池 | **Druid** | 1.1.13 | 管理数据库连接 |
| 缓存 | **Redis** | 5.0 及以上 | 配置里写了本机 `6379`。开关当前是关的 |
| 管理端登录 | **Apache Shiro** | 1.4.0 | 后台账号和权限 |
| 用户端登录 | **JWT** | 0.7.0 | 用户登录后的凭证 |
| 接口文档 | **Swagger** | 2.7.0 | 浏览器打开 swagger 页面查看接口 |
| 验证码 | **Kaptcha** | 0.0.9 | 管理端登录页上的图片验证码 |
| 支付 | 微信支付、支付宝 | 随依赖包 | 会员和充值。密钥要自己申请 |
| 短信 | 腾讯云、阿里云、短信宝 | 随依赖包 | 验证码。默认走腾讯云 |
| 图片 | 阿里云 OSS、七牛、腾讯云 COS | 随依赖包 | 头像和认证照片。在后台配置里选一家 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 18 及以上 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | 2.5 | 后台每一个页面 |
| 构建 | **Webpack** | 3.6 | 开发时编译，默认端口 `8001` |
| 界面组件 | **Element UI** | 2.8 | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | 3.0 | 登录页和各业务页的地址 |
| 状态 | **Vuex** | 3.0 | 记住登录等信息 |
| 请求 | **Axios** | 0.17 | 把操作发给服务端 |
| 地图 | **vue-baidu-map** | 0.21 | 后台里需要选点的页面 |
| 富文本 | **vue-quill-editor** | 3.0 | 编辑公告、帮助一类长文字 |

### **7.4 用户端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app** | 用 HBuilderX 打开 | 同一套页面可运行到浏览器、微信小程序 |
| 开发工具 | **HBuilderX** | 正式版 | 编译并运行到 Chrome 或微信开发者工具 |
| 界面组件 | **uView** | 随 `uview-ui` | 按钮、输入框、弹窗。不负责付款和发短信 |

## **8. 开源协议**

<div align="center">

本项目采用 **Apache License 2.0**

协议说明见 [https://www.apache.org/licenses/LICENSE-2.0](https://www.apache.org/licenses/LICENSE-2.0)

</div>

## **9. 社区与支持**

运行、二次开发或商务合作，可以扫码联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **3. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付宝等密钥需要自行申请，申请入口在 [用户端功能说明](docs/用户端-功能说明.md) 末尾。仍解决不了时，再扫下面的码说明你的环境和报错。

当前项目已完成测试，如遇到BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技微信二维码" width="220" />

**省钱兄科技**


</div>
