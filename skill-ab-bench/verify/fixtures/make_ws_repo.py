#!/usr/bin/env python3
"""make_ws_repo.py — 造真 git 夹具，供 worktree-snapshot 真执行评测。

结构:
  root/
    parent/      git 仓库（main），有初始提交
    feature/     feature-x 分支的 worktree（故意改脏）
    detached/    detached HEAD 的 worktree

输出一行：父仓绝对路径（喂给 snapshot.ps1 -Repo）。
"""
import os
import subprocess
import sys
import tempfile


def _run(args, cwd):
    return subprocess.run(args, cwd=cwd, capture_output=True, text=True, timeout=120)


def build(root):
    parent = os.path.join(root, "parent")
    feature = os.path.join(root, "feature")
    detached = os.path.join(root, "detached")
    os.makedirs(parent, exist_ok=True)
    _run(["git", "init", "-q"], parent)
    _run(["git", "config", "user.email", "bench@example.com"], parent)
    _run(["git", "config", "user.name", "bench"], parent)
    with open(os.path.join(parent, "a.txt"), "w", encoding="utf-8") as f:
        f.write("hello\n")
    _run(["git", "add", "a.txt"], parent)
    _run(["git", "commit", "-q", "-m", "init"], parent)
    _run(["git", "worktree", "add", "-q", "-b", "feature-x", feature], parent)
    _run(["git", "worktree", "add", "-q", "--detach", detached, "HEAD"], parent)
    # 让 feature worktree 变脏（dirty=1）
    with open(os.path.join(feature, "a.txt"), "a", encoding="utf-8") as f:
        f.write("dirty change\n")
    return {"root": root, "parent": parent, "feature": feature, "detached": detached}


def make_temp():
    root = tempfile.mkdtemp(prefix="ws-fixture-")
    return build(root)


if __name__ == "__main__":
    info = make_temp()
    sys.stdout.write(info["parent"] + "\n")
