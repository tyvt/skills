---
name: frontend-layout-geometry-repro
description: 在已部署的前端后台列表页上，按用户截图的视口与可见列组合复现表格右侧留白或溢出，并用 DOM 量宽、el-table 列 store 与同源截图视觉读回交叉判定。当用户报告「自定义列保存后右侧大片空白」「DOM 说没留白但肉眼看一片空」「sumW 等于容器仍像未铺满」或需要从截图确认真实 URL 再量化布局时使用。
whenToUse: 表格布局类报障需区分容器留白、列总宽不足、末列独占余量造成的视觉空白，或 DOM 度量与截图矛盾时；不负责 dist 构建/nginx 部署本身（见 web-deploy）或通用浏览器 CLI 细节（见 agent-browser）。
version: 1
user-invocable: true
---

# 前端列表布局几何复现（留白 / 溢出）

## 适用范围

- **在范围内**：Element UI / el-table 列表、自定义列显隐后的宽度分配、1920 等固定视口下的右侧「空白」判定、运行包版本与测量环境对齐。
- **不在范围内**：业务数据对错、接口错误、纯 CSS 主题色、未部署环境下的 dev-server 热更新对比、仅凭 git 提交时间推断线上包（须 build-info + served 资源互证）。

## Steps

1. **对齐运行包版本（排除「旧 chunk 缓存」假设）**
   - 在目标 URL 用 `agent-browser` 打开页面，eval 读取 `#build-info` 的 `commit-id`、`build-time`（或同页 `version.json` 若可访问）。
   - 在本地 dist 核对 `index.html` 引用的 JS hash 与磁盘文件一致；对运行中 **served** 的 table/入口 chunk 与 dist 对应文件做 **长度 + 逐字节**（或 `identical: True`）比对。
   - 记录结论：当前浏览器加载的包 = 哪次 commit / 哪次构建时间。

2. **从用户截图确认真实 URL（禁止猜路径）**
   - 用宿主裁切工具裁出地址栏区域（小字易误判整图 OCR）。
   - 对裁切图做 `analyze_image` / OCR，写出 **完整 URL**（含 `#` 后 hash 路由）。
   - 仅在 OCR 得到的地址上打开并测量，不凭标题或记忆路径（如 `pubLedger` vs `publisher`）。

3. **复刻用户视口与可见列组合（禁止默认全列或未改视口）**
   - 设置视口：`agent-browser --session <id> set viewport <w> <h>`（**不要**使用不存在的 `resize` 子命令）。
   - 通过页面 **「自定义列表显示」**：取消/勾选列 → **保存** → 必要时 `reload`，使 localStorage 列配置与用户截图一致（例如仅 5 列：序号、行政区域、街道、社区、物业管理区域）。
   - **禁止**仅用 eval 改 DOM 列宽或伪造列数作为最终结论；DOM 注入仅可用于对照实验（如还原「全固定 width」态）。

4. **DOM 量化（容器 vs 列总宽）**
   - 在同一视口下测量：表格 body 容器 `clientWidth`（记 `cw`）、各表头 `th` 的 `getBoundingClientRect().width` 之和（记 `sumW`）、末列宽度、卡片/容器右缘坐标。
   - 定义：`blankPx = cw - sumW`（或末列右缘到容器右缘差）；`overflow` 当 `sumW > cw`。
   - **同时**记录 `bodyScrollW`、`colgroup` 上 `width` 属性，避免只读一层 wrapper。
   - 结论必须区分：**sumW < cw（真容器留白）**、**sumW = cw 且 blank=0（几何铺满）**、**sumW > cw（横向溢出）**。

5. **逐列读 el-table store（区分余量分配方式）**
   - 在页面 eval 取 `document.querySelector('.el-table').__vue__.store.states.columns`（或等价路径），对每列输出 `label`、`width`、`minWidth`、`realWidth`。
   - 判定：若仅一列 `realWidth` 极大而其余列接近 `minWidth`，说明 **fit 把全部余量塞给唯一弹性列**（常见「末列独占余量」）；若多列 `realWidth` 按 `minWidth` 比例放大，说明 **余量分散**。
   - 与 DOM 的 `blank=0` 对照：几何铺满 ≠ 视觉铺满。

6. **截图 + 裁切 + 视觉读回（不以 DOM blank=0 单独收口）**
   - `agent-browser screenshot`（关键场景用 **全页** `--full`），`read_image` 或 `analyze_image` 自检。
   - 裁切表格右侧区域（例如原图 x 从末列文字结束处到右缘），再次视觉读回：是否有横贯行线、表头灰底延伸、列文字是否只占左侧、空白约占卡片宽度百分之几。
   - **硬性规则**：DOM 报 `blank=0` 时，仍须给出截图视觉结论；二者矛盾时优先解释「末列被拉宽 + 内容左对齐」或「多列尾部留空」，而非否认用户所见。

7. **对照实验与修法方向（should 级验证）**
   - 若根因为末列独占余量：在同一视口、同一列组合下，用 **按比例放大各列 minWidth** 的对照实验（或代码修复后重新 build + 部署），再跑步骤 4–6。
   - 扩展边界：在用户相同视口下测 **8 列 / 12 列**，确认 `sumW = cw` 且不引入明显横向溢出。

8. **输出结论模板（便于交接）**
   - 环境：URL、视口、可见列数与表头、build-info、chunk 比对结果。
   - 度量：`cw`、`sumW`、`blankPx`、末列 `thW`、store 各列 `realWidth`。
   - 判定：**容器留白** | **溢出** | **几何铺满但视觉空白（末列独占或多列尾部留空）**。
   - 证据：截图路径 + 右侧裁切图 + 视觉读回摘要一行。

详细检查表与 fit 分配说明见 [references/measurement-checklist.md](references/measurement-checklist.md)、[references/el-table-fit-notes.md](references/el-table-fit-notes.md)。

## Pitfalls

- **用函数名判断包是否含修复**：`ensureLastColumnFlex` 与 `flexColumnCount`/`registerFlexColumn` 可能是不同机制；须以 served 产物与实测列宽为准。
- **`blank=0` 即「无空白 / 已修复」**：末列可到 1000px+ 而文字仍在 40% 处结束；须结合 store 与右侧裁切视觉读回。
- **视口与用户不一致**：未 `set viewport 1920 …` 时 `cw` 与留白比例全错；帮助里用 `viewport` 而非 `resize`。
- **列组合与用户截图不一致**：默认 12 列测量无法复现用户 5 列现象；须走自定义列保存。
- **只量 colgroup 不看 th/store**：colgroup `width` 与视觉、与 fit 分配可能一致但仍需 store 解释「余量给谁」。
- **凭提交时间推断用户截图当时包**：用户截图时刻须与 dist 构建时间、build-info 对齐；已推送 commit ≠ 用户环境已替换 dist。
- **把产品路径、端口、像素写死进 skill**：用测量结果描述现象，避免绑定单一项目文件名。

## Verification

- [ ] OCR 得到的 URL 与后续打开、测量的 hash 一致。
- [ ] 视口宽高与用户报障或截图一致，且列组合通过 UI 保存达成。
- [ ] 同时存在 DOM 数字（`cw`、`sumW`、末列宽、blank/overflow）与至少一张运行包截图 + 视觉读回。
- [ ] 已读 el-table store 的 `minWidth`/`realWidth`，结论中说明余量是末列独占还是多列分散。
- [ ] 若声称「无缺陷」，截图右侧空白占比须与用户描述一致或已解释几何铺满与视觉差异；若声称「有缺陷」，须排除测量误差（视口、列组合、包版本）。
