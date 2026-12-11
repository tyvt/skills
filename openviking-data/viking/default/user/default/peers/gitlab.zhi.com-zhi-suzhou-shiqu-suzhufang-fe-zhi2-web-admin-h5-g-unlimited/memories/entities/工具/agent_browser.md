# agent-browser
agent-browser 是会话中用于打开页面、读取快照、执行交互和截图的浏览器自动化工具集。
## 调用方式
- 调用工具时传 tool=<工具名> 和 arguments=<参数对象>；省略 tool 参数会列出工具清单。
- browser_navigate 不是有效工具；打开或导航页面应使用 agent_browser_open。
- agent_browser_fill 的参数是 selector 和 text；传 value 会报未知参数错误。
- 所有工具共享 session、namespace、restore、restoreSave、restoreCheckUrl、restoreCheckText、restoreCheckFn、allowedDomains、capture、caCert、useSystemCa、clearCaCert、idleTimeout、relaunch、extraArgs、timeoutMs 等参数。
## 常用工具
- 页面读取与定位：agent_browser_read、agent_browser_snapshot、agent_browser_get_text、agent_browser_get_url、agent_browser_get_title、agent_browser_eval。
- 页面操作：agent_browser_click、agent_browser_fill、agent_browser_type、agent_browser_press、agent_browser_check、agent_browser_uncheck、agent_browser_select、agent_browser_scroll。
- 等待与截图：agent_browser_wait_ms、agent_browser_wait_for_selector、agent_browser_wait_for_text、agent_browser_wait_for_load、agent_browser_screenshot。
- 标签页与导航：agent_browser_tab_new、agent_browser_tab_list、agent_browser_tab_switch、agent_browser_tab_close、agent_browser_back、agent_browser_forward、agent_browser_reload、agent_browser_close。
## 流程与配置
- 流程工具包括 agent_browser_tools_profiles、agent_browser_flow_list、agent_browser_flow_run、agent_browser_flow_steps、agent_browser_flow_save。
- agent_browser_flow_save 要求会话以 capture flow 打开；flow_run 优先直接发送请求，失败后回退到页面或录制命令回放。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "工具",
  "name": "agent_browser",
  "source_extraction_id": "7bd30e8374d54e82b02603d65343aeb6",
  "version": 1,
  "memory_type": "entities"
}
-->