# 记录 Rescue Work Order Photo Count Fix (Bug 7334)（记录）

---
audit_status: valid
last_checked: 2026-12-10T15:20:54+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# Rescue Work Order Photo Count Fix (Bug 7334)
The Suzhou flood-control C-end H5 rescue work order detail page was fixed on 2026-12-08 so on-site photos showed 1/6 instead of 0/6.

## Root Cause And Fix
- Bug 7334 affected the rescue (求援) work order detail page in `src/pages/detail/index.vue`, where on-site photos displayed "0/6 未上传现场照片" because `rescueRowToRecord` did not refill `values.photos` from the record's `attachUrl`.
- Fix: refill `photos` via `photosFromInspectionUrl(attachUrl)` in `src/stores/flood.ts`; this helper splits the URL by comma, trims and filters blanks, and maps entries to `{ id: 'remote-' + idx, source: '', url, status: 'done' }`.
- The template binds each photo through `resolveAssetUrl(photo.url)` in `SkeletonImage` at `src/pages/detail/index.vue:209` and `:287`.

## Verification
- On 2026-12-08, verified on the 8162 test gateway with the same work order as the bug: QYGD20261207000002 (id=2129891230389207042, carrying `attachUrl`).
- Before fix the page showed "0/6 未上传现场照片"; after fix it showed "现场照片 1/6" and rendered one photo slot.
- Screenshot retained at `C:/Users/Administrator/AppData/Local/Temp/zentao-7334/bug7334-detail-evidence-20261208-0845.png` and presented to the user.
- User confirmed verification ("验证通过") and selected "提交推送+禅道回写附图" (commit push plus ZenTao writeback with the image).

## Placeholder Image Explanation
- The photo slot showed a gray placeholder because local nginx on port 8162 has no `/zhi2-dev/` static-resource reverse proxy, so `/zhi2-dev/...png` returned HTTP 404.
- `resolveAssetUrl` (`src/utils/upload.ts:100`) keeps internal paths root-relative, so the browser requested `http://127.0.0.1:8162/zhi2-dev/...`.
- The ZenTao attachment showed the PC end rendering the same work order's thumbnail, confirming the image resource itself is valid; the 404 was a local environment config gap, not a code bug.

## Delivery (2026-12-08)
- Commit `25ec2dd` "fix(bug7333/bug7334): 汛中巡检表头字段展示 + 救援详情现场照片回填" was created, covering 3 files: `src/pages/detail/index.vue` (42 lines), `src/stores/flood.ts` (26 lines), and `tests/flood-remote.test.ts` (50 lines); 113 insertions and 5 deletions.
- The commit combined the bug7334 photo fix with bug7333 changes (mid-inspection header-field display via `dash`/`yesNo`/`rectifyStateText` and a shared `HEADER_KEYS`); the bug7333 edits were present in the workspace but were not made in this session and were suspected to come from a concurrent session.
- The user confirmed "两组一起提交（推荐）" to commit both bug7333 and bug7334 changes together.
- Pushed to `origin/dev`; the remote SHA was verified as `25ec2ddd0a82e30f1c2c7e3924e340af06678ee2`, with ahead/behind back to 0/0.
- Temporary scripts `.tmp-bug7333-repro.sh` and `.tmp-bug7333-verify.sh` were not staged; verification relied on `dist` rebuilt at 08:42:01, later than source mtimes (08:41:42).
- Pre-checks: this repo has no standalone ESLint (it uses typecheck); `npm run typecheck` reported only pre-existing errors in `src/utils/` and did not block the commit.

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "rescue_photo_fix",
  "source_extraction_id": "847d6f89da6d4fbfbeb06c057164f7c6",
  "version": 2,
  "memory_type": "entities"
}
-->