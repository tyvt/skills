# story1546-fe-be-dev 任务链
前后端同步开发任务链，聚焦 C 端租赁一件事 H5 的 12 页设计稿还原返工与接口联调。
## 目标与验收
- 原始目标：同步开始前后端开发。
- 完成判定：后端 7 项编译通过 + 前端 12 页经「设计稿 100% 还原」验证门通过 + 3.1–3.11 接口联调通。
- 返工要求（用户确认不可推翻）：全 12 页按设计稿代码 100% 还原、截图对比相似度、逐页重做后重验。
## 分支与仓库
- 后端分支：`feature/story1546-cend`，基于 dev HEAD `3fa8caf0a1ef`。
- 后端 worktree：`D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`。
- 前端新仓：`D:/repository/苏州市区租赁一件事H5`（git init 未提交）。
## 关键决策
- scope=前后端同步；applicantType=先查库；SSO=先 mock 后补。
- 前端验证门（P0）：截图→自检→同条正文 present+正斜杠内嵌→用户确认→才提交/回写→最后清产物，图确认前禁删。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目任务",
  "name": "story1546任务链",
  "source_extraction_id": "62d26ceb5f844e189fc84a828e06a262",
  "version": 1,
  "memory_type": "entities"
}
-->