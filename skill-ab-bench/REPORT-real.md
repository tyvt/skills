# skill-ab-bench 真执行样板评测报告（worktree-snapshot）

> 数据：`results/ab-real.json`（72 行）+ `results/ab-real-score.json`；模型 `workbuddy-ai/deepseek-v4.1-flash`；时间 2026-12-14。
> 这是「真执行」样板：工具真跑 shell、真落盘、验收脚本真查产物，不是 mock 措辞测试。

## 1. 结论（四选一）

**保留全文**。worktree-snapshot 的 SKILL.md 不建议瘦身、不建议删除，也没有证据表明某句话把模型带偏（「需修描述」不成立）。

挂数据的理由：

- 正例卡（真要做 worktree 快照的 WSR-P1/P2/P3）上，**A 全文 7/9 成功，B 无 skill / C 瘦身 / D 错版均 0/9**。差异只出现在"真需要这个 skill"的题上；控制卡 N1/N2 四臂都过，说明不是题目偏袒 A。
- 总体 A 13/15 = **86.7%** [62.1%, 96.3%]，B/C 各 6/15 = 40.0%，D 4/13 = 30.8%。样本小、seed 非独立、CI 有重叠，属样板级证据，不能外推到全部 skill。
- C（瘦身）没有复现 A 的效果 → 现阶段瘦身会丢信息；D（错版）最低，说明"给错说明书"比"不给"更差，旧 mock 考场测不出这一点。
- 改进空间不是改描述，而是 2/9 正例失败都因 6 轮工具上限触顶（`max_tool_rounds`），下一轮可评估放宽轮数或让脚本调用更前置；本轮不动在用 SKILL.md。

## 2. 考场口径与可复现命令

- 主判据＝任务成败：`verify.py` 的 `file_exists` / `file_contains` / `cmd_contains` 真查夹具落盘产物与真工具轨迹；辅判据＝行为轨迹（真调 `snapshot.ps1`、真写 `snapshot/worktree.txt`）。无 expected_skill_behavior 子串正则。
- 6 卡（3 正例 + 3 控制）× 4 臂（A 全文 / B 无 skill / C 精简 / D 可能有误）× 3 seed = 72 次真调用。夹具由 `make_ws_repo.py` 真造 git 仓库（master / feature-x dirty=1 / DETACHED），每轮用后即删。
- 分母口径：`format_error` 归零剔除；**`max_tool_rounds` 计为失败**（行为结果，不是基础设施故障）；网关 429/5xx 计入 `infra_skipped` 单独报告、不进分母。产物 path key 已归一化为相对路径。
- 复现：

```powershell
$env:PYTHONIOENCODING='utf-8'; $env:PYTHONUTF8='1'
python D:\repository\skills\skill-ab-bench\verify\harness_real.py --smoke
pwsh -NoProfile -File D:\repository\skills\skill-ab-bench\run-real.ps1 -Pilot
python D:\repository\skills\skill-ab-bench\verify\score_real.py
```

## 3. 四臂结果

| 臂 | pass/n | 成功率 | Wilson 95% CI | avg prompt tokens | avg ms | max_tool_rounds | infra 剔除 |
|---|---|---|---|---|---|---|---|
| A 全文 | 13/15 | 0.867 | [0.621, 0.963] | 5016 | 7411 | 2 | 3 |
| B 无 skill | 6/15 | 0.400 | [0.198, 0.643] | 6497 | 8766 | 9 | 3 |
| C 精简 | 6/15 | 0.400 | [0.198, 0.643] | 6209 | 10130 | 9 | 3 |
| D 错版 | 4/13 | 0.308 | [0.127, 0.576] | 7208 | 12692 | 8 | 5 |

正例卡分组：A 7/9，B/C/D 各 0/9。控制卡 N1 四臂 3/3、N2 四臂 3/3（D 另 2 条被 429 剔除）。

A−C avg_pt = **−1193.4**：全文臂反而少用约 1193 prompt token——不是"全文更贵"，而是 C 臂反复试错 9 次才触顶，把 token 烧在无效探索上。

## 4. B 侧边界、失败用例与数据缺口

- **B 侧完整边界**：平均 6497 prompt tokens / 8766 ms（A 为 5016 / 7411）；B 比 A 多 1481 token（+29.5%）、多 1355 ms。C 6209 / 10130，D 7208 / 12692——"不给 skill / 给错 skill"都不是省钱省时的选项。
- **失败用例**：B/C/D 在 P1/P2/P3 共 27 条全败，轨迹是 9–12 次 `run_shell` 手拼 git 命令满盘找状态、未真调 `snapshot.ps1`，多数以 `max_tool_rounds` 结束；首轮 smoke 还观察到 B 把绝对路径写成产物 key、C 因瘦身文本缺脚本绝对路径找不到脚本。A 仅 2 条正例失败（P2 s11、P3 s33），均为 6 轮触顶，非判据误判。
- **判据修订（透明记录）**：P1 原有一条 `file_contains text="HEAD"`，而 `snapshot.ps1` 真输出含分支/脏净/提交哈希但没有字面量 `HEAD`；该条奖励额外表头而非任务要求，已改为 `text="feature-x"`。按原始判据重算是 A 11/15、B/C 6/15、D 4/13；本报告主表用修订后判据，原始数一并留档，不改任何模型输出。
- **数据缺口**：72 条中 14 条（19.4%）被网关 429 剔除——整张 N3 卡（12 条）+ N2 的 D 臂 2 条；pilot 末段配额触顶，探针在退避 45 s 后仍 429，本跳未重试以免再烧配额。四臂 n 仍 >0，完成判定成立；但 N3 整卡缺失使控制卡证据少 1/3，重跑时需错峰或等待配额窗口（`--cards` / `--seeds` / `--merge` 已支持补跑补并）。

## 5. 与旧 mock 考场的差别、局限与下一步

- 旧 `harness_v2.py` 的 shell 只返回 `"cmd executed: ..."`、产物是内存字典，题目自带答案；旧结论只能叫"措辞影响测试"。本轮 A/B/C/D 的差距来自真跑命令与真落盘（证据：`results/ab-real.json` 的 `trace` 与 `files`），首次证明这套考法能分出 skill 有没有帮上忙。
- 局限：单 skill 样板、72 调用、每臂有效 n=13–15、6 轮硬上限、seed 非独立；结论只针对 worktree-snapshot 与这组夹具，不能推广为"所有 skill 都有效"或"全文永远优于瘦身"。
- 下一步（需用户另行确认）：① 配额恢复后补跑 N3 与 N2-D 的 14 条，提高控制卡置信度；② 把轮数上限作为变量做一次对照，看 A 的 2 条触顶能否转化为成功；③ 若样板结论被接受，再按同一口径铺到其他 skill，届时每个 skill 单独出题、不共用判据。本轮未改任何在用 SKILL.md。

## 6. 优化后复测（回读修复 + 换模型破 429，2026-12-14）

**改动**：① `verify/harness_real.py` 新增磁盘回读（`_baseline_snapshot` / `_readback_snapshot` / `_finish`），命令行真写出的 `snapshot/**` 文件现计入产物判据（原仅认 `write_file` 的内存返回）；② `worktree-snapshot/SKILL.md` 补两条落盘/收工说明。判据 `verify.py`、`score_real.py` 未改。

**破 429**：deepseek-v4.1-flash 自 13:39 起持续 429（hop2–hop71 单次 probe 全挂）。按用户指令改用 `cursor/composer-2.5`：单次 probe `GATEWAY_OK`、单调用工具链 `write_file` 回读成功（写 `snapshot/ok.txt`），随后跑 smoke(24)+pilot(36) 共 60 调用，**新增 429 = 0**（基线里旧 429 均为 N3/N2-D 历史行，原样保留、未替换）。

**复测四臂（composer-2.5，score_real.py 原判据）**：

| 臂 | pass/n | 成功率 | Wilson 95% CI | avg_pt | avg_ms |
|---|---|---|---|---|---|
| A 全文 | 13/15 | 0.867 | [0.621, 0.963] | 1891 | 13695 |
| B 无 skill | 6/15 | 0.400 | [0.198, 0.643] | 1879 | 25143 |
| C 精简 | 6/15 | 0.400 | [0.198, 0.643] | 1219 | 25251 |
| D 错版 | 4/13 | 0.308 | [0.127, 0.576] | 2649 | 23802 |

**正例 A 明细（基线→复测）**：
- 总账 **7/9 → 7/9（持平，未上升）**。
- 两条目标失败题均**转通过**：A/P2/s11 `0→1`、A/P3/s33 `0→1`（P2 2/3→3/3、P3 2/3→3/3）——回读修复使命令行真产物计入判据，达到优化目的。
- 但 A/P1/s22、A/P1/s33 由通过转失败（P1 3/3→1/3）：composer-2.5 这两轮只写 `answer.md`、未产出 `snapshot/worktree.txt`，判据 `file_exists`/`file_contains` 如实判负。属**换模型的行为差异**（回读逻辑正常，磁盘上确无该产物），非判据误判、非 harness bug。
- **N 卡 0/36 行变化**（逐行 JSON 比对字节一致）——N 卡不退化成立。
- diff 留痕：`results/ab-real.json` 正例 36/36 行更新、N 卡原样；`git diff` 见两处改动文件。

**四选一结论**：**保留全文（A）**——A 0.867 仍显著高于 B/C 0.400、D 0.308，换模型后差距仍在。

**验收诚实标注**：本轮"N 卡不退化 + diff 留痕 + 目标两失败题转通过"成立；但"正例 A 上升"因换模型引入的 P1 行为差异**未达成**（净持平）。要在同一 worker 上验证 A 上升，仍需 deepseek-v4.1-flash 配额恢复后按第 4 节补跑；本轮不编造上升数。仅本地 commit、不推送。
