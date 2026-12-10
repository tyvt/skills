# Lease Scroll Lock Fix（记录）
Task on 2026-12-10 to prevent background scrolling while lease H5 popups were open.

## Changes
- `@touchmove.stop.prevent` and `@wheel.stop.prevent` were added globally to six masks under `src/pages/leaseContract`: `index.vue:152`, `propertyVerify.vue:114`, `stepAnnex.vue:239`, `stepHouseInfo.vue:170`, `stepLeaser.vue:165`, and `stepTenantry.vue:143`; interface and identity logic were not changed.
- Changing only the hash `?t=` did not refresh the SPA; the old build kept the popup open and blocked clicks, so a cache-buster before the hash was required, for example `?cb=202612103900#/pages/leaseContract/index`.
- On 2026-12-10, `npm run build` passed with exit code 0.

## Verification And Cleanup
- With the popup open, real-device `wheel` and `touchmove` had `defaultPrevented=true`; a real wheel kept `scrollY` at 100, and after closing the popup scrolling recovered from 100 to 350.
- The saved and displayed screenshot was confirmed by the user as "验证通过".
- Screenshot `C:\Users\Administrator\AppData\Local\Temp\lease-scrollfix-final-20261210-164029.png` was used, then deleted with `lease-scrollfix-modal-open-20261210-162958.png` and the `lease-scrollfix-task-state` directory; deletion was rechecked.

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "task",
  "name": "scroll_lock_fix",
  "source_extraction_id": "dbad286e927a401f94d965095af406fe",
  "version": 1,
  "memory_type": "entities"
}
-->