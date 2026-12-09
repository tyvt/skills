# estate-manage（后端）
需求1596 涉及的后端 Java 服务仓库，业主委员会选举改动位于子模块 `zhi2-autonomy`。

## 仓库结构
- 工作分支 `develop/v2.6.2`；父仓通过 gitlink 引用子模块 `zhi2-autonomy`，远端同时存在 `develop/v2.6.2` 与 `develop/v2.6.2-yulin`。
- 父仓本地 HEAD 与远端 HEAD `5856096` 一致，仅缺本地 tracking ref；`git-ab.mjs --fetch` 因分支名传参异常失败。
- 父仓有多个其他 dirty 子模块，提交时仅暂存 `zhi2-autonomy` 以免污染提交。

## 提交记录
- 2026-12-02：子模块提交 `3b22e560`（`OwnerCommitteeElection.java`、`OwnerCommitteeElectionServiceImpl.java`：minOptionNum/mixOptionNum 校验与文案）并推送；提交前子模块 dirty、HEAD `c1e2b9f6` 为无关提交。
- 2026-12-02：父仓 gitlink 提交 `c3c553c`（仅更新 zhi2-autonomy 指针）并推送，远端 SHA 与本地一致。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "estate_manage",
  "source_extraction_id": "382c8fbb55c6471b9b4e3a1efd42e5c8",
  "version": 1,
  "memory_type": "entities"
}
-->