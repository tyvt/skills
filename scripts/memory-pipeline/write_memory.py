#!/usr/bin/env python3
"""Phase0 写入层：把一条带 frontmatter 的决策记忆确定性写入 OpenViking。

走 ov CLI（非 memory_store），不触发会话抽取链路；写入前做 frontmatter 校验与脱敏扫描。
用法：
  python write_memory.py <md文件>                  # 校验 + 写入 + 读回验证
  python write_memory.py <md文件> --check          # 只校验，不写入
  python write_memory.py <md文件> --dry-run        # 打印将执行的 ov 命令，不写入
"""
import argparse
import datetime as dt
import re
import subprocess
import sys
from pathlib import Path

URI_PREFIX = "viking://user/default/memories/entities/decisions/"
REQUIRED = ("decision_id", "source_repo", "commit_sha", "created")

# 脱敏规则：命中即拒绝，提示改用 {{ov_privacy:...}} 引用（不自动改写内容）
SENSITIVE = [
    ("private_key", re.compile(r"-----BEGIN (?:RSA |EC )?PRIVATE KEY-----")),
    ("aws_key", re.compile(r"\bAKIA[0-9A-Z]{16}\b")),
    ("bearer_token", re.compile(r"(?i)bearer\s+[A-Za-z0-9._-]{20,}")),
    ("password_assign", re.compile(r"(?i)\b(pass(word)?|passwd|secret)\s*[:=]\s*['\"][^'\"]{6,}['\"]")),
    ("cn_password", re.compile(r"(?:默认(?:值|密码)|口令|密码)\s*(?:为|是|设置为|等于)\s*[:：]?\s*['\"]?[A-Za-z0-9][A-Za-z0-9!@#$%^&*._-]{5,}['\"]?")),
    # 裸混合口令：连续串同时含大小写+数字+符号(!@#$%^&*)，长度>=8；
    # 前后排除 Base64/JWT/路径字符(+/=.-_/)，避免误伤 commit sha / AKIA / {{ov_privacy:}} 引用。
    ("bare_mixed_secret", re.compile(
        r"(?<![A-Za-z0-9+/=_.\-])"
        r"(?=[A-Za-z0-9!@#$%^&*]{8,}(?![A-Za-z0-9+/=_.\-]))"
        r"(?=[A-Za-z0-9!@#$%^&*]*[a-z])(?=[A-Za-z0-9!@#$%^&*]*[A-Z])"
        r"(?=[A-Za-z0-9!@#$%^&*]*[0-9])(?=[A-Za-z0-9!@#$%^&*]*[!@#$%^&*])"
        r"[A-Za-z0-9!@#$%^&*]{8,}(?![A-Za-z0-9+/=_.\-])")),
    ("internal_ip", re.compile(r"\b10\.\d{1,3}\.\d{1,3}\.\d{1,3}\b|\b192\.168\.\d{1,3}\.\d{1,3}\b")),
]


def ov(args):
    p = subprocess.run(["ov"] + args, capture_output=True, text=True, encoding="utf-8", timeout=120)
    if p.returncode != 0:
        raise RuntimeError(f"ov 失败: {' '.join(args[:3])} :: {p.stderr[:200]}")
    return p.stdout


def parse_frontmatter(text):
    m = re.match(r"^---\s*\n(.*?)\n---\s*\n", text, re.S)
    if not m:
        return None, text
    fm = {}
    for line in m.group(1).splitlines():
        if ":" in line:
            k, v = line.split(":", 1)
            fm[k.strip()] = v.strip()
    return fm, text[m.end():]


def check(text):
    fm, body = parse_frontmatter(text)
    errors = []
    if fm is None:
        return None, ["缺少 frontmatter (--- ... ---)"]
    for k in REQUIRED:
        if not fm.get(k):
            errors.append(f"frontmatter 缺必需字段: {k}")
    for name, rx in SENSITIVE:
        if rx.search(text):
            errors.append(f"疑似敏感信息({name})：请改用 {{{{ov_privacy:...}}}} 引用，勿写真实值")
    if len(body.strip()) < 20:
        errors.append("正文过短，疑似空记忆")
    return fm, errors


def main():
    ap = argparse.ArgumentParser(description="Phase0 决策记忆确定性写入")
    ap.add_argument("md", help="带 frontmatter 的决策记忆 markdown 文件")
    ap.add_argument("--check", action="store_true", help="只校验，不写入")
    ap.add_argument("--dry-run", action="store_true", help="打印 ov 命令，不执行")
    args = ap.parse_args()

    text = Path(args.md).read_text(encoding="utf-8")
    fm, errors = check(text)
    if errors:
        print("校验未通过：", file=sys.stderr)
        for e in errors:
            print("  -", e, file=sys.stderr)
        sys.exit(1)

    did = fm["decision_id"]
    uri = f"{URI_PREFIX}{did}.md"
    print(f"校验通过: decision_id={did} source_repo={fm['source_repo']} commit_sha={fm['commit_sha']}")

    if args.check:
        return
    if args.dry_run:
        print(f"[dry-run] ov write {uri} --from-file {args.md} --wait")
        return

    ov(["write", uri, "--from-file", args.md, "--wait"])
    out = ov(["read", uri])
    if did not in out:
        raise RuntimeError("写后读回校验失败：读回内容不含 decision_id")
    print(f"写入并读回成功: {uri}")


if __name__ == "__main__":
    main()
