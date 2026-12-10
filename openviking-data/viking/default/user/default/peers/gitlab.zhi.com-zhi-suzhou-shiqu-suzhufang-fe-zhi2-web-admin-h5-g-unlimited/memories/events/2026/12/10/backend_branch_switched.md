# Summary
On 2026-12-10, `common-framework` switched from `DETACHED@db6bfc34` to `develop/v2.6.2-suzhufang-dev`, carrying five dirty files; three menu files were targets and `SysMsgListVo.java` plus `bootstrap.yml` were non-target changes to preserve.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 前端两仓远端 SHA 均匹配本地（子模块 1808cacb7 / 父仓 f74a23c）。前端完成。

现在后端。common-framework 当前 DETACHED@db6bfc34，dirty=5（3 目标 + 2 非目标）。按文档策略：切到 suzhufang-dev 分支，只提交 3 个目标文件，再 cherry-pick 到 -suzhufang。切分支前需保留 2 个非目标脏文件（SysMsgListVo.java / bootstrap.yml）。由于目标文件在 HEAD 与 suzhufang-dev 间字节相同，切分支会携带全部 5 个改动。先切分支并确认。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: M	common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java
M	common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java
M	common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java
M	common-framework-server/src/main/java/com/zhishu/system/msg/domain/SysMsgListVo.java
M	common-framework-server/src/main/resources/bootstrap.yml
Previous HEAD position was db6bfc34 1408 【苏住房】银行网点增加监管银行字段
Switched to branch 'develop/v2.6.2-suzhufang-dev'
CHECKOUT_EXIT=0
=== 切分支后 status ===
 M common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java
 M common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java
 M common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java
 M common-framework-server/src/main/java/com/zhishu/system/msg/domain/SysMsgListVo.java
 M common-framework-server/src/main/resources/bootstrap.yml
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 已切到 suzhufang-dev，5 个改动完整携带。只 add 3 个目标文件（排除 SysMsgListVo.java / bootstrap.yml），提交前先确认 git diff 内容正确。

<!-- MEMORY_FIELDS
{
  "event_name": "backend_branch_switched",
  "goal": "Record backend branch switch",
  "summary": "On 2026-12-10, `common-framework` switched from `DETACHED@db6bfc34` to `develop/v2.6.2-suzhufang-dev`, carrying five dirty files; three menu files were targets and `SysMsgListVo.java` plus `bootstrap.yml` were non-target changes to preserve.",
  "ranges": "38-46",
  "source_extraction_id": "8d48c9ec5c6648e98d6d5fbefa6d5972",
  "version": 1,
  "memory_type": "events"
}
-->