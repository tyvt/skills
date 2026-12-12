# 多仓库记忆提取管道扩仓 hop22 交接
github.com-tyvt-skills 于 2026-12-12 14:14–14:20 对扩仓 batch3 runner 完成有界监听段：确认存活、跨仓推进至 idx24、慢 dedup 判非挂死，准备交接 hop23。

## 链元信息与待办
- chain_id=多仓库记忆提取管道扩仓，hop=22（承接 hop21 交接文档第9节），下一跳 hop23；不设 maxHops，终止只看第4节清空。
- 原始目标：零覆盖仓扩仓补提（门户/苏住房/园区/太仓系），复用现成命令、单写进程、每批抽查；验收=零覆盖仓在 OV 产出记忆文件、抽查召回可用。
- 第4节待办：[P1] 续跑 batch3（55 候选仓）；[P2] 分类扩面、bug_root_cause 结构损坏修复；[P3] state 提交决策、过程产物清理；batch2 已 BATCH_DONE（writtenTotal=222）勿重跑。
- 完成判定=第4节全部清空；控成本每跳监听一段即交接，不设最后一跳。

## 判活与有界监听
- 14:14:33 state：phase=dry、status=running、idx=20/55、repo=惠山二期G、heartbeatAt=14:12:41、writtenTotal=0。
- 父 pwsh PID 10472（13:38:29 起）存活跑 mempipe-expand-batch3.ps1；子 python 17020（14:12:41 起）跑 --only 惠山二期G --dry-run；python 27560 属其它会话 ov-server 勿杀。
- 存活故未重跑、未另起写进程；仅起 watchdog job pwsh-07832255cb014844（计划 14 Ticks×30s≈7 分钟），11 Ticks 后请求取消。
- 11 Ticks（14:14:43→14:19:43）：idx 20→21（惠山二期H5）→22（惠山小程序）→24（惠山物管V1后端），writtenTotal 恒 0（Phase A dry 如预期）。

## 慢 dedup 判健康与已知坑
- idx24 自 14:16:05 同一子进程约 2.7 分钟；14:18:49 查 python 15288 CPU=1.06（低），ov.exe 30020 于 14:18:49 新起跑 dedup_key:bug_fix:09cef03f67acfe17 --limit 3，属慢 dedup churn 非挂死，由 600s taskkill 兜底。
- 禁止裸跑单仓 --only <repo> --dry-run --wait（无 600s taskkill 兜底）；必须走 batch runner；存活时勿并发第二写进程。
- 会话末正加载 handoff skill 准备写 hop22 交接文档并排程 hop23（target=new、chain_id 不变、不写 maxHops）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop22交接",
  "source_extraction_id": "f81c7e61fa854fce8cb34c83b6113479",
  "version": 1,
  "memory_type": "entities"
}
-->