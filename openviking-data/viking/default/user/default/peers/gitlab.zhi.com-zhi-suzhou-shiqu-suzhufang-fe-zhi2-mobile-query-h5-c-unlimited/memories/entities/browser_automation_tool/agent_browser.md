# agent-browser（实体记录）


# agent-browser
在本地 H5 UI 验证期间用于登录、导航、快照和截图的浏览器自动化 CLI。

## 会话行为
- 守护进程未运行时，每条命令都会启动新实例，因此页面状态、焦点和 ref 不会跨调用保留。
- 多步骤流程应使用同一个常驻守护进程实例，以保留登录和导航状态。

## 诊断
- 命令失败时（如 Unknown command、Failed to connect、守护进程陈旧或缺少 Chrome），先运行 agent-browser doctor。
- doctor --fix 也会执行破坏性修复。
- 已观察到的会话包括 zt-login 和 zt-nav2。

## Ref 与标签页
- 元素 ref（@eN）属于运行快照时处于活动状态的标签页，因此页面变化后要重新快照。
- 标签页标签从不自动生成，在会话内必须唯一。
- 守护进程 socket 目录为 C:\Users\Administrator\.agent-browser。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "browser_automation_tool",
  "name": "agent_browser",
  "source_extraction_id": "5d7bc798b2bc4f2daef15948b5cc5e58",
  "version": 1,
  "memory_type": "entities"
}
-->