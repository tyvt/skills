# GitLab labels for Matt Pocock skills init

Create **exactly these ten** labels on the target project (names are case-sensitive).

## Triage (5) — default deck vocabulary

| Name | Suggested color | Description (optional) |
|------|-----------------|-------------------------|
| `needs-triage` | `#d9534f` | Maintainer needs to evaluate this issue |
| `needs-info` | `#f0ad4e` | Waiting on reporter for more information |
| `ready-for-agent` | `#5cb85c` | Fully specified, ready for an AFK agent |
| `ready-for-human` | `#5bc0de` | Requires human implementation |
| `wontfix` | `#7f8c8d` | Will not be actioned |

`docs/agents/triage-labels.md` should map the five canonical roles 1:1 to these strings unless setup chose custom names.

## Wayfinder (5)

| Name | Suggested color | Notes |
|------|-----------------|--------|
| `wayfinder:map` | `#6699cc` | Wayfinding map issue |
| `wayfinder:research` | `#6699cc` | |
| `wayfinder:prototype` | `#6699cc` | |
| `wayfinder:grilling` | `#6699cc` | |
| `wayfinder:task` | `#6699cc` | |

A single neutral color (e.g. `#6699cc`) for all wayfinder labels is acceptable when descriptions are omitted; triage colors above are optional but match common deck examples.

## glab examples (one label)

```text
glab label create --name needs-triage --color "#d9534f" --description "Maintainer needs to evaluate this issue"
glab label create --name wayfinder:map --color '#6699cc'
```

Always include `#` in `--color`.
