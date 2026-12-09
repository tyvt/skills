# Summary
On 2026-12-09, after `viewport` was found not to be a standalone agent-browser command, the assistant used `agent-browser set viewport 390 844`; a new index probe was a 390x943 PNG with a different md5 from the earlier PC-width probe, confirming the mobile viewport took effect.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...AGENT_BROWSER_SCREENSHOT_QUALITY JPEG quality 0-100
---viewport help---
Unknown command: viewport

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 设计稿是 iPhone 宽度（390×844），此前 1256px PC 视口对比失真。切 viewport 到 390×844，先截 index 探针验证移动布局是否还原。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
Unknown command: viewport
✓ 租赁备案首页
  http://127.0.0.1:8202/?cb=1652#/pages/leaseContract/index
http://127.0.0.1:8202/?cb=1652#/pages/leaseContract/index
✓ Screenshot saved to C:\Users\ADMINI~1\AppData\Local\Temp\story1546-verify\_probe-mobile-index.png
---probe---
-rwxrwxrwx 1 Administrators None    87271 Dec  9 16:51 C:\Users\ADMINI~1\AppData\Local\Temp\story1546-verify\_probe-mobile-index.png

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: `viewport` 不是独立命令（探针图仍是 87271B，视口未变）。窄查 core 指南里 viewport 的正确调用形式。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
| `references/trust-boundaries.md` | Untrusted content, WebMCP metadata, secrets, `--allowed-domains`, project config trust |
| `references/video-recording.md` | `record start` options, cursor overlay, contact sheets, frame rate |
| `references/profiling.md` | Chrome DevTools tracing and profiling |
| `references/streaming.md` | Live viewport streaming and remote input |
| `references/proxy-support.md` | Proxies and CA certificates |
| `references/webgpu.md` | WebGPU pages on headless, Linux, CI, and Windows |
| `templates/*.sh` | Starter scripts for auth, capture, and form automation |

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
| `references/streaming.md` | Live viewport streaming and remote input |

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: core 指南未含 viewport 细节。`--help` 里有 `viewport <w> <h>, device <name>, geo ...`，看它归属哪个命令。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
63-
64-Find Elements:  agent-browser find <locator> <value> <action> [text]
65-  role, text, label, placeholder, alt, title, testid, first, last, nth
66-
67-Mouse:  agent-browser mouse <action> [args]
68-  move <x> <y>, down [btn], up [btn], wheel <dy> [dx]
69-
70-Browser Settings:  agent-browser set <setting> [value]
71:  viewport <w> <h>, device <name>, geo <lat> <lng>
72-  offline [on|off], headers <json>, credentials <user> <pass>
73-  media [dark|light] [reduced-motion]
74-
75-Network:  agent-browser network <action>

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 命令是 `set viewport <w> <h>`。现在切移动端视口重截 index 探针。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
✓ Done
✓ 租赁备案首页
  http://127.0.0.1:8202/?cb=1653#/pages/leaseContract/index
http://127.0.0.1:8202/?cb=1653#/pages/leaseContract/index
✓ Screenshot saved to C:\Users\ADMINI~1\AppData\Local\Temp\story1546-verify\_probe-mobile-index-1653.png
---probe---
-rwxrwxrwx 1 Administrators None    80884 Dec  9 16:52 C:\Users\ADMINI~1\AppData\Local\Temp\story1546-verify\_probe-mobile-index-1653.png
18b861b44633d60e93ff1ff0f5d9578c  C:\Users\ADMINI~1\AppData\Local\Temp\story1546-verify\_probe-mobile-index-1653.png
44015dc6d327850777d02b6d89664f23  C:\Users\ADMINI~1\AppData\Local\Temp\story1546-verify\index-20261209-164100.png

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 视口已切移动（md5 变化、尺寸应变为 390 宽）。自检探针图，确认移动布局是否还原设计稿。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: <path>C:\Users\Administrator\AppData\Local\Temp\story1546-verify\_probe-mobile-index-1653.png</path>
<type>image</type>
<content>
image/png image, 390x943 px, 80884 bytes
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "browser_viewport_configured",
  "goal": "Configure mobile viewport",
  "summary": "On 2026-12-09, after `viewport` was found not to be a standalone agent-browser command, the assistant used `agent-browser set viewport 390 844`; a new index probe was a 390x943 PNG with a different md5 from the earlier PC-width probe, confirming the mobile viewport took effect.",
  "ranges": "59-86",
  "source_extraction_id": "d32d5f3efade48eb9b3c9677db77754c",
  "version": 1,
  "memory_type": "events"
}
-->