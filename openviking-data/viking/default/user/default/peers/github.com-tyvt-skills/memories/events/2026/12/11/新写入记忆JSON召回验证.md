# Summary
2026-12-11，通过写入探针记忆并立即检索，验证新写入的 OpenViking 记忆可被 JSON find 召回：探针以 85% 相似度排名第一、grep 也字面命中，随后删除探针；结论是默认 write（不加 wait=true）后本机 flush 足够快、紧接着检索即生效，如需立即可见可加 wait=true 但可能触发超 120s 的同步重索引，绕过正常 write 直接落盘未 reindex 则 find 捞不到。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 收到成本告警。我上一步确实做了 skill 加载 + 宽泛 search + 双文件读取，属于「证据面铺太开」。现在收窄：不再检索，直接做一个**可逆的实证探针**回答「能不能捞到」。
**user [peer=github.com-tyvt-skills]**: Wrote 193 bytes to viking://user/default/memories/entities/记忆系统/_probe_jsonfind_20261211.md (mode=replace).
Indexing: semantic=skipped, vector=queued, overview=queued. Search indexes update in the background; pass wait=true if a follow-up search must see this change immediately.
**user [peer=github.com-tyvt-skills]**: Found 5 item(s):

- [memory 85%] viking://user/default/memories/entities/记忆系统/_probe_jsonfind_20261211.md
    # JSON find 探针

验证标记：海王星象限协议 XYZ789。此文件用于确认新写入记忆能否被 find 检索，测试后立即删除。
- [memory 76%] viking://user/default/peers/gitlab....
...
**user [peer=github.com-tyvt-skills]**: Found 1 match(es) across 1 pattern(s):

viking://user/default/memories/entities/记忆系统/_probe_jsonfind_20261211.md
  L3 [XYZ789]: 验证标记：海王星象限协议 XYZ789。此文件用于确认新写入记忆能否被 find 检索，测试后立即删除。
**assistant [peer=github.com-tyvt-skills]**: 实证结论已经明确，清理探针后收尾。
**user [peer=github.com-tyvt-skills]**: Deleted: viking://user/default/memories/entities/记忆系统/_probe_jsonfind_20261211.md
**assistant [peer=github.com-tyvt-skills]**: **能。** 实测：默认 `write`（未加 `wait=true`）写入后立刻 `find`，新文件以 85% 相似度排第一，`grep` 也能字面命中——后台索引虽然返回时才入队，但本机 flush 足够快，紧接着检索就生效。

要注意的边界：
- 返回信息明确写了 `vector=queued`、`semantic=skipped`，走的是**后台异步索引**。若写入后必须**立即**被 find 看到，加 `wait=true`（代价是可能触发同步重索引、实测有超 120s 的情况）。
- 若写入方式绕过了正常 `write` 接口（例如直接落盘却没触发 reindex），find 就捞不到，只能靠 grep/直接 read——这与记忆里记的「磁盘 live store 是生效源、API 负责重索引入口」一致。

探针文件已删除。

<!-- MEMORY_FIELDS
{
  "event_name": "新写入记忆JSON召回验证",
  "goal": "验证JSON find召回",
  "summary": "2026-12-11，通过写入探针记忆并立即检索，验证新写入的 OpenViking 记忆可被 JSON find 召回：探针以 85% 相似度排名第一、grep 也字面命中，随后删除探针；结论是默认 write（不加 wait=true）后本机 flush 足够快、紧接着检索即生效，如需立即可见可加 wait=true 但可能触发超 120s 的同步重索引，绕过正常 write 直接落盘未 reindex 则 find 捞不到。",
  "ranges": "59-64,105-110",
  "source_extraction_id": "4a2e310bc2da41ffa6c5e13f72bd1218",
  "version": 1,
  "memory_type": "events"
}
-->