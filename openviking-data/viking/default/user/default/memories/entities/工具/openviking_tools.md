# OpenViking Tools
OpenViking exposes 27 callable tools for memory, resource, access, and privacy management, invoked by passing tool=<name> and arguments=<arguments object>.

## Retrieval and Rules
- find: fast semantic retrieval without session context; returns ranked memories, resources, and skills with URI, abstract, and score; context_type="skill" returns skills.
- search: retrieval with optional session context and intent analysis.
- rule_search: retrieve active OpenViking Rules applicable to a concrete task context.
- grep: search content in viking:// files using regex patterns, supporting multiple patterns concurrently; glob finds files by glob pattern such as **/*.md or *.py.
- find_mcp_tools and invoke_mcp_tool: discover and invoke MCP tools.

## Files and Memory
- read: read viking:// files by uri for one file or uris for several in one call; download gets a short-lived URL for the original bytes of any file type including PDF, images, archives, audio, and video.
- list and tree: list one sorted page under a viking:// directory URI or show one visible page from a recursive directory tree.
- remember: submit information for OpenViking long-term memory extraction, used for 'remember this', preferences, important facts, or decisions.
- write and edit: write text to a viking:// file you author (notes, profiles, state) or replace an exact string in an existing viking:// file for targeted changes.
- forget: permanently delete a viking:// URI from OpenViking; irreversible and requires user confirmation before calling.

## Access Control and Privacy
- list_users and list_groups: find users to grant access to in the caller's account, returning user_id, and list group IDs that can be granted resource access.
- get_acl and set_acl: read a shared resource's full ACL (direct, inherited, effective grants) or set it, which requires manage permission before the change.
- privacy_tree: find saved API keys, tokens, and other private fields for the current user.
- privacy_resolve: turn an {{ov_privacy:...}} placeholder into its actual API key or token.
- privacy_upsert: save a credential the user supplies, such as a GitHub PAT or a skill's api_key.

## Resources, Skills, Watches, Health
- add_resource: add a resource to OpenViking; asynchronous, with processing in the background.
- add_skill: create, install, or replace an agent skill in OpenViking.
- list_watches and cancel_watch: list watch tasks (auto-refresh subscriptions) visible to the current user, and cancel a watch task by target URI, e.g. ["](viking://resources/volcengine/OpenViking)".
- health: check whether the OpenViking server is healthy.

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "openviking_tools",
  "source_extraction_id": "8e3c744bdee24c1384c550758973ab7c",
  "version": 1,
  "resource_refs": [
    {
      "resource_uri": "viking://resources/volcengine/OpenViking",
      "source": "session.commit",
      "created_at": "2026-12-08T02:28:38.550859+00:00",
      "match_text": "\""
    }
  ],
  "memory_type": "entities"
}
-->