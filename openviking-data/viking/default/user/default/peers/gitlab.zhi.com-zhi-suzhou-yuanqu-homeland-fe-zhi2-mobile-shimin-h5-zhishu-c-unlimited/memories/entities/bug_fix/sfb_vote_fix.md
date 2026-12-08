# SFB Vote Fix
The SFB vote fix covers owner-decision confirmation, face-recognition bypass, and vote-page stack pollution in 2026-12.

## Symptoms
- On 2026-12-01, rechecking confirmed that falling back to location.replace reintroduced the owner-decision confirmation open failure/no-response bug tracked as bug/sfb_vote_open.
- On 2026-12-02, the user reported that clicking owner decision directly showed face-recognition success without displaying the recognition process.
- On 2026-12-02, returning to the homepage, entering another feature, and then going back first returned to the vote page, suggesting residual H5 web-view/bridge state or a persistent face flag.

## Diagnosis And Fix
- The expected restoration was navigation.show instead of location.replace for the owner-decision flow.
- The vote-page exit was changed to reLaunch to clear the stack and residual state.
- Two fix rounds used tags 202612021417 and 202612021517.
- The 2026-12-02 stack fix used submodule commit 8b15d89 and parent commit 35936f4 with a pushed tag.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "bug_fix",
  "name": "sfb_vote_fix",
  "source_extraction_id": "11cd4bcc1a5b4e1d8e8095d6a11e8fba",
  "version": 1,
  "memory_type": "entities"
}
-->