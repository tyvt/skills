# 需求1596 业委会选举委员数三端改造
需求1596「业委会选举委员数三端改造」于 2026-12-02 hop27 完成 C 端两组件改造与实机验证，用户确认后未提交/未推送/未回写禅道，过程产物清理完毕，链路终止。

## 目标与改动
- chain_id=需求1596-业委会选举委员数三端改造，hop=27，不设跳数上限。
- C 端改造两组件 StepChoose.vue、StepChooseGroup.vue（hop26 已落地，本跳未重跑）：校验提示字号 10→14；下一步去禁用改点击弹 toast。
- 本跳待办：type=0 分组实机验证+截图；两图验证门；提交/回写（用户明示暂不处理）；收尾清理。
- 用户此前明示：不提交、不推送、不回写禅道。

## 实机验证与证据
- 改后构建通过（基线+改后均成功，GOMAXPROCS=1）；type=1 非分组实机已出图（hop26）。
- 2026-12-02 type=0 分组三判据全过：按钮 disabled=null 不置灰、点击弹 toast「至少还需选3名」、MiniText matrix(1.16667,...)=scale(14/12)。
- 两张证据图自检通过：1256×2091、非空白，含 toast、蓝色未置灰「下一步」、放大提示文字；格式五项（尖括号、无反斜杠、.png、时间戳、/Temp/）全过。
- 证据图 req1596-c-group-toast-20261202-161514.png（type=0 分组）、req1596-c-nongroup-toast-20261202-161248.png（type=1 非分组）已内嵌会话并经用户确认，验证门通过；Temp 文件在收尾清理中删除。

## 收尾
- 清理时路径校验误用 MSYS 风格 /c/... 与 ls 返回的 Windows 盘符风格不一致，误判越界未删（安全门生效）；改用 Python 路径匹配删除才成功。
- TEMP 下 73 项过程产物全删，remaining=0，无后台任务残留。
- 第 4 节四项待办全清：type=0 验证+截图、验证门、提交/回写（用户明示禁止）、收尾清理。
- 链路终止，不排程下一跳。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "req1596_committee_election",
  "source_extraction_id": "1a0dfeb7be0d41d3a7cb6a66a8093d4d",
  "version": 1,
  "memory_type": "entities"
}
-->