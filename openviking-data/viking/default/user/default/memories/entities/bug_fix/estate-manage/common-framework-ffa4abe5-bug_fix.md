---
decision_id: estate-manage/common-framework-ffa4abe5-bug_fix
source_repo: estate-manage/common-framework
commit_sha: ffa4abe5cff76f2bcafc0fc12a5f4a5a41c1ba64
created: 2026-04-28
dedup_key: bug_fix:ff07086636e516e2
memory_type: bug_fix
source_issue: 35703
---

# task 35703【无锡物管】C端小程序开发-后端 http://zentao.zhi.com/task-view-35703.html



fix(wechat): 修复微信手机号获取接口调用问题

- 修改RemoteWeChatService中getPhoneNumber方法为POST请求并使用RequestBody传参
- 更新WeChatAuthServiceImpl中调用微信接口的参数传递方式
- 在controller层调整JsonResult.success方法的调用参数顺序
- 添加微信接口响应日志记录便于调试

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->