# agent-browser
agent-browser 是面向 AI 代理的快速浏览器自动化 CLI，通过 CDP 驱动 Chrome/Chromium，提供 accessibility-tree 快照与紧凑的 `@eN` 元素引用。

## 安装与起步
- 安装命令为 `npm i -g agent-browser && agent-browser install`。
- 执行任何 agent-browser 命令前先运行 `agent-browser skills get core` 获取实际版本用法；仅在需要全部参考时用 `--full`。
- `agent-browser skills list` 可列出当前版本全部可用技能。

## 专项技能
- 处理 web 页面之外的场景时按需加载：electron、slack、dogfood（探索式测试/QA）、derive-client（HAR 派生 API 客户端）、webmcp-gen、modern-web-guidance、vercel-sandbox、protected-vercel-deployments、agentcore（AWS Bedrock AgentCore 云浏览器）。

## 验证证据与会话
- 截图默认只捕获视口；前端验证证据（bug、UI 修复、部署检查）必须用 `agent-browser screenshot --full <路径>` 捕获整页。
- 使用 `--session` 指定浏览器会话时每条命令都要带；苏州租赁修复曾使用会话 `leasefix-1febfccb2285`。

## uni-app 输入坑
- uni-app 页面输入框的 v-model 不响应 agent-browser 的 fill；验证码框应改用 `type` 键入。
- 若 type 仍不生效，需实测 input 的 value descriptor 归属（元素自身或逐层 prototype）后用原生 setter + input 事件赋值；直接用 `Object.getOwnPropertyDescriptor(el.constructor.prototype,'value')` 可能返回 undefined 并导致读取 'set' 失败。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "agent_browser",
  "source_extraction_id": "ca79939ca4924f38b077fabb1634006c",
  "version": 1,
  "memory_type": "entities"
}
-->