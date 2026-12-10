
# SFB 投票修复
SFB 投票修复涵盖 2026-12 的业主决策确认、人脸识别绕过和投票页栈污染问题。

## 症状
- 2026-12-01，复查确认回退到 location.replace 重新引入了跟踪为 bug/sfb_vote_open 的业主决策确认打开失败/无响应问题。
- 2026-12-02，用户报告直接点击业主决策时显示人脸识别成功，却没有显示识别过程。
- 2026-12-02，返回首页、进入另一功能再返回时，先回到了投票页，提示存在残留的 H5 web-view/bridge 状态或持久的人脸标志。

## 诊断与修复
- 业主决策流程预期应使用 navigation.show 而非 location.replace 恢复。
- 投票页退出改为 reLaunch，以清空栈和残留状态。
- 两轮修复使用标签 202612021417 和 202612021517。
- 2026-12-02 的栈修复使用子模块提交 8b15d89 和父仓提交 35936f4，并推送了标签。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "bug_fix",
  "name": "sfb_vote_fix",
  "source_extraction_id": "11cd4bcc1a5b4e1d8e8095d6a11e8fba",
  "version": 1,
  "memory_type": "entities"
}
-->