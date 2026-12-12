---
decision_id: -C/zhi2-mobile-shimin-3d4be031-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 3d4be031b8a99b1f3022d5c82715b84e9cfe533d
created: 2026-07-03
dedup_key: config:4fcfb5857e46edae
memory_type: config
---

# feat: Update image proxy URLs and enhance image handling logic



- Changed image proxy URLs in both development and production environment files to use HTTPS for improved security.
- Updated Vite configuration to utilize the new image proxy URL for the '/zs-fym' endpoint.
- Refactored ZsImage component to dynamically resolve image base URLs based on the media path, improving image loading logic.
- Introduced a utility function to determine if a media path is V1, enhancing clarity in image source resolution.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->