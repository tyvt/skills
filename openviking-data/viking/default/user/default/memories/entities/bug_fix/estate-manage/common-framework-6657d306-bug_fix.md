---
decision_id: estate-manage/common-framework-6657d306-bug_fix
source_repo: estate-manage/common-framework
commit_sha: 6657d306c78d0c279ac8565f7145684ca209a43b
created: 2026-04-28
dedup_key: bug_fix:f73eb6a3cbcb5abf
memory_type: bug_fix
source_issue: 35703
---

# task 35703【无锡物管】C端小程序开发-后端 http://zentao.zhi.com/task-view-35703.html



feat(ctAuth): 添加微信小程序获取手机号功能

- 新增 WeChatPhoneCodeRequest 和 WeChatPhoneNumberResponse 数据模型
- 在 CtAuthController 中添加 /wechat/getPhoneNumber 接口
- 实现 CtAuthService 的 getPhoneByWeChatCode 方法
- 集成 RemoteWeChatService 的 getPhoneNumber 远程调用
- 完善 WeChatAuthService 获取手机号的业务逻辑
- 添加微信获取手机号的异常处理和日志记录

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->