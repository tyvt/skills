# Property Handheld B-end Deploy Environment
Property Handheld B-end is a web project whose test environment is served on port 8182, with build output written directly to its dist_root.

## Environment Config
- Project key: 物业手持B端
- Test environment port: 8182
- Build output dist_root: D:/repository/物业手持B端/dist
- Resolved from the deploy panel via query_env.py in D:\repository\skills

## Deployment Behavior
- Build output goes straight into the dist_root served by port 8182
- New UI is live immediately after a successful build, without a separate deploy step
- On 2026-12-04 the login-button change passed lint and build (build exit 0, about 27 seconds), confirming the build-to-live path

## Source
- Recorded 2026-12-04 from peer gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited

<!-- MEMORY_FIELDS
{
  "category": "deployment",
  "name": "property_handheld_deploy",
  "source_extraction_id": "4e040294998443e5b6498312198cfb2b",
  "version": 1,
  "memory_type": "entities"
}
-->