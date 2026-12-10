# npm 子目录安装崩溃（arborist 缺陷）

在工作区子目录中进行 CI 安装时发生崩溃，因为 npm 10.8.1 内置的 arborist 7.5.3 对 `file:` 依赖的空 target 处理不当。

## 根本原因
- CI（gitlab-runner 16.9.0，Linux shell executor）在工作区子目录中运行 `npm install` 时崩溃：`Cannot set properties of null (setting 'dev')`，exit 1。
- 从仓库根目录运行安装成功，显示 `added 888 packages`，exit 0。
- 该 bug 位于 npm 10.8.1 的 arborist 7.5.3 `calc-dep-flags.js:34`，其中没有针对 `node.target` 的保护；带有 `file:` 依赖的工作区成员会使 `target` 为 null，因此赋值 `dev` 会抛出 TypeError。
- 触发需要同时满足两个条件：工作区成员包含 `file:` 依赖，并且在子目录中运行 `npm install`。
- Arborist 8.0.0 通过 `if (node.target == null) return` 修复了该问题，对应 npm >= 10.9.2。

## 解决方案
- 临时规避方案：从仓库根目录运行安装；`install-dependencies` 脚本已改为在根目录运行 `npm install -f`，不再使用单独的子目录安装。
- 根本修复：将 CI npm 固定为 >= 10.9.2，并安排修改 `nodejs-build.sh` 中的 Node/npm 版本。
- 交付说明必须指出，该临时规避方案不是根本修复；CI npm 升级仍是单独的待办事项，构建成功不得掩盖版本缺陷。
- 验证链：之前在子目录运行 `npm@10.8.1 install` 总是报错并显示 exit 1；之后在根目录运行 `npm@10.8.1 install -f --ignore-scripts` 成功并显示 exit 0 和 `added 888 packages`。

## 验证与归因
- `--ignore-scripts` 只是绕过了本地 Windows sandbox 中阻止下载可执行文件的 EFTYPE；它与 CI Linux 无关，核心结论是 tree building 不再崩溃。
- 根本原因验证：arborist 7.5.3 的 `calc-dep-flags.js:34` 缺少针对 `node.target.dev` 的保护；arborist 8.0.0 添加了 `if (node.target == null) return`；触发条件是 `file:` 依赖加上子目录中的 `npm install`。
- 证据来源：会话 `d023d1a8`（基线 `4517ee2`），用户在该会话中发布了 gitlab-runner 16.9.0 CI 日志（checkout `4f66fec7`，ref `develop/v2.6.1-jiangyin`，递归初始化 `zhi2-web-admin` submodule，然后构建失败），并要求“先完成闭环，再提交并推送代码。”
- 涉及文件：`package.json`；项目：Jiangyin Public Revenue（`zhi2-web-admin` submodule）；来源会话：`d023d1a8-6f33-4a10-bf34-117c953af3f2`；代码基线：`4517ee2`。
- 2026-11-26 的审计成立：父/子仓库中 Jiangyin Public Revenue 的 `package.json` 包含 `install-dependencies - npm install -f`，确认了该临时规避方案。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "npm_arborist_crash",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 2,
  "memory_type": "entities"
}
-->