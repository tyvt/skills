# Triage 只读代码定位（元仓库 / 多子模块）

适用：**已有票分诊**阶段，用户拍板或 Q 收尾要求「读代码再写 agent brief」。本技能仍**不改业务源码**，只收集路径 + 行号 + 一句话行为结论。

与 **dsh-explore** 分工：未知根、跨多个子模块、试错型批量查找（≥3 次仍无窄目录）→ **先派 dsh-explore** 只读子代理；主控收 ≤30 行结论后，用 `read` 带 `offset`/`limit` 核实关键片段。主控豁免：已确定单文件的精确 `read`、已确定子目录的窄 `grep`（单 include glob）。

## 1. 先确认布局（禁止假设根 `src`）

1. 读工作区 root 下 **`.gitmodules`**（若存在）与 **顶层目录列表**（`pwsh` `Get-ChildItem -Name` 或等价只读列举）。
2. 判定是否为 **元仓库**：前端/业务代码常在子目录（如 `zhi2-web-admin`），根下可能没有 `src` 或没有 `src/views`。
3. 在结论里写清：**实际检索根** = 哪一子模块（或 monorepo 包路径），避免 brief 里出现不存在的 `D:\...\src\views`。

## 2. 禁止与改道（门禁对齐）

| 错误做法 | 后果 | 改道 |
|----------|------|------|
| `grep`/`glob` path = 工作区根或未指定 | agent-guard 拒绝 | 收窄到 `<submodule>/src/views/<模块>` 等具体子目录 |
| `grep` path = 根下大范围 `src`（多包） | ORCHESTRATION_REQUIRED | `orchestrate` `op=full` 让编排器跑 Select-String/rg，**或**改到单子模块内检索 |
| 会话首次广域「找页面」由主控反复试 | explore-outsource 拒绝 | 先 dsh-explore，再局部读 |
| 禅道现象含菜单路径但仓内无命中 | 在错误子树空转 | 回到步骤 1 换子模块或路由/API 关键词 |

## 3. 推荐检索顺序

1. **路由/菜单中文** → 在**已选子模块**的 `src` 下：`pwsh` `Get-ChildItem -Recurse -Include *.vue,*.js,*.ts | Select-String -Pattern '<关键词>'`（控制每词输出条数，如 ≤30）。
2. 或窄 `grep`：`path=<submodule>/src/views/<推测模块>`，`pattern=<字段/组件名>`，`include=*.{vue,ts}`（**一个** include glob）。
3. 目录仍不确定：`mcp__openviking__search`（`mode=context`, `detail=abstract`）或 dsh-explore，**不要**全仓裸 grep。
4. 命中后：`read` 目标 `.vue`/`.js`，记录 **绝对或 repo 相对路径 + 行号**（如 `onXxxChange`、`options` 数据来源），写入 triage 评论/brief。

## 4. 写入 agent brief 的最低证据

- 页面/路由或菜单链与票上一致。
- 关键表单项/联动函数名 + 文件路径 + 行号范围。
- 若只读到「选项未按产权类型过滤」等现象，写明**当前代码行为**与**期望联动**的差异，不编造未读到的接口字段。

## 5. 验证自检

- 能回答：「为什么搜的是这个子模块而不是根 `src`？」
- 未对不存在的路径做 glob（若失败应触发换路径，而非重复同一 path）。
- 主控上下文中无大段粘贴；brief 用要点 + 路径引用。
