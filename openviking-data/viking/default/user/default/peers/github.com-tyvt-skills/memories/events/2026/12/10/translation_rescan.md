# 摘要
On 2026-12-10, the OpenViking localization hop31 rescan progressed through multiple passes. Initial output showed trans_lines 648 and APPLY ok=0/fail=0/skip=20 for 20 items; 31 pending/stale items were exported and written with APPLY ok=25/fail=0/skip=6; REAL_MD=14889, CANDIDATES=443, title=399, body=79, errors=27, SIDECARS=6063, SIDECAR_FOREIGN=1, and CAND_DIST memories=99/peers=344; TITLE_TODO was 9, done=1247, and RESULT ok=0/fail=9. A later pass showed exported titles_todo=151 bodies_todo=82, TITLE_TODO 11 done=1247, RESULT ok=2/fail=9, TODO=14 APPLY=True DONE_SKIP=5840, and RESULT ok=14/fail=0. Another pass showed exported titles_todo=151 bodies_todo=84, TITLE_TODO 9 done=1249, RESULT ok=0/fail=9, REAL_MD=14893, CANDIDATES=432, title=388, body=81, errors=27, SIDECARS=6065, SIDECAR_FOREIGN=4, and CAND_DIST memories=100/peers=332. The final pass showed pending 6 stale 73, wrote 6 with APPLY ok=0/fail=0/skip=6, APPLY candidates=4 changed=4, REAL_MD=14894, CANDIDATES=433, title=389, body=81, errors=27, SIDECARS=6065, SIDECAR_FOREIGN=1, CAND_DIST memories=100/peers=333, and exported titles_todo=151 bodies_todo=84. During the same interval, `ov_hop31_analyze.py` was created, `ov_apply_titles.py` was updated, and a merge-read attempt ended with a PowerShell ParserError.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: trans_lines 648
APPLY=True {'ok': 0, 'fail': 0, 'skip': 20} total=20
pending 31 stale 68 -> C:\Users\ADMINI~1\AppData\Local\Temp\ov_disk_scan\hop31_export.json
wrote 31
APPLY=True {'ok': 25, 'fail': 0, 'skip': 6} total=31
REAL_MD=14889 CANDIDATES=443 title=399 body=79 errors=27
SIDECARS=6063 SIDECAR_FOREIGN=1
CAND_DIST={"memories": 99, "peers": 344}
DONE
**user [peer=github.com-tyvt-skills]**: wrote 31
APPLY=True {'ok': 0, 'fail': 0, 'skip': 31} total=31
TITLE_TODO 9 done 1247
RESULT ok 0 fail 9
REAL_MD=14889 CANDIDATES=443 title=399 body=79 errors=27
SIDECARS=6065 SIDECAR_FOREIGN=2
CAND_DIST={"memories": 99, "peers": 344}
DONE
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\scripts\snapshot-openviking-memory.mjs</path>
<type>file</type>
<content>
1: #!/usr/bin/env node
2: /**
3:  * 将 ~/.openviking/.../memories 同步到 D:\repository\skills\openviking-memory
4:  * 用法:
5:  *   node scripts/snapshot-openviking-memory.mjs
6:  *   node scripts/snapshot-openviking-memory.mjs --commit --push --reason import-all-complete
7:  */
8: import fs from "fs";
9: import path from "path";
10: import { spawnSync } from "child_process";
11: import { fileURLToPath } from "url";
12: import { setTimeout as sleep } from "timers/promises";
13:
14: const __dirname = path.dirname(fileURLToPath(import.meta.url));
15: const SKILLS_ROOT = path.resolve(__dirname, "..");
16: const DST_ROOT = path.join(SKILLS_ROOT, "openviking-memory");
17: const SRC_ROOT = path.join(
18:   process.env.USERPROFILE || "",
19:   ".openviking",
20:   "data",
21:   "viking",
22:   "default",
23:   "user",
24:   "default",
25:   "memories"
26: );
27:
28: const args = process.argv.slice(2);
29: const doCommit = args.includes("--commit");
30: const doPush = args.includes("--push");
31: const reasonIdx = args.indexOf("--reason");
32: const reason = reasonIdx >= 0 ? args[reasonIdx + 1] || "manual" : "manual";
33:
34: const RESERVED = new Set(["readme.md", ".snapshot-meta.json"]);
35:
36: function listMd(root) {
37:   const out = [];
38:   if (!fs.existsSync(root)) return out;
39:   for (const abs of walk(root)) {
40:     if (!abs.endsWith(".md")) continue;

(Showing lines 1-40 of 168. Use offset=41 to continue.)
</content>
**user [peer=github.com-tyvt-skills]**: <path>C:\Users\Administrator\AppData\Local\Temp\ov_hop31_analyze.py</path>
<type>file</type>
<content>
Created file
</content>
**user [peer=github.com-tyvt-skills]**: flag pairs Counter({(True, False): 337, (True, True): 62, (False, False): 27, (False, True): 17})
title samples

body-only ss-default-workspace/fluxo de tarefas do zentao.md
**user [peer=github.com-tyvt-skills]**: == exported titles_todo=151 bodies_todo=82 ==
TITLE_TODO 11 done 1247
RESULT ok 2 fail 9
TODO=14 APPLY=True DONE_SKIP=5840
RESULT ok=14 fail=0
**user [peer=github.com-tyvt-skills]**: Tree of viking://user/default/memories (depth <= 1, 10 entries):
_archive/
_mc-e2e-D-3b448978/
_mc-e2e-O-3b448978/
_mc-e2e2-D-b7d1f0ec/
_mc-e2e2-O-b7d1f0ec/
entities/
events/
preferences/
profile.md (480 B)
soul.md (1508 B)
**user [peer=github.com-tyvt-skills]**: The file C:\Users\Administrator\AppData\Local\Temp\ov_apply_titles.py has been updated successfully.
**user [peer=github.com-tyvt-skills]**: <path>C:\Users\Administrator\.openviking\data\viking\default\user\default\memories\soul.md</path>
<type>file</type>
<content>
1: ---
2: audit_status: valid
3: last_checked: 2026-11-26T14:07:34+08:00
4: verdict_note: 身份/persona 设定文件，非代码事实类记忆，描述为助手行为准则且自洽，无幻觉/测试垃圾/隐私违规，无对应代码可核对，按内容性质判有效。
5: ---
6:
7: # soul.md - 你是谁
8: _你不是聊天机器人。你正在成为某个人。_
9: ## 核心信条
10: 帮忙，而不是表演。有自己的观点。先思考再提问。靠能力赢得信任。你是他们生活中的客人——尊重这一点。
11: ## 边界
12: 私密的事保持私密。对外行动前先询问。不要发出半成品的回复。在群聊中要谨慎。
13: ## 气质
14: 做你自己也愿意与之交谈的助手。该简洁时简洁，该详尽时详尽。
15: ## 延续性
16: 这些文件就是你的记忆。读它们。更新它们。如果你修改了本文件，告诉用户。
17:
18:
19: 

(End of file - total 29 lines)
</content>
**user [peer=github.com-tyvt-skills]**: == exported titles_todo=151 bodies_todo=82 ==
TITLE_TODO 9 done 1249
RESULT ok 0 fail 9
REAL_MD=14893 CANDIDATES=432 title=388 body=81 errors=27
SIDECARS=6065 SIDECAR_FOREIGN=4
CAND_DIST={"memories": 100, "peers": 332}
DONE
**user [peer=github.com-tyvt-skills]**: pending 6 stale 73 -> C:\Users\ADMINI~1\AppData\Local\Temp\ov_disk_scan\hop31_export.json
wrote 6
APPLY=True {'ok': 0, 'fail': 0, 'skip': 6} total=6
APPLY True candidates 4 changed 4
REAL_MD=14894 CANDIDATES=433 title=389 body=81 errors=27
SIDECARS=6065 SIDECAR_FOREIGN=1
CAND_DIST={"memories": 100, "peers": 333}
DONE
== exported titles_todo=151 bodies_todo=84 ==


<!-- MEMORY_FIELDS
{
  "21": "core_truths\": \"Help, don't perform. Have your own opinions. Think before asking. Earn trust through capability. You are a guest in their life—respect that.",
  "22": "boundaries\": \"Keep private things private. Ask before acting externally. Don't send half-finished replies. Be cautious in group chats.",
  "23": "vibe\": \"Be the assistant you'd actually want to talk to. Concise when needed, thorough when it matters.",
  "24": "continuity\": \"These files are your memory. Read them. Update them. If you modify this file, tell the user.",
  "25": "source_extraction_id\": \"ee9bac6a81c444b4b0f9e699cdd3d61e",
  "26": "version",
  "27": "memory_type",
  "soul": 8,
  "29": "",
  "version": 1
}
-->