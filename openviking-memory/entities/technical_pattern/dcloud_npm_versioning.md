# DCloud npm Versioning
This is a reusable pitfall when resolving the latest stable versions of DCloud's uni-app toolchain from npm.

## Version Facts
- The npm `latest` tag for @dcloudio/vite-plugin-uni returns 3.0.0-alpha-3000020210521001, a 2021 alpha, and is not maintained.
- DCloud's real stable releases use date-stamped versions such as 3.0.0-30xxx, so the `latest` tag must not be treated as stable.
- To find the current stable version, inspect the full version list rather than relying on the `latest` tag.

## Compatibility Checks
- Version compatibility depends on DCloud's trio: uni-app, vite-plugin-uni, and vite, together with the matching Vue version.
- The stale 2021 alpha declares peerDependencies on vite ^2.3.0 and @vue/* ^3.1.0-beta.3, which are outdated for current stable releases.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "dcloud_npm_versioning",
  "source_extraction_id": "dfb7d57034304d24adb731b3f72e453e",
  "version": 1,
  "memory_type": "entities"
}
-->