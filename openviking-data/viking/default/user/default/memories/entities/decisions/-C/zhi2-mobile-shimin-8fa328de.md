# 记录 feat: add QR code scanning functionality and update header actions（记录）

---
decision_id: -C/zhi2-mobile-shimin-8fa328de
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 8fa328dedb5b23fba6766652cbc7d1fd64c1b789
created: 2026-08-26
dedup_key: bc5b9c3a9521658b
---

# feat: add QR code scanning functionality and update header actions



- Introduced a new utility for handling QR code scanning, allowing users to scan codes and navigate accordingly.
- Updated the header actions to include a new '扫一扫' option, enhancing user interaction.
- Refactored the onHeaderAction function to trigger the QR code scanner instead of showing a toast message.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->