# Summary
On 2026-12-08, the user selected `先修复已读接口500再提交`, deciding that the mark-read API 500 defect must be fixed before commit/push and Zentao 1497 write-back.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: C 端登录态已解决，真实深链公告完成实机验证。以下是验证证据（均已自检图有效非空）：

![验证证据：真实公告列表](<C:/Users/Administrator/AppData/Local/Temp/zt1497-verify-announcement-20261208-154440.png>)

![验证证据：深链跳转维修申请页](<C:/Users/Administrator/AppData/Local/Temp/zt1497-verify-deeplink-20261208-154632.png>)

**验证结果（实机 agent-browser）**
- ✅ C 端登录态打通：`$TEMP/token.txt` 按正确 uni H5 格式 `{"type":"object","data":{token:...}}` 注入 localStorage `user`，reload 后 pinia 守卫放行（此前失败是因把 token 包成字符索引对象）。
- ✅ 真实公告 `2130202032359874561`「东湖大郡花园一期维修资金预算公示(深链测试)」显示在列表首条。
- ✅ 点击该公告 → 深链跳转到 `#/pages_sinking_fund/apply-list?projectId=64162&stage=Y`，逻辑与 `announcement.js:24-46` 一致。

**两点如实说明（非深链主流程问题）**
1. apply-list 显示「暂无维修申请记录」：`GET listProjectApply?projectId=64162` 返回 `{"code":200,"data":[]}`，即 hop13 已记录的真实项目返空限制，故无法继续走到「选申请→详情预算 tab」。
2. 新发现缺陷：点单条/「全部标为已读」时 `POST /property/msg/read` 返回 **500 签名校验失败**。根因——`announcementRead` 传数组，拦截器 `src/api/index.js:40-90` 只对 object/string body 加签，数组 body 被序列化成 `{"0":"..."}` 却以空 params 加签，网关验签不过。此缺陷在本次交付代码内，修复需改拦截器+重新构建部署。

按前端验证门，需你确认后才提交推送 + 禅道 1497 回写附图。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: {"answers":[{"id":"verify_gate","selected":["先修复已读接口500再提交"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "fix_before_submit",
  "goal": "prioritize read fix",
  "summary": "On 2026-12-08, the user selected `先修复已读接口500再提交`, deciding that the mark-read API 500 defect must be fixed before commit/push and Zentao 1497 write-back.",
  "ranges": "65-66",
  "source_extraction_id": "2b7b9a84d1904e588175b3cf73b8e3bb",
  "version": 1,
  "memory_type": "events"
}
-->