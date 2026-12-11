# Summary
2026-12-11，github.com-tyvt-skills 提出在确认锁彻底释放前不向 `-G/` 子树写入，先绕开该范围处理其他仓库。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...**不要对 `-G/` 子树做任何写入**，直到你确认锁已经彻底释放。绕开它先跑其他范围，等锁的问题收口后再补。

一句话：**先小批量验证新写入能被 JSON 路径召回，再按仓库分批扩量，每批后用 `recall_diagnose` 确认消费层没有退化。`bug_root_cause` 宁缺毋滥，模糊的根因不进库。**

<!-- MEMORY_FIELDS
{
  "event_name": "-G子树写入暂缓",
  "goal": "暂缓写入",
  "summary": "2026-12-11，github.com-tyvt-skills 提出在确认锁彻底释放前不向 `-G/` 子树写入，先绕开该范围处理其他仓库。",
  "ranges": "13",
  "source_extraction_id": "e6270a059f424e079497ec362ed58053",
  "version": 1,
  "memory_type": "events"
}
-->