# bug7315 现场拍照提示改红
禅道 bug 7315 的多跳修复链路（chain_id=bug7315-redtip），hop3 已完成改色、删提示词、构建与实机验证并获用户确认，进入提交/回写/清理收尾。

## 目标与完成判定
- bug 7315 激活备注：①现场拍照用红色（不是粉色）；②已有现场拍照提示词，原上传提示词需去除；验收口径为报修/报事工单上传区旁「现场拍照」变红、原上传提示词去除。
- 完成判定＝5 处改色 + 4 处旧提示词删除 + 构建 + 实机截图经用户确认 + 代码推送 + 禅道回写附图 + 过程产物清零。
- chain_id=bug7315-redtip / hop=3 / maxHops=10；hop<maxHops 且交接文档第 4 节未完成非空即续接，已完成则不排程。

## 已完成
- 计划 `D:\plan\物业手持B端\bug7315-redtip-hop2.md`：plan_review v3 PASS，status=approved、human_confirmed=true，approved_sha256=ce104b07c558a9666f24a33bf5752ef3161990783be43ff7ed5d3d6c86c75bbf。
- 5 文件改 `#FF6B81`→`#FF4D4F` 并删旧提示词：repair/submit.vue:626-631、issue/components/{ReplyDialog,RejectDialog,CompleteDialog}.vue:15、record/add.vue:145；grep 见 src/pages_facility 下 FF6B81 归零，旧提示词仅余 TransferDialog.vue:32、UrgeDialog.vue:32（工单未列、不处理）。
- 构建 `npm run build:h5` 成功（job bash-39a8145502d14e71，exit 0）；实机 repair/submit computed color=rgb(255,77,79)，截图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7315/repair-submit-20261207-191742.png`。
- 用户选择「验证通过（推荐）」＝授权提交推送代码 + 禅道回写附图；验证通过即默认授权，禁止二次询问。

## 未完成与本次进展（2026-12-07）
- P0：提交并推送（GIT_EDITOR=true，仅 add 上述 5 文件，勿提交 env/.env、public/version.json，勿动工作区历史垃圾）；禅道 7315 回写 comment 必须先上传并附验证图；过程产物清零（删 bug7315-*.js、zentao-7315 临时目录，确认禅道留图后再删本地图）。
- P1：确认 TransferDialog:32、TransferKnowledgeDialog:35、UrgeDialog:32 是否同样处理（本轮未改）。
- 本次会话：工作区 `D:\repository\物业手持B端`、分支 main-suzhufang、HEAD bbab932、dirty=12；5 文件 diff 为 5 insertions/40 deletions 且符合预期；ahead=0 behind=2，需先 rebase；敏感脏文件（env/.env、public/version.json）为空。
- 禅道只写新禅道 http://zentao-biz.zhi.com（MCP dbx「新禅道」），老禅道库禁写。

## 约束与已知坑
- 不要重复询问验证通过/提交方式、不要重改色或重构建、不要删 Transfer/Urge 提示词。
- UI「立即登录」曾因 agent-browser click 双触发二次消费验证码；API 登录+localStorage 注入可打开 repair/submit，但跨页导航 401 清空 state（原因未查明，不必排查）。
- 禅道图必须走新禅道附件上传接口，未附图不得回写；裸 git status 会灌满历史垃圾，须限定 5 文件路径；密码明文只在运行时，禁写文档/日志/禅道。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "bug7315_redtip",
  "source_extraction_id": "dc5e9503793c4215ad321276201f0904",
  "version": 1,
  "memory_type": "entities"
}
-->