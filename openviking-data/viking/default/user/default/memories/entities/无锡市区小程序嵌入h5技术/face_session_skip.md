# 苏服办选房人脸识别：5分钟免扫已移除
2026-12-01 起按用户要求移除 SFB_FACE_VERIFY_SESSION_MAX_AGE_MS 人脸 session 缓存逻辑，所有选房操作每次都必须走完苏服办人脸；业主决策日志调试弹窗暂时关闭。

## 当前行为（2026-12-01 起）
- bdc.vue（src/pages/face/bdc.vue）：不再用 isSfbFaceRecentlyVerified()；仅当 URL 上 verifyResult===true（face 成功回跳）才进第三方，否则清 session 并 redirectTo face
- usePortal.js（src/hooks/usePortal.js）：navigateToAddHouse 开头 clearSfbFaceVerifySession()；OWNER_DECISION_DEBUG_ENABLED=false、showOwnerDecisionDebug 直接 return；改回 true 即恢复调试弹窗
- sfbFaceSession.js（src/utils/sfbFaceSession.js）：isSfbFaceRecentlyVerified() 恒为 false（保留 mark/clear 供清理旧 key）
- 新路径：添加房屋/切换房屋 → verify（若未实名）→ bdc（必进 face）→ 成功带 verifyResult=true 再 bdc → 第三方选房；不再因 5 分钟 session 跳过人脸

## 入口与认证（仍有效）
- navigateToAddHouse（usePortal.js 约201-241行）：未登录→登录门控；未实名（!isVerified()，userStore.isReal/realState===1）→/pages/face/verify 填姓名身份证；已实名且字段齐全→navigateTo /pages/face/bdc；verify 确认后也进 bdc
- 小程序壳 home.vue 的 handleHouseAction 同逻辑：未实名去 verify 分包，已实名打开 pages/face/bdc
- 两套认证：isVerified()=后台/档案是否已实名（决定是否先走 verify 表单）；isSfbFaceRecentlyVerified()=本次容器是否刚做过苏服办活体（现恒 false）
- verify 只填证信息、不是刷脸；真正刷脸在 face→成功后回 bdc→第三方；session 无效时 redirectToFaceVerify({realName,certCode,mobile,portalPostAction})→/pages/face/face 调 callSfbLivenessFaceAuth()（苏服办 lightAppJssdk）
- 进第三方拼 appKey/backUrl/realName/verifyResult=true 后 window.location.replace(webUrl)，backUrl 回 #/pages/webview/home（带 authCode 等，由 portal 消费选屋结果）；第三方选房地址 https://servers.workplat.com/applications/wx-search-mobile/#/authorized/handle/wx，我方只带参跳转，展示/授权在 workplat

## 落地与验证
- 计划 D:/plan/无锡市区小程序嵌入H5/session-bdc-face-20261201.md 已标 approved 并按计划改代码
- 验证：node --test tests/unit/owner-decision-post-action.test.mjs → 4 pass / 2 fail（2 条为原有断言与 confirmOwnerDecision、navigateToExternalUrl 现状不符，与本次无关）
- 未执行 npm run build、苏服办 H5 实机；待用户连做两次「添加房屋」确认每次都进人脸；提交并推送子模块需用户另行确认
- 历史免扫机制（已移除）：sfbFaceSession.js 成功回调在 sfbFaceAuth.js 调 markSfbFaceVerified()，写 sfb_face_verify_session 时间戳，isSfbFaceRecentlyVerified() 原默认 5 分钟内为 true；曾按设计免刷脸，现去掉 SFB_FACE_VERIFY_SESSION_MAX_AGE_MS（原5分钟）强制每次刷脸

<!-- MEMORY_FIELDS
{
  "category": "无锡市区小程序嵌入H5技术",
  "name": "face_session_skip",
  "source_extraction_id": "46a737aaec9742498a9b36b2618d2712",
  "version": 2,
  "memory_type": "entities"
}
-->