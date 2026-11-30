# 禅道缺陷 7085（用户管理列表移除查看明文）
禅道 bug 7085 要求门户「应用对接-用户管理」列表页移除"查看明文"按钮以消除脱敏泄露风险、详情页保留；截至 2026-12-01 已交接至 hop5 并排定 hop6，用户确认连续四跳被中止，提交推送与禅道回写仍未执行。

## 任务与目标
- 验收＝列表无"查看明文"入口、详情仍有；链 chain_id=`bug7085-portal-user-remove-plaintext`，无 maxHops、不标末跳。
- 落点仓 `D:\repository\门户`（非苏住房G），分支 `develop/v2.6.2-portal`。
- 文档/reminder 曾带 maxHops=10，但 AGENTS.md P0（2026-11-23）否决 maxHops，未完成不得因跳数主动终止；提醒词要求"按第 9 节接续"但交接文档仅 7 节，按"文档优先"以第 7 节「新会话第一步」为准。
- 早期代码改动、`npm run build`、grep 核查、面板登记、实机验证与出图均已完成不得重做；hop3 为纯交接文档交付。

## 实机验证（hop1 完成，hop2/hop3/hop4 复检通过）
- 经本地合并服务器 18093（本地 dist 静态 + 公司域名反代 API，环境见门户项目实体）以 admin 登录。
- 列表页列头"姓名/证件类型/证件号码/是否启用/关联应用数/最近登录时间/修改时间"，证件号脱敏（`911***********412X`、`320***********3321`）、viewPlain=false、全页无"查看明文"、操作列仅"查看/编辑"。
- 详情抽屉（陈春霖）证件号下方关联应用区仍保留"查看明文"，用户详情面板保留该按钮。
- 证据图 2 张（1256×581，54251/59503 bytes）在 `C:/Users/Administrator/AppData/Local/Temp/zentao-7085/`：`detail-20261130-183945.png`（短路径 `C:/Users/ADMINI~1/...`）、`list-clean-20261130-184100.png`；hop2/3/4 自检有效并 present+内嵌，五项格式（尖括号/无反斜杠/.png/时间戳/`/Temp/` 路径）全过；未删，待确认+回写后才清理。

## 阻塞与未完成项
- `ask_user_question` 用户确认连续四跳长等待被中止：hop1 约 2426s、hop2 约 12497s、hop3 约 4453s、hop4 约 2h17m（≥300s，用户长期不在线）；前端验证门 P0 要求确认后才能提交/推送/回写。
- hop4 本跳只做第 9 节第 2 步：自检两图→重新 present+内嵌→重新 ask 一个聚焦确认；确认通过即默认提交推送+回写禅道（附图），不叠加提交方式等二次问题。
- 未完成项：① 用户确认验证通过；② 确认后提交推送代码 + 回写禅道 7085（comment 附两张图）；③ 过程产物清零（停服务、删临时脚本、图入会话且落禅道后才删）。
- hop2 因确认未过且成本触顶未动代码/未提交/未回写/未删图，链路未终止；用户在线直接答复可提前收口。
- 本跳（hop5）无后台任务需清理（临时服务器 job 属前序会话，截图/产物待确认+回写后才删）。

## 交接与排程
- 交接文档：hop2 `hop2-20261130-192217.md`（曾排 19:23:14）；hop3 `D:/plan/苏住房G/HANDOFF-CHAIN-bug7085-portal-user-remove-plaintext-hop3-20261130-225217.md`（曾排 22:53:29，DTSTART 现算+15s，target=new_once）；hop4 `D:/plan/苏住房G/HANDOFF-CHAIN-bug7085-portal-user-remove-plaintext-hop4-20261201-000833.md`；hop5 `D:/plan/苏住房G/HANDOFF-CHAIN-bug7085-portal-user-remove-plaintext-hop5-20261201-0226.md`。
- 旧排程 `schedule-6e79cacb-0daa-47ca-b6fc-f6ce9e57ec79`（00:09:19 一次性投递，new_once，新会话 `session-5a420933…`）曾用于 hop4 接续；DTSTART 写文件后须现算现用、≤30s 启动。
- 当前排程 hop6：2026-12-01T02:28:38+08:00，一次性 new_once，sessionId=`session-1e65a3bc…`，chain_id 不变、hop=6、无 maxHops、未标末跳。
- bash `TZ=Asia/Shanghai` 未生效（返回 `-d +00:00`，实为 UTC），须用 UTC+8 偏移换算 DTSTART；否则如 `20261130T182701` 配 `TZID=Asia/Shanghai` 会成过去时刻、COUNT=1 不投递。
- 临时服务器 18091/18092/18093 保留供下一跳复核；交接新会话应置顶，宿主 UI 排序工具无法核验，已提示用户手动置顶。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7085",
  "source_extraction_id": "c7b083619821401eaeaba1c8fb2041d1",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->