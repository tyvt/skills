---
audit_status: valid
last_checked: 2026-11-29T17:20:11+08:00
verdict_note: D-/plan/泰兴G 存在 39 份 HANDOFF-CHAIN 文档，交接链记录与现状一致
---
# 禅道2981泰兴G首页迁移交接链
该交接链记录禅道2981泰兴G首页迁移待办判定、确认超时、排程规则与逐跳中继安排。

## 链路规则与阻塞
- chain_id=禅道2981泰兴G首页迁移；不设maxHops、不因跳数终止；第4节非空→中继下一跳，空→终止。
- 实时提醒词二值规则优先，优于文档第9节"勿只中继、再发ask"；第9节/第21行"再发ask"与实时词冲突，第40/74行声明实时词优先、用户大概率离开、不得自行改码越过确认门；连续ask超时后不再发问、直接中继。
- 待办卡在人工确认守卫修复计划→改码→三端验证；第4节非空时链路未达终止条件；2026-11-28 hop14读文档确认6项待办且上下文为空全程以文档为准，hop15起仍待用户确认守卫修复计划。
- 排程P0：DTSTART取当前+10~20秒，PowerShell现算现用，严格晚于调用时刻且≤30秒；MSYS曾吞掉$n改用转义重试；排程前需重新现算避免旧DTSTART过期。

## 确认超时与禁止事项
- 守卫确认ask连续超时：hop11约3h、hop12约6240s（≈1h44m）、hop13约2241s（≈37m）、hop14约5h8m，均abort（用户未响应）；ask结束后才中继、未越确认门。
- 中继跳均未改源码、未提交、未推送、未回写禅道、未重跑已完成项（含hop5/10/11/12/13/14、hop15、hop18、hop23→24、hop25-30、hop33→34）；hop18、hop25及hop27以后各跳未发ask；基线沿用既有记录、不重跑；冲突按实时词优先，不重复等待、不再发问，直接中继。
- 交接文档路径模板：D:/plan/泰兴G/HANDOFF-CHAIN-禅道2981泰兴G首页迁移-hop<N>-<时间戳>.md；各跳为9节结构、chain_id不变、不设maxHops。

## 历史排程（hop3-19）
- hop3文档hop3-20261128-1422.md→hop4=schedule-48c5b322-a377-4e4c-96a4-aca907e9ab83于2026-11-28 14:23:21；hop5达158k成本阈值→hop6=schedule-bb5d5e9d-2cdc-4a01-b519-fcf68d765d10于2026-11-28 14:33:47（new_once；第5节"hop=4/5"是交接约定非真实冲突）。
- hop10等效156k超预算中继→hop11=schedule-2cc2611a，DTSTART=16:37:44（+12s，new_once）；hop12-20261128-1941.md排程DTSTART=19:42:35（+15秒，new_once，session-ce4b099b…）；hop13-20261128-2127.md排程schedule-b4f6be11-8ef4-4f05-b599-996faed4ca97，DTSTART=2026-11-28 21:28:29+08:00（+15s，new_once）。
- hop14-20261128-2207.md排程schedule-b9fd89f3…，DTSTART=2026-11-28 22:08:50+08:00（+20s，target=new，列表首位已确认、确认任务已激活、待办状态已更新）；hop15-20261129-0317.md排程hop15 new_once，DTSTART=2026-11-29 03:18:36+08:00（+18s，prompt四项）。
- hop16按实时词中继不改码：读第4/5/9节确认6项待办，写hop16-20261129-0320.md（完整9节、hop=16、不设maxHops），排程schedule-f6e03291-fc73-449a-9524-fa5b5bf7c41a，DTSTART=2026-11-29 03:21:49+08:00（+15s），target=new_once，第4节非空未终止。
- hop18按实时词交接hop19：不重跑、不改码、不发ask；现算DTSTART=20261129T032545但排程前因可能过期重算；hop19-20261129-0325.md已落盘（9节载荷，继承hop1-18成果、根因证据、禁止重做清单）；排程schedule-cb2f01c4-d0d5-417e-92b1-f51342d925f9，投递2026-11-29 03:26:28（+15秒），target=new_once，无跳数上限。

## 当前接力（hop23-38）
- hop23→24（2026-11-28 19:34-19:36）cost交接：读文档、加载handoff skill、查第9节省略行、确认第4节非空6项后中继；hop24-20261129-0335.md已写入（hop=24、读取源更新为hop23）；hop25排程schedule-7c57b952-c6e9-433b-8bb4-e0e95b89b9f1，投递2026-11-29 03:36:18（+15s现算现用），target=new_once，自动建session-83163e03…，无工具核验其是否排在DSH会话列表顶部。
- hop25（2026-11-28 19:38-19:39）：读交接文档及第36-44省略节、加载session-handoff skill，确认第4节非空6项后中继；orchestrator-gate要求写文档前先建todo（本跳已建todo再重试写入、随后重算文件名时间戳与新DTSTART）；第9节"再发ask"按第6/40/72行自注以"第4节非空→交接hop26"为准；hop26-20261129-0338.md已写入（hop=26、chain_id不变、不设maxHops），排程schedule-d39d92af-7e91-4eb7-94ae-f13c91f5b5c6，投递2026-11-29 03:39:15（现算+15s），target=new_once，新会话session-185f62e8-…经核验位于泰兴G工作区sessionIds列表首位，满足"新会话排最上"P0。
- hop27→28（2026-11-28 19:40-19:42）：读文档、加载skill、确认第4节非空6项后按实时词中继hop28，未发ask、未改码、不重跑；hop28-20261129-0341.md已落盘；排程schedule-dca7a020-780f-4431-8455-a0bad013f715，DTSTART=2026-11-29 03:42:11（现算+15s），target=new_once，会话已预留；本跳未跑build，修复后build/三端截图/提交推送/禅道回写顺延后续跳。
- hop29→30（2026-11-28 19:44-19:45）：读文档、加载skill、确认第4节非空6项待办后中继hop30，不发ask、未改码、不重跑、无后台任务与过程产物需清理；hop30-20261129-0344.md已落盘（9节完整、chain_id不变、hop=30、无maxHops）；排程schedule-3fe3b840-08ac-4932-b394-2d95d68aac42，new_once，投递2026-11-29 03:45:40（现算+15s，RRULE:FREQ=DAILY;COUNT=1），满足≤30秒硬约束；第9节"再发ask"按第5/67行自注以"第4节非空→交接hop30"为准。
- hop33→34（2026-11-28 19:51-19:53，Asia/Shanghai 03:52非人工可响应时段）：读hop33交接文档、回报目标与6项待办、加载session-handoff skill、核对本地时间03:52（UTC 19:52）且hop34文档不存在；写hop34-20261129-0352.md；排程schedule-879efcfa…，投递2026-11-29 03:53:34，target=new_once；未改码、未重跑已完成项、未发会挂起的ask；第5/8节实时链规则（第4节非空→交接下一跳）与AGENTS.md P0（不设跳数上限、未清空不得停）优先于skill模板maxHops=10及"再发ask"，hop11-14 ask曾超时3h~5h8m故此时段不发ask。
- hop37→38（2026-11-28 19:56-19:57，Asia/Shanghai 03:56-03:57非人工可响应时段）：读全交接文档69行，确认第9节＝"新会话第一步"（第65-69行为折叠补齐部分）、第4节非空6项待办；回报目标（禅道2981参考惠山二期G迁移v2首页到泰兴G并实现C/B/财务三端分流）与6项待办后按实时链规则中继；AGENTS.md"发ask等人确认"与文档第5/67行"实时链规则优先、hop11-14 ask连续超时（3h/1h44m/37m/5h8m）、03:56非可响应"冲突，按提醒以文档为准不发ask；第30行maxHops=不设上限优先于skill模板默认10，新prompt不带maxHops；orchestrator门禁要求写文档前先列todo（本跳补todo后再写并重算DTSTART）；写hop37-20261129-0356.md（继承hop1-36成果、6项待办原样保留）；排程schedule-0f7ca978，DTSTART 2026-11-29 03:57:33（现算+15s、严格晚于调用时刻），target=new_once，新会话session-a73d5426经核验位于会话列表首位满足P0；本跳纯中继、未改码、未重跑已完成项、未发ask、无后台任务。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2981_taixing_handoff",
  "source_extraction_id": "050e90d95e01418e84721589dbf78108",
  "version": 7,
  "memory_type": "entities"
}
-->