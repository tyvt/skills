#!/usr/bin/env node
/**
 * 把 dsh-mnemon 的 managed Documents 镜像到 skills/mnemon-documents/
 * 源：%USERPROFILE%\.mnemon\documents  （index.json + active/*.md）
 * Documents 是 dsh-mnemon 唯一不能自动重建的本地数据，故纳入每日快照。
 *
 * node scripts/snapshot-mnemon-documents.mjs [--commit] [--push] [--reason manual]
 */
import fs from "fs";
import path from "path";
import { spawnSync } from "child_process";
import { fileURLToPath } from "url";
import { setTimeout as sleep } from "timers/promises";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const SKILLS_ROOT = path.resolve(__dirname, "..");
const DST_ROOT = path.join(SKILLS_ROOT, "mnemon-documents");
const SRC_ROOT = path.join(process.env.USERPROFILE || "", ".mnemon", "documents");

const args = process.argv.slice(2);
const doCommit = args.includes("--commit");
const doPush = args.includes("--push");
const reasonIdx = args.indexOf("--reason");
const reason = reasonIdx >= 0 ? args[reasonIdx + 1] || "manual" : "manual";

const RESERVED = new Set([".snapshot-meta.json"]);

function* walk(dir) {
  for (const name of fs.readdirSync(dir)) {
    const p = path.join(dir, name);
    const st = fs.statSync(p);
    if (st.isDirectory()) yield* walk(p);
    else yield p;
  }
}

function listFiles(root) {
  const out = [];
  if (!fs.existsSync(root)) return out;
  for (const abs of walk(root)) {
    const base = path.basename(abs);
    if (base.startsWith(".")) continue;
    out.push(path.relative(root, abs).replace(/\\/g, "/"));
  }
  return out;
}

if (!fs.existsSync(SRC_ROOT)) {
  console.error("ERR: mnemon documents 源不存在:", SRC_ROOT);
  process.exit(1);
}
fs.mkdirSync(DST_ROOT, { recursive: true });

const srcRel = new Set(listFiles(SRC_ROOT));
let copied = 0;
let bytes = 0;
for (const rel of srcRel) {
  const from = path.join(SRC_ROOT, rel);
  const to = path.join(DST_ROOT, rel);
  fs.mkdirSync(path.dirname(to), { recursive: true });
  fs.copyFileSync(from, to);
  copied++;
  bytes += fs.statSync(to).size;
}

// 删除同步：源已不存在的目标文件要移除，避免快照残留陈旧文档（含被删的 active 文档）。
let removed = 0;
for (const rel of listFiles(DST_ROOT)) {
  if (RESERVED.has(rel.toLowerCase())) continue;
  if (!srcRel.has(rel)) {
    fs.unlinkSync(path.join(DST_ROOT, rel));
    removed++;
  }
}

// 校验：拒绝空文件，保留 nul / truncated 检测，防止半写入被当成成功快照。
const bad = [];
for (const rel of srcRel) {
  const abs = path.join(DST_ROOT, rel);
  if (rel.endsWith(".json")) {
    try {
      JSON.parse(fs.readFileSync(abs, "utf8"));
    } catch (e) {
      bad.push({ rel, why: "bad-json" });
    }
    continue;
  }
  const b = fs.readFileSync(abs);
  if (b.length === 0) { bad.push({ rel, why: "empty" }); continue; }
  let zeros = 0;
  for (const x of b) if (x === 0) zeros++;
  if (zeros > b.length * 0.05) { bad.push({ rel, why: `nul ${zeros}/${b.length}` }); continue; }
}

if (bad.length) {
  console.error("ERR: mnemon documents 校验失败", bad.slice(0, 10));
  process.exit(2);
}

const meta = {
  syncedAt: new Date().toISOString(),
  reason,
  src: SRC_ROOT,
  dst: DST_ROOT,
  fileCount: srcRel.size,
  bytes,
  copied,
  removed,
};
fs.writeFileSync(path.join(DST_ROOT, ".snapshot-meta.json"), JSON.stringify(meta, null, 2), "utf8");

console.log(
  `OK: ${srcRel.size} files, ${(bytes / 1024).toFixed(1)} KB | copy=${copied} remove=${removed} | ${reason}`
);

if (!doCommit) process.exit(0);

const git = (gargs) => {
  const r = spawnSync("git", gargs, { cwd: SKILLS_ROOT, encoding: "utf8" });
  if (r.status !== 0) {
    console.error("git", gargs.join(" "), r.stderr || r.stdout);
    process.exit(r.status || 1);
  }
  return (r.stdout || "").trim();
};

git(["add", "mnemon-documents"]);
const st = git(["status", "--porcelain", "--", "mnemon-documents"]);
if (!st) {
  console.log("Git: 无变更，跳过提交");
  process.exit(0);
}

const msg = `chore(mnemon-documents): 快照 ${meta.fileCount} files (${reason})`;
git(["-c", "core.safecrlf=false", "commit", "-m", msg]);
console.log("Git: committed", git(["log", "--oneline", "-1"]));

if (!doPush) process.exit(0);

for (let i = 1; i <= 5; i++) {
  const r = spawnSync("git", ["push", "origin", "main"], { cwd: SKILLS_ROOT, encoding: "utf8" });
  const out = (r.stdout || "") + (r.stderr || "");
  if (r.status === 0 || /up-to-date|main -> main/.test(out)) {
    console.log("Git: push OK");
    process.exit(0);
  }
  console.warn(`Git: push 第 ${i} 次失败，15s 后重试`);
  await sleep(15000);
}
process.exit(1);
