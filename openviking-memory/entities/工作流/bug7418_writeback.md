# 决策记录越权展示修复与禅道7418回写
「决策记录越权展示其他业主投票记录」修复已提交 develop/v2.6.2，当前 P0 成本交接链正准备把禅道 bug 7418 回写为 resolved/fixed。

## 项目与代码
- 本地路径 `D:\repository\无锡锡山业主决策H5`（estate-manage）、交接文档目录 `D:\plan\无锡锡山业主决策H5`；根因是 getMaintainResult 不自查、前端漏传 rangeId，查询退化为按 decisionId 全量返回同决策全部表决人。
- 修复在子模块 zhi2-autonomy 的 develop/v2.6.2：`APPDecisionServiceImpl.java` 的 getMaintainResult 加 selfDecisionRangeIds() 自查（fail-closed）、selectOptionH5/V2 用 setDecisionRangeIds 覆盖前端传参；`DecisionView.java` 新增 `List<Long> decisionRangeIds`。
- 编译 `mvn -pl zhi2-autonomy-server -am compile -DskipTests` 干净通过（MVN_EXIT=0），无 huishan 分支那 4 个预存在错误。
- 推送：子模块 develop/v2.6.2=`38d71a9b285686e8c91ec2624a4028322c3f0093`、父仓 develop/v2.6.2=`a4179221dfe97e3c1abbfd9ca932a6fa38cc06d9`（gitlink a3c6c6e→38d71a9b），远端一致。
- huishan 分支 force push 被 GitLab 保护分支拒绝，改用 git revert `7f2fbaed9e185cf573d0d3fdb634773516239770` 回退、decisionRangeIds 字段已移除、ahead/behind=0；最终落点 develop/v2.6.2，远端 SHA 权威。

## 禅道7418与回写要求
- bug 7418（DBX 新禅道 http://zentao-biz.zhi.com）：title「【锡山物管】一般表决和业委会表决我的决策里能看到其他业主的投票记录」，status=active、severity=1、openedBy=zszhangguojian、assignedTo=tiany、product=22、project=204、execution=205、steps_len=257；zt_action 仅 opened(107882)/assigned(107883) 两条且 comment 均为空。
- 用户原始目标：「http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7418 回写到这个bug里面」；完成判定=status=resolved、resolution=fixed、resolvedBy 落库、zt_action 有 resolved 记录且 comment 含根因/修复/验证/提交号。
- 回写固定值：status='resolved'、resolution='fixed'、resolvedBuild='trunk'、resolvedBy='tiany'（assignedTo 即 tiany，历史 bug6402 亦用 tiany）、assignedTo='zszhangguojian'（回到 openedBy）、lastEditedBy='tiany'、lastEditedDate=NOW()、resolvedDate=NOW()。
- INSERT zt_action 严格 14 列：objectType,objectID,product,project,execution,actor,action,date,comment,files,extra,read（用反引号）,efforted,vision；VALUES ('bug',7418,'22',204,205,'tiany','resolved',NOW(),'<commentHTML>',NULL,'fixed',0,0,'rnd')；files=NULL、extra='fixed'、vision='rnd'，禁止手工拼列数。
- 只写新禅道（connection_name='新禅道'），老禅道库禁写（ID 空间重叠）；comment 含 HTML/引号禁止走位置参数，用 `--comment-file`；回写 comment 必须含验证证据（提交号 + 分支 + 编译结果），纯后端改动不触发前端截图硬门。

## 交接链状态
- chain_id=决策记录修复回写禅道7418；maxHops=10；文档 hop=1（§9 称本会话 hop2、定时提醒写第1跳，按文档为准）；第4节未完成非空（4 个 P0）→ 链路继续。
- 未完成：①写 UTF-8 comment 临时文件（含根因+修复+验证+提交号 38d71a9b/a417922）跑 `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs 7418 --comment-file` 打印 8 步事务；②照抄序列用 mcp_gateway 逐步执行（dbx_open_session→dbx_begin_transaction→UPDATE zt_bug→INSERT zt_action→事务内 SELECT 复核→dbx_commit_transaction→dbx_close_session，每步带 connection_name/session_id）；③提交后复核 status/resolvedBy/resolvedDate/resolution 并回报；④job_list 停任务、清产物、concise-report。
- 验证状态：代码编译通过；禅道回写未执行（成本触顶交接中断）；前端验证门不触发（纯后端无 UI 产物）；单测未新增/未运行。
- 锚点：回写手册 `D:\repository\skills\zentao-analyzer\references\dbx.md`（第52-68、97-109、130-133行）；脚本 `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`；计划 `f54a5c75601f.md`（approved）；前链 `HANDOFF-CHAIN-决策记录范围自查修复-hop1-20261209-1335.md`。

## 已知坑
- 禁止 force push huishan（保护分支 hook 已拒），已用 revert 成功，勿重试强推。
- 长文本 steps/comment 按 cell 约 200 字截断，steps_len=257 已全文读取，勿重复分段读；开工第一步已读 zt_action comment（本 bug 无后端说明），不复读。
- 子模块工作区当前可能检出在 huishan，勿因本地状态误判修复丢失，远端 SHA 权威。
- OpenViking 记忆里 huishan/yuanqu-wg 相关方案为历史，本任务最终落点 develop/v2.6.2；不重跑代码改动/编译/推送。


<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "bug7418_writeback",
  "source_extraction_id": "df26e1720085468183945dbd8bba0e0a",
  "version": 1,
  "memory_type": "entities"
}
-->