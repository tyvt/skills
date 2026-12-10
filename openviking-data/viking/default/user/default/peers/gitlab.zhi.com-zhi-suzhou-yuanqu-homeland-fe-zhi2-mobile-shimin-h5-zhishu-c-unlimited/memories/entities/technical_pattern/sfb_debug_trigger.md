# SFB Debug Trigger（记录）
The SFB debug trigger describes the avatar-tap gesture used to open debugging tools and simulate owner-decision jumps.

## Original Implementation
- Commits 5241232 and c8c0688 introduced an avatar-gesture-layer on the "My" page externalWebview; registerAvatarTap opened Eruda after 10 taps within about 1.2 seconds.
- An earlier attempt bound the gesture to the homepage community avatar and added a 3-second window, a "debug n/10" toast, and a direct vote simulation.

## Final Design
- The final solution restored tapCounter.js, debugToggle.js, and the externalWebview gesture layer.
- The incorrect binding on the homepage community avatar was removed.
- The owner-decision mock was moved from usePortal to debugToggle and only runs after 10 taps successfully open Eruda; the 3-second window, toast, and direct vote simulation were revoked.

## Deployment And Test Path
- User feedback on 2026-12-02 said 10 taps on the homepage community avatar in https://wygl.wxwgzx.com:8989/szh5/sfb/ produced no response; suspected causes were a picker overlay and the "My" page avatar not being bound.
- The root cause was that the H5 image @click handler was unreliable and online packages before tag 202612021437 did not include the feature; a fix was made, but a rebuild and deploy were still required.
- Production package aa06655 was unrelated to the owner-decision commits; 5708a9f, baab784, and 52121ca were not deployed, so testing required a package version other than aa06655.
- Test path: deploy 52121ca to wygl.../szh5/sfb, open "My", tap the top-left circular avatar 10 times within about 1.2 seconds, confirm "调试工具已开启" plus Eruda, then simulate the vote jump.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "technical_pattern",
  "name": "sfb_debug_trigger",
  "source_extraction_id": "11cd4bcc1a5b4e1d8e8095d6a11e8fba",
  "version": 1,
  "memory_type": "entities"
}
-->