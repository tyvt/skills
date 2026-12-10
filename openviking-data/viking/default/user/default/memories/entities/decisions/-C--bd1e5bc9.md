---
decision_id: -C--bd1e5bc9
source_repo: 苏住房防汛C端
commit_sha: bd1e5bc9f93a44d0c5573b0085e666de27e928fd
created: 2026-11-06
dedup_key: 1f9da40be3d70d29
---

# fix(汛前检查): 积水深度进度条去掉原生轨道边框



ref8443 进度条原为原生 input[type=range]，浏览器默认绘制带边框的
矩形轨道。改为 appearance:none 并运行时注入自绘轨道样式：无边框、
圆角进度线（蓝→灰）+ 蓝色圆点滑块，随数值更新填充比例。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->