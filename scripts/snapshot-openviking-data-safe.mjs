#!/usr/bin/env node
/** One-off safe mirror: copy only existing src files; prune dst orphans under user/default */
import fs from "fs";
import path from "path";
import { fileURLToPath } from "url";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const SKILLS = path.resolve(__dirname, "..");
const SRC = path.join(process.env.USERPROFILE || "", ".openviking", "data", "viking", "default", "user", "default");
const DST = path.join(SKILLS, "openviking-data", "viking", "default", "user", "default");

function walk(root) {
  const out = [];
  if (!fs.existsSync(root)) return out;
  for (const name of fs.readdirSync(root)) {
    const p = path.join(root, name);
    const st = fs.statSync(p);
    if (st.isDirectory()) out.push(...walk(p));
    else out.push(p);
  }
  return out;
}

let copied = 0,
  skipped = 0,
  removed = 0;
for (const abs of walk(SRC)) {
  const rel = path.relative(SRC, abs);
  const to = path.join(DST, rel);
  try {
    fs.mkdirSync(path.dirname(to), { recursive: true });
    fs.copyFileSync(abs, to);
    copied++;
  } catch (e) {
    skipped++;
    console.warn("skip copy", rel, e.message);
  }
}
for (const abs of walk(DST)) {
  const rel = path.relative(DST, abs);
  const from = path.join(SRC, rel);
  if (!fs.existsSync(from)) {
    fs.unlinkSync(abs);
    removed++;
  }
}
console.log(JSON.stringify({ copied, skipped, removed }));
