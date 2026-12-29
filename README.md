# 物业服务小程序与管理后台

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/59929) · [GitHub](https://github.com/ouyangxiaobai/property-miniapp-boot) · [Gitee](https://gitee.com/asdfasdasdfe/property-miniapp-boot)

物业后台与微信小程序共享服务端。ParkingController 管理车位，ApiCarController 提供车辆接口，内容栏目和广告由独立模块维护。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 后台统计

![后台统计](docs/1.png)

### 信息管理

![信息管理](docs/2.png)

### 小程序首页

![小程序首页](docs/3.png)

### 移动端表单

![移动端表单](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 15 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE a_property CHARACTER SET utf8mb4;
USE a_property;
SOURCE schema.sql;
~~~

## 部署应用

编辑 [主配置](src/main/resources/application.yml) 和 [开发配置](src/main/resources/application-dev.yml)，设置数据库、独立签名密钥和测试小程序参数。使用 JDK 8 与 Maven 启动 com.wfuhui.PropertyApplication。通过微信开发者工具导入 [小程序](miniapp/app.json) 所在目录，填写自己的 AppID 并核对接口地址。 原有的固定初始口令已改用随机值，请在本地为测试账号配置独立口令后再验证登录。

请勿将本机数据库口令提交到仓库。

## 功能检查

录入一条测试公告与一个停车位，检查管理列表和小程序首页。使用虚构车辆资料验证查询，跳过实际收费。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
