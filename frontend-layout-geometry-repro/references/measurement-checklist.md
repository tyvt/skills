# 布局几何复现 — 度量与证据清单

## 运行包对齐

| 项 | 做法 | 通过标准 |
|----|------|----------|
| build-info | eval `#build-info` → commit-id, build-time | 与 dist `index.html` / `version.json` 一致 |
| 入口 hash | `index.html` 内 script 文件名 | 磁盘存在且 mtime 合理 |
| served vs dist | 下载运行中 chunk 与本地文件比对 | 长度相同且内容一致 |

## DOM 一次采集字段

```text
cw          body-wrapper clientWidth
sumW        Σ th.getBoundingClientRect().width
blankPx     cw - sumW（或末列 right 到容器 right）
lastThW     最右可见列表头宽
scrollW     body scrollWidth
heads[]     可见列表头文案顺序
```

## store 一次采集字段（每列）

```text
label, width, minWidth, realWidth
```

## 视觉证据

| 产物 | 用途 |
|------|------|
| 全页或视口 screenshot | 与用户报障图对比列数、空白占比 |
| 右侧裁切 PNG | 判断行线是否贯穿、文字是否贴左、灰底是否延伸到右缘 |
| analyze_image 摘要 | 空白约占卡片宽度 %、表格右缘约在图宽 % |

## 判定矩阵

| sumW vs cw | store 形态 | 视觉右侧 | 归类 |
|------------|------------|----------|------|
| sumW < cw | 固定列为主 | 容器内纯白 | **容器留白** |
| sumW > cw | — | 出现横向滚动或裁切 | **溢出** |
| sumW = cw | 单列 realWidth 极大 | 末列内大片空、文字在左 | **几何铺满 / 视觉空白（末列独占余量）** |
| sumW = cw | 多列 realWidth 按比例放大 | 每列文字右侧均有空 | **几何铺满 / 视觉空白（余量分散）** |

## localStorage 复现注意

- 键名因页面而异，须从当前路由对应 mixin 推断；清空或写入须 **reload** 后再量。
- 最终结论列组合须来自 **自定义列表显示 → 保存**，localStorage 仅作辅助复位。
