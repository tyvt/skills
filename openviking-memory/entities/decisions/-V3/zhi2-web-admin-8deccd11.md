---
decision_id: -V3/zhi2-web-admin-8deccd11
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 8deccd119b61c3428628cbbcf83ae6bd2919dd80
created: 2026-10-30
dedup_key: 0152a58160fae91e
---

# fix(register): 附件白名单维持 .png/.jpg/.pdf，.jpeg 需先维护后端字典



后端 uploadAnonymous 按 sys_dict_data(file_type).remark 校验后缀，img 现为 .png, .jpg。
若前端放行 .jpeg，文件仍会被后端拒绝并回「文件格式不允许，仅支持：img、pdf」，
即 bug 5798 的原现象；故白名单与字典保持一致，并在用例中锁定
「.jpeg 不发 uploadAnonymous 请求、只弹一次前端提示」。

同时把测试环境部署校验脚本的 --since 改为可选，默认只按产物内容特征判定。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->