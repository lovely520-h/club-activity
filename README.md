# 社团活动报名与签到管理系统

一个基于传统 Java Web 技术栈（JSP + Servlet + Service + JDBC）实现的课程设计项目，覆盖社团负责人、普通学生、社团管理员三种角色。

## 一、技术栈（符合作业要求）

| 层次 | 技术 |
|------|------|
| 视图层 | JSP + EL + JSTL (+ HTML/CSS/JavaScript，jQuery 暂未强制引入) |
| 控制层 | Servlet 3.1（`@WebServlet` 注解） |
| 业务层 | Service（含事务控制） |
| 数据访问层 | JDBC + Commons DbUtils + DBCP2 连接池 |
| Filter | `CharacterEncodingFilter`（编码）、`AuthFilter`（登录/角色鉴权） |
| Listener | `AppInitListener`（ServletContextListener）、`OnlineCountListener`（HttpSessionListener） |
| 数据库 | MySQL 8.0 |
| 服务器 | Tomcat 9.0（≥8.5） |
| 构建 | Maven（war 打包） |

未使用 Spring Boot 等框架替代 Java Web 基础内容。

## 二、角色与核心功能

### 社团负责人（LEADER）
- 发布活动（名称、简介、地点、时间、名额上限、报名截止时间），系统自动生成签到码
- 编辑活动、开启现场签到（重置签到码）、结束活动、归档活动
- 查看报名/签到名单，导出 CSV 签到表（Excel 可直接打开）
- 现场签到：公布签到码让学生自助签到；也可在页面手动为学生「表单签到」或「标记缺席」
- 限制：所属社团未通过管理员发布权限审核时，无法发布活动

### 普通学生（STUDENT）
- 自助注册、登录
- 浏览活动列表与详情，报名活动
- 报名达到名额上限后系统自动关闭报名；一人不能重复报名同一活动（事务 + 行锁保证并发安全）
- 现场签到：输入签到码，或选择进行中的活动进行表单签到
- 查看个人报名与签到状态（已报名 / 已签到 / 缺席）

### 社团管理员（ADMIN）
- 创建社团账号（同时创建社团与负责人账号，事务保证一致性）
- 审核/撤销社团的活动发布权限
- 启用/停用用户账号、启用/停用社团
- 查看系统操作日志与统计

## 三、目录结构

```
ClubActivitySystem/
├── pom.xml                          Maven 配置与依赖
├── sql/club_activity.sql            建库建表 + 初始数据脚本
├── src/main/java/com/club/
│   ├── entity/                      实体类
│   ├── dao/                         DbUtils 数据访问层
│   ├── service/                     业务层（事务控制）
│   ├── servlet/                     Servlet 控制层
│   ├── filter/                      编码过滤器、权限过滤器
│   ├── listener/                    启动监听器、在线人数监听器
│   └── util/                        DBUtil、DateUtil、CodeUtil、RedirectUtil
├── src/main/resources/db.properties 数据库与连接池配置
├── src/main/webapp/
│   ├── login.jsp / register.jsp / index.jsp
│   ├── css/style.css
│   └── WEB-INF/
│       ├── web.xml
│       └── views/                   各功能 JSP 页面
├── ClubActivitySystem.iml           IDEA 模块文件
└── .idea/                           IDEA 项目配置（含 Tomcat 运行配置）
```

## 四、数据库与部署状态（已在本机完成）

1. **MySQL**：本机 `MySQL80` 服务因权限无法用命令启动，已额外初始化一个可写实例：
   - 配置文件：`E:\MySQL\clubdb_my.ini`
   - 数据目录：`E:\MySQL\clubdb_data`
   - 端口：`3306`，root 密码：`123456`
   - 数据库：`club_activity`（已导入 `sql/club_activity.sql`）
2. **Tomcat**：`C:\Tools\apache-tomcat-9.0.124`，WAR 已部署到 `webapps/club-activity.war`
3. **访问地址**：http://localhost:8080/club-activity/

> 如果重启电脑后 MySQL 未自动运行，可使用 `start-mysql.bat` 启动独立实例。
> 若想改用系统自带的 MySQL80 服务，请以管理员身份运行 `net start MySQL80`，并确保 root 密码为 123456。

## 五、演示账号（密码均为 123456）

| 角色 | 账号 | 说明 |
|------|------|------|
| 管理员 | admin | 已审核「计算机协会」，可审核「摄影社」 |
| 负责人 | leader1 | 计算机协会负责人，发布权限已通过 |
| 负责人 | leader2 | 摄影社负责人，发布权限未通过（用于演示审核流程） |
| 学生 | stu1 ~ stu4 | 可报名、签到 |

初始数据中包含报名中、签到中、已结束、已归档四种状态的活动，方便演示所有流程。

## 六、导入 IntelliJ IDEA

1. 打开 IDEA → `File` → `Open` → 选择 `ClubActivitySystem` 目录
2. IDEA 会识别为 Maven 项目，等待依赖下载完成（需联网或本地已有依赖）
3. 确认 Project SDK 为 JDK 1.8，语言级别 8
4. 配置 Tomcat：`File` → `Settings` → `Build, Execution, Deployment` → `Application Servers` → `+` → `Tomcat Server`，指定 `C:\Tools\apache-tomcat-9.0.124`
5. 选择运行配置 `Tomcat: club-activity`（已在 `.idea/runConfigurations` 中预置），点击运行即可

也可直接用命令行打包部署：
```bash
mvn package
cp target/club-activity.war %CATALINA_HOME%/webapps/
```

## 七、关键实现说明

- **防重复报名 + 名额上限**：`RegistrationService.apply()` 使用事务 + `SELECT ... FOR UPDATE` 行锁，先判断是否重复报名，再统计人数，达到上限自动将 `reg_status` 置为 `CLOSED`，保证并发安全。
- **签到双通道**：签到码签到（学生输入负责人公布的 6 位码）与表单签到（负责人/学生在页面选择活动完成签到），签到记录区分 `CODE` / `FORM`。
- **签到状态**：`REGISTERED`（已报名）、`CHECKED_IN`（已签到）、`ABSENT`（缺席）。
- **Filter/Listener**：编码过滤器统一 UTF-8；权限过滤器按角色拦截 `/student/`、`/leader/`、`/admin/`；启动监听器初始化连接池并检测数据库；会话监听器实时统计在线人数，在页脚展示。
- **导出签到表**：`ExportServlet` 输出带 UTF-8 BOM 的 CSV，Excel 打开中文不乱码。
