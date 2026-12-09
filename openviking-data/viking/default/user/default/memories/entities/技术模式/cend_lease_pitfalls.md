# C端租赁前端与后端构建约束
story1546 C端租赁（苏州市房地产检测V3后端仓库 + 苏州市区租赁一件事H5）开发与构建中已验证的坑与固定做法，供后续会话避免重复踩坑。

## 前端 uni-app 构建约束
- uni-app@8002 内部依赖 uni-push@8002（官方从未发布，vue3 tag=8001）会 ETARGET；在 package.json 用 `overrides: {"@dcloudio/uni-push":"3.0.0-5030920261208001"}` 单点重定向，勿把主版本整体降到 8001。
- main.js 不要 `import 'uni-ui/uni.scss'`（包根无此文件，Rollup 解析失败）；uni-app 自动编译 src/uni.scss，uni-ui 组件样式自带。
- npm 版 @dcloudio/uni-ui 无自动 easycom；pages.json 需加 `"^uni-(.*)": "@dcloudio/uni-ui/lib/uni-$1/uni-$1.vue"`，`<uni-*>` 才可用；组件源在 node_modules/@dcloudio/uni-ui/lib/uni-<name>/uni-<name>.vue。
- 设计稿 code.html 本身 UTF-8，bash 输出中文乱码仅显示层；用 python encoding='utf-8' 读取，去 script/style 后正则提文本；_7 约402KB 勿整读正文。

## 后端编译与数据库约束
- 后端编译必须 JDK21 + 清 target：`export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0`，先 `rm -rf zhi3-presale/target` 再 `mvn -pl zhi3-presale compile`；默认 JDK8 必失败。
- master.xml changelog 部分未注册；新增脚本须自己在 master 加 changeSet + columnExists 守卫。
- dbx 达梦 USER_COL_COMMENTS 无 DATA_TYPE 列，查列用 USER_TAB_COLUMNS。

## Log And Query Triage
- Worktree logs under LOG_PATH_IS_UNDEFINED/APP_NAME_IS_UNDEFINED were empty on 2026-12-09 because logback path was unresolved; usable zhi3-presale logs were under D:/root/logs/zhi2/zhi3-presale.
- The zhi3-presale error.log was stale from 2026-10-25 and recorded Seata failures to 192.168.1.110:18091; use application.log for 2026-12-09 exceptions.
- On 2026-12-09, application.log recorded GlobalExceptionHandler entries for /leaseContract/c/detail, /leaseContract/c/propertyRightVerification, /leaseContract/c/verificationInfo, /leaseContract/c/certificate, and /leaseContract/c/extensionSave.
- git grep output is easily truncated; query a specific file or narrow path.
- DBX queries must include connection_name; Dameng column checks should use ALL_TAB_COLUMNS and the COMMENTS column does not exist.

## Work Boundaries And Rejected Items
- 改动一律在 worktree 内；_review.json、RegulatorProjectBuildMapper.xml 是前序产物，勿动。
- orchestrate op:full 的 planner 无文件工具，不能真读盘；定位类探索直接用用户给的路径或窄 glob。
- 不重做已否决项：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "cend_lease_pitfalls",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 2,
  "memory_type": "entities"
}
-->