# us trend fuse tooltip（记录）


# us trend fuse tooltip
基金回测面板中，针对美股 trend-fuse 建议卡片条件说明的悬停提示框。

## 实现
- 每日建议卡片由 `DAILY_ADVICE_BY_CODE` 在客户端渲染。
- 建议 JSON 包含 `tip`，在已验证输出中其值为 `距近252日高点`，出现两次。
- 提示框使用 `.cond-info[data-tip]` 和 `#daily-advice .cond-info:hover::after { content: attr(data-tip); ... }`。
- 渲染出的提示框样式为绝对定位、white-space nowrap、深色背景 `rgb(51, 51, 51)`、白色文字、4px 8px 内边距、4px 圆角、0.75rem 字号，以及细微的阴影。

## 已验证范围
- 验证过的卡片是 NDX 和 SPX，均带有 `data-tip="距近252日高点"`。
- 真实悬停返回 `hovered:true`，提示框内容为 `距近252日高点`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_feature",
  "name": "us_trend_fuse_tooltip",
  "source_extraction_id": "27f6f35e0acb47dfa160a69ed05fb86d",
  "version": 1,
  "memory_type": "entities"
}
-->