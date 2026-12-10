#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Phase1 资源管道：批量把仓库/子模块导入 OpenViking 资源库。

策略（用户确认）：全量发现、子模块优先（实际代码在子模块）、无子模块仓导主仓、
排除他人 worktree 与非业务目录。走 `ov add-resource`（CLI），不触发会话抽取链路。

用法：
  python import_repos.py --check                # 只扫描+校验清单，打印计划，不导入
  python import_repos.py --dry-run              # 打印将执行的 ov 命令，不导入
  python import_repos.py --limit 2 --wait       # 真实导入前 2 个目标（首批验证）
  python import_repos.py --only <name> --wait   # 只导入指定仓库
  python import_repos.py --wait                 # 全量导入（后台分批跑）
  python import_repos.py --check --json         # 机器可读清单

idempotency：--skip-existing（默认开）时用 `ov ls <target>` 判断目标已存在则跳过；
重复投递→`--to` 精确 URI 为覆盖式，但本脚本默认用 --parent-auto-create + 固定 leaf 名，
故重复投递指向同一 URI，配合 skip-existing 实现"零新增"。
中间状态写工作区外缓存 ~/.dsh/cache/memory-pipeline/，产物不落项目目录。
"""
import argparse
import fnmatch
import json
import os
import subprocess
import sys
import time
from pathlib import Path

try:
    import yaml
except ImportError:
    print("ERROR: 需要 PyYAML (pip install pyyaml)", file=sys.stderr)
    sys.exit(2)

HERE = Path(__file__).resolve().parent
CONFIG = HERE / "config.yaml"
CACHE = Path(os.path.expanduser("~")) / ".dsh" / "cache" / "memory-pipeline"
STATE = CACHE / "import_state.json"
LOG = CACHE / "import.log"


def load_config():
    data = yaml.safe_load(CONFIG.read_text(encoding="utf-8")) or {}
    d = data.get("discovery") or {}
    return {
        "root": Path(d.get("root", "D:/repository")),
        "resource_parent": d.get("resource_parent", "viking://~/resources/repos"),
        "submodule_first": bool(d.get("submodule_first", True)),
        "exclude_dirs": set(d.get("exclude_dirs") or []),
        "exclude_patterns": list(d.get("exclude_patterns") or []),
        "import_no_submodule_repo": bool(d.get("import_no_submodule_repo", True)),
        "include_ext": d.get("include_ext"),
        "ignore_dirs": d.get("ignore_dirs", ""),
        "whitelist": set(data.get("repositories") or []),
    }


def parse_submodules(repo_dir):
    """返回已初始化的子模块相对路径列表（.gitmodules 中 path= 且目录存在）。"""
    gm = repo_dir / ".gitmodules"
    if not gm.exists():
        return []
    paths = []
    for line in gm.read_text(encoding="utf-8", errors="ignore").splitlines():
        s = line.strip()
        if s.startswith("path") and "=" in s:
            p = s.split("=", 1)[1].strip()
            if (repo_dir / p).exists():
                paths.append(p)
    return paths


def discover(cfg):
    """返回导入目标列表 [{name, path, target, source_repo, sub}]。"""
    targets = []
    root = cfg["root"]
    if not root.exists():
        print(f"ERROR: discover.root 不存在: {root}", file=sys.stderr)
        sys.exit(2)

    def excluded(name):
        return name in cfg["exclude_dirs"] or any(
            fnmatch.fnmatch(name, pat) for pat in cfg["exclude_patterns"]
        )

    for d in sorted(root.iterdir(), key=lambda p: p.name):
        if not d.is_dir() or excluded(d.name):
            continue
        whitelist = cfg["whitelist"]
        if whitelist and d.name not in whitelist:
            continue
        subs = parse_submodules(d) if cfg["submodule_first"] else []
        if subs:
            for sub in subs:
                leaf = sub.strip("/").replace("/", "__")
                targets.append({
                    "name": d.name,
                    "path": str(d / sub),
                    "target": f"{cfg['resource_parent']}/{d.name}/{leaf}",
                    "source_repo": d.name,
                    "sub": sub,
                })
        elif cfg["import_no_submodule_repo"]:
            targets.append({
                "name": d.name,
                "path": str(d),
                "target": f"{cfg['resource_parent']}/{d.name}",
                "source_repo": d.name,
                "sub": "",
            })
    return targets


def ov(args, timeout=1800):
    p = subprocess.run(["ov"] + args, capture_output=True, text=True,
                       encoding="utf-8", errors="replace", timeout=timeout)
    return p


def target_exists(target):
    p = ov(["ls", target, "--output", "json"], timeout=60)
    if p.returncode != 0:
        return False
    for line in p.stdout.splitlines():
        if line.strip().startswith("{"):
            return True
    return False


def build_cmd(t, cfg, wait):
    cmd = ["add-resource", t["path"], "--parent-auto-create",
           cfg["resource_parent"], "--reason", "多仓库记忆提取管道 Phase1 代码资源导入",
           "--tags", f"source_repo={t['name']}"]
    if t["sub"]:
        cmd += ["--tags", f"submodule={t['sub']}", "--tag-mode", "append"]
    if cfg["include_ext"]:
        cmd += ["--include", cfg["include_ext"]]
    if cfg["ignore_dirs"]:
        cmd += ["--ignore-dirs", cfg["ignore_dirs"]]
    if wait:
        cmd += ["--wait"]
    return cmd


def main():
    ap = argparse.ArgumentParser(description="Phase1 批量导入仓库/子模块到 OpenViking")
    ap.add_argument("--check", action="store_true", help="只扫描+校验，不导入")
    ap.add_argument("--dry-run", action="store_true", help="打印 ov 命令，不执行")
    ap.add_argument("--limit", type=int, default=0, help="最多导入 N 个目标（0=全部）")
    ap.add_argument("--only", default="", help="只导入指定 source_repo 名")
    ap.add_argument("--wait", action="store_true", help="每个目标等待处理完成")
    ap.add_argument("--no-skip-existing", action="store_true", help="不跳过已存在目标")
    ap.add_argument("--json", action="store_true", help="--check 时输出 JSON 清单")
    args = ap.parse_args()

    cfg = load_config()
    targets = discover(cfg)
    if args.only:
        targets = [t for t in targets if t["name"] == args.only]
    if args.limit and not args.check:
        targets = targets[: args.limit]

    print(f"[discover] root={cfg['root']} targets={len(targets)} "
          f"(sub={sum(1 for t in targets if t['sub'])}, main={sum(1 for t in targets if not t['sub'])})",
          flush=True)

    if args.json:
        print(json.dumps(targets, ensure_ascii=False, indent=2))
        return
    if args.check:
        for i, t in enumerate(targets, 1):
            print(f"  [{i}] {t['source_repo']}/{t['sub'] or '<main>'} -> {t['target']}")
        return

    CACHE.mkdir(parents=True, exist_ok=True)
    done, skipped, failed = 0, 0, 0
    total = len(targets)
    for i, t in enumerate(targets, 1):
        # 心跳：每目标一条，后台 watchdog 可读进度
        print(f"[import {i}/{total}] {t['source_repo']}/{t['sub'] or '<main>'} -> {t['target']}", flush=True)
        if not args.no_skip_existing and target_exists(t["target"]):
            print("  SKIP (exists)", flush=True)
            skipped += 1
            continue
        cmd = build_cmd(t, cfg, args.wait)
        if args.dry_run:
            print("  DRY: ov", " ".join(cmd), flush=True)
            continue
        p = ov(cmd)
        if p.returncode == 0:
            done += 1
            print("  OK", flush=True)
        else:
            failed += 1
            print(f"  FAIL(rc={p.returncode}): {p.stderr[:300]}", flush=True)
        STATE.write_text(json.dumps({"last": t["target"], "i": i, "total": total,
                                     "done": done, "skipped": skipped, "failed": failed,
                                     "ts": time.strftime("%Y-%m-%dT%H:%M:%S%z")},
                                    ensure_ascii=False, indent=2), encoding="utf-8")
    print(f"[summary] total={total} done={done} skipped={skipped} failed={failed}", flush=True)


if __name__ == "__main__":
    main()
