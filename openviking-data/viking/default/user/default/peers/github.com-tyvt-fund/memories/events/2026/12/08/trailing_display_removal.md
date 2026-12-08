# Summary
On 2026-12-08, the user requested removing trailing take-profit from the display panel because it was completely ineffective and visually distracting.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 唯一值得改的：把科创50 的极值卖点第一档，从 85 调到 90。

删掉死代码：既然移动止盈（trailing）完全不生效，在展示面板里也不要显示了，免得干扰你的视觉。
然后重跑HTML
**assistant [peer=github.com-tyvt-fund]**: 收到三项改动：科创50极值卖点第一档 85→90、展示面板移除移动止盈显示、重跑 HTML。涉及 UI 展示层，先定位代码与生成链。

<!-- MEMORY_FIELDS
{
  "event_name": "trailing_display_removal",
  "goal": "Hide dead trailing display",
  "summary": "On 2026-12-08, the user requested removing trailing take-profit from the display panel because it was completely ineffective and visually distracting.",
  "ranges": "6-7",
  "source_extraction_id": "bfaf4dfb6ba841a69c346dff690a8fa7",
  "version": 1,
  "memory_type": "events"
}
-->