# agent-browser CLI（记录）


# agent-browser CLI
agent-browser 是本工作区中用于市民之家 H5 门户登录流程真机验证的浏览器自动化 CLI。

## 调用注意事项
- `.cmd` shim 会以 exit 126 失败；改为直接调用 `.exe` 二进制文件。
- 不要在浏览器会话上使用 `job_kill`：它会杀掉浏览器守护进程，导致后续 CLI 调用返回空输出且 exit 0。
- 使用单个 `batch` 进程或用 `timeout` 包装命令，因为 shell 可能一直等待浏览器进程而挂起。

## 选择器与 Eval 规则
- `type` 只接受选择器，不接受 ref。
- `eval` 使用 `script` 参数，没有顶层 return 时需要 IIFE。
- `snapshot` 不接受 `tab` 参数。
- `network route` 支持延迟或模拟响应，便于验证慢速票据交换和无登录闪烁行为。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "tool",
  "name": "agent_browser_cli",
  "source_extraction_id": "4937457cf3a74e2491bb2d1416f465ff",
  "version": 1,
  "memory_type": "entities"
}
-->