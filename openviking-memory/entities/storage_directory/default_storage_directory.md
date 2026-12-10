# 摘要
# Default Storage Directory
The [default storage directory](viking://user/default) is a user-centered storage area for persistent context, configuration, and agent-support material.

## Structure
- It has 8 direct entries, all subdirectories, forming one support structure rather than separate projects.
- Its direct subdirectories are [memories](viking://user/default/memories), [peers](viking://user/default/peers), [privacy](viking://user/default/privacy), [resources](viking://user/default/resources), [scratch](viking://user/default/scratch), [sessions](viking://user/default/sessions), [skills](viking://user/default/skills), and [tools](viking://user/default/tools).
- It is most relevant to work involving user memory, session continuity, sensitive configuration, skill registries, and agent tool capabilities.

## Memory And Configuration
- [memories](viking://user/default/memories) is the long-term memory store for the User, organized hierarchically into preferences, entities, and events.
- [peers](viking://user/default/peers) stores long-term memory about stable interaction peers such as visitors, teammates, and external contacts; peer directories are created lazily from session peer_id values.
- [privacy](viking://user/default/privacy) stores user-scoped sensitive configuration snapshots by category and target key, such as skill secrets; concrete subdirectories are created lazily by the privacy config service.
- [sessions](viking://user/default/sessions) stores conversation state, live messages, tool outputs, and session history owned by the current User.

## Workspace And Capabilities
- [resources](viking://user/default/resources) contains one direct Markdown file and no subdirectories: [story1546 handoff hop6 note](viking://user/default/resources/story1546-handoff-hop6-note.md), recorded as draft note only.
- [scratch](viking://user/default/scratch) is an empty temporary workspace with zero direct entries, no files, no subdirectories, and no indexable information.
- [skills](viking://user/default/skills) is a skill registry using the Claude Skills protocol format, with flat storage for callable skill definitions.
- [tools](viking://user/default/tools) covers private agent tool configuration.

## Resource Note Details
- The [story1546 handoff hop6 note](viking://user/default/resources/story1546-handoff-hop6-note.md) is informational rather than operational and has no headings, sections, subsections, procedures, definitions, explanations, functions, parameters, return values, or key concepts.
- It does not resemble a tutorial, reference, guide, or API documentation; its audience, prerequisite knowledge, and use case are not apparent, and useful search terms for [resources](viking://user/default/resources) are draft, note, and only.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "storage_directory",
  "name": "default_storage_directory",
  "source_extraction_id": "a5baded2291f420394799b9cf09380cc",
  "version": 1,
  "resource_refs": [
    {
      "resource_uri": "viking://user/default/resources",
      "source": "session.commit",
      "created_at": "2026-12-10T06:27:28.543025+00:00",
      "match_text": "resources"
    },
    {
      "resource_uri": "viking://user/default/resources/story1546-handoff-hop6-note.md",
      "source": "session.commit",
      "created_at": "2026-12-10T06:27:28.543025+00:00",
      "match_text": "story1546 handoff hop6 note"
    }
  ],
  "memory_type": "entities"
}
-->