# zhi2-mobile-shimin-h5-c-unlimited
The zhi2-mobile-shimin-h5-c-unlimited repository is the C-end H5 frontend for the Wuxi SFB project, referenced by a parent repository gitlink as a nested submodule.

## Repository Properties
- GitLab path: `gitlab.zhi.com/zhi-wuxi-shiqu-benefit-fe/zhi2-mobile-shimin-h5-c-unlimited`; current development branch `dev_wuxi-sfb`; submodule commits are pushed to `origin/dev_wuxi-sfb`.
- It is a nested submodule structure: after committing here, the parent repository must promote the gitlink, unlike the non-nested `zhi2-mobile-query-h5-c-unlimited`.
- Production address `https://wygl.wxwgzx.com:8989/szh5/sfb/#/`; the deployment panel had no SFB entry, no SFB container was deployed, and local 809x ports were general portal ports, not this project's page.
- Container H5 navigation should use `window.lightAppJssdk.navigation.show`; this was once the only usage in the repository with no existing reference, and `backToApp` and `faceAuth` usages also existed.

## Related Topics
- Owner-decision vote jump investigation and implementations before 2026-12-01 were recorded in `owner_vote_jump`; the 2026-12-02 transition-page bridge was recorded in `vote_bridge_storage`; external WebView URL decoding checks were recorded in `external_webview_decode`.


<!-- MEMORY_FIELDS
{
  "category": "repo",
  "name": "sfb_c_h5",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 12,
  "memory_type": "entities"
}
-->