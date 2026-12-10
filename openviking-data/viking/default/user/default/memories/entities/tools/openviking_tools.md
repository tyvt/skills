
# OpenViking 工具
OpenViking provides 27 callable tools for memory, resources, access, and privacy management; call them with tool=<name> and arguments=<arguments object>.

## Search and Rules
- find: fast semantic search without conversation context; returns ranked memories, resources, and skills with URI, abstract, and score; context_type="skill" returns skills.
- search: retrieval with optional conversation context and intent analysis; rule_search retrieves currently effective OpenViking Rules for a specific task context.
- grep: regex search in viking:// files with multiple concurrent patterns; glob finds files by glob pattern such as **/*.md or *.py.
- find_mcp_tools and invoke_mcp_tool: discover and call MCP tools.

## Files and Memory
- read: reads one viking:// file via uri or multiple files via uris in one call; download returns a short-lived URL to raw bytes of any file type, including PDF, image, archive, audio, or video.
- list and tree: list a sorted page under a viking:// directory URI or show a visible page of a recursive directory tree.
- remember: submits information for OpenViking long-term memory extraction, including "remember this", preferences, important facts, and decisions.
- write and edit: write text to viking:// files you created (notes, profiles, status) or replace exact strings in existing viking:// files; forget permanently deletes a viking:// URI, is irreversible, and requires user confirmation.

## Access Control and Privacy
- list_users and list_groups: find grantable users in the caller account and return user_id; list group IDs that can be granted resource access.
- get_acl and set_acl: read a shared resource's full ACL (direct, inherited, effective grants) or set it; changes require manage permission.
- privacy_tree: find the current user's saved API keys, tokens, and other private fields.
- privacy_resolve: convert {{ov_privacy:...}} placeholders to the actual API key or token; privacy_upsert saves user-provided credentials such as a GitHub PAT or a skill's api_key.

## Resources, Skills, Watches, and Health
- add_resource: add a resource to OpenViking; it is asynchronous and processed in the background.
- add_skill: create, install, or replace an agent skill.
- list_watches and cancel_watch: list the current user's visible watch tasks (auto-refresh subscriptions) and cancel a watch task by target URI, e.g. [[""] (](viking://resources/volcengine/OpenViking)).
- health: check whether the OpenViking server is healthy.


<!-- MEMORY_FIELDS
{
  "category": "tools",
  "name": "openviking_tools",
  "source_extraction_id": "b31f96809829469695449447ec707b8f",
  "version": 2,
  "resource_refs": [
    {
      "resource_uri": "viking://resources/volcengine/OpenViking",
      "source": "session.commit",
      "created_at": "2026-12-08T02:28:38.550859+00:00",
      "match_text": "[\"\"] ("
    }
  ],
  "memory_type": "entities"
}
-->