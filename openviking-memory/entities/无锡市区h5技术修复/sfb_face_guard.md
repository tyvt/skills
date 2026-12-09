# 业主决策全路径强制人脸识别修复（szh5/sfb）
无锡市区小程序嵌入H5 项目修复业主决策绕过人脸识别直接投票的问题，于 2026-12-02 在当前会话完成编码并推送。

## 问题根因
- 此前已上线「session 免扫 + bdc verifyResult」，但测试仍不刷脸，存在第二条绕脸路径
- 业主决策在已绑房时走 `confirmOwnerDecisionConfirm` → 直接 `openOwnerDecisionVoteH5()`，未经过 `face`
- 回跳 `tryConsumeOwnerDecisionPostAction` 未做人脸闸门；`face.vue` 人脸成功仅 `goBdc()`，不处理 `ownerDecisionVote`

## 修复方案
- `usePortal.js` 新增 `navigateToOwnerDecisionViaFace()`：确认/消费前必进 `/pages/face/face`，仅 `ownerDecisionFacePassed` 后才开投票或 `navigateToAddHouse`
- `face.vue` 业主决策成功后回门户 `?resumeOwnerDecision=1`；选房仍 `goBdc()`
- `portal.js` 新增 `ownerDecisionFacePassed` 状态
- 选房链路不变：`bdc` 无 `verifyResult=true` → `face`

## 提交与待办
- 子模块 `dev_wuxi-sfb` commit `08c834f`（fix(portal): 业主决策与回跳统一先人脸识别）；父仓 `main-sfb` commit `eed8fb7`，tag `202612021015`
- 交接文档：`D:/plan/无锡市区小程序嵌入H5/HANDOFF-CHAIN-sfb-face-all-paths-hop1-20261202-1000.md`
- 线上 `szh5/sfb` 需用含 `08c834f` 的包重新 build/deploy 后再测：添加房屋、业主决策菜单、深链 `topicvote` 均应先进人脸；助手未跑 build 与苏服办实机
- 后续（2026-12-02 同日，tag 202612021115）发现本方案的内存态 `ownerDecisionFacePassed` 在第三方选房整页回跳后丢失，导致人脸→选房无限循环，已改为持久化标志，详见「业主决策人脸选房无限循环修复」

<!-- MEMORY_FIELDS
{
  "category": "无锡市区H5技术修复",
  "name": "sfb_face_guard",
  "source_extraction_id": "70bd51f854124a689d0aed61053290c6",
  "version": 2,
  "memory_type": "entities"
}
-->