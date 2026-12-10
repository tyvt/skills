---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-201ce497
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 201ce497260ddbd5db64c23d60442ba9c9f3354f
created: 2026-11-04
dedup_key: 1f2645cffabab260
---

# fix(face): 苏服办人脸第二次进入 SDK 加载超时自动整页刷新恢复



- waitForSfbFaceSdk 默认等待 8000->12000ms，覆盖 iOS 慢加载
- 新增 isSfbFaceSdkReady 判断僵尸态（对象残留但原生桥被拆）
- 新增 reloadOnceForSfbFaceRecovery：SDK 超时/僵尸态时整页 reload 一次
  重新注入原生 SDK，用 sessionStorage 60s 闸门防 reload 循环
- face.vue：调起失败遇 SDK 不可用且未就绪时自动刷新兜底；
  「重新识别」在僵尸态下改为整页刷新；监听 pageshow.persisted 处理
  iOS WKWebView bfcache 恢复；成功调起后清除恢复闸门

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->