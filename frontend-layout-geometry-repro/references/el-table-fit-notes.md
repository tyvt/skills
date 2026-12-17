# el-table fit 与「末列独占余量」

## 现象

自定义列后若仅最后一列变为弹性（如仅设 `min-width`、无固定 `width`），Element UI 的 fit 逻辑在 **只有一个 flex 列** 时，常把 **全部剩余宽度** 记入该列 `realWidth`。

- DOM：`sumW === cw`，`blankPx === 0`。
- 视觉：最后一列（或多列左对齐）文字结束很早，右侧仍是行线+空白，用户描述为「表格右边一半都是空的」。

这与「容器未撑满」（sumW 明显小于 cw）是不同根因，修复策略也不同。

## 取证要点

1. **不要**只根据 `ensureLastColumnFlex` 等符号是否出现在 bundle 判断行为；读 store 的 `realWidth` 分布。
2. 在打包 `element-ui.js` 中搜索 `realWidth`、`flexColumns` 仅用于理解机制，**判定仍以运行页 store 为准**。
3. 对照实验：在同一 `cw` 下，将各可见列基准宽度按比例缩放使 `Σ scaled === cw`，再截图比较空白占比是否下降（例如从约 45% 降至约 20%–25% 仍可能存在，因左对齐尾部留空）。

## 修法方向（验证用）

- **避免**仅末列单独吃满余量：让更多列参与 flex，或按 `minWidth` 比例分配余量（具体实现属业务代码，本 skill 只要求验证时同视口、同列组合重测步骤 4–6）。
- 验证通过标准：`sumW = cw` 且视觉读回空白占比相对修复前下降，或能与产品约定「可接受的列内留白」对齐；8/12 列场景无新增溢出。

## 与 agent-browser 的配合

- 视口：`set viewport W H`
- 路由：hash 路由用 `location.hash` 或带 `?cb=` 的 open 避免入口缓存误判
- 测量：复杂 JS 用 UTF-8 → Base64 → `eval -b`
