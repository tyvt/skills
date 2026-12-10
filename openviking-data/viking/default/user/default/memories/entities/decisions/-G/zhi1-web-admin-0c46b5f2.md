---
decision_id: -G/zhi1-web-admin-0c46b5f2
source_repo: 太仓G/zhi1-web-admin
commit_sha: 0c46b5f29df887b767ea7afe136115c4f72438f9
created: 2026-11-16
dedup_key: ef9b79862c430d66
---

# task 2334 【太仓物管】企业注册流程优化-临时账号弹窗复制与密码可见性修正



1、复制改为 Clipboard API + execCommand 降级，http 环境不再提示不支持复制
2、初始密码增加可点击的眼睛图标（inline svg，原 el-icon-hide 在该 element-ui 构建中不存在）
3、有效期行去掉复制按钮

禅道：http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=2334


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->