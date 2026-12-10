# 摘要
# story1546 Backend Design Document
The design document records backend design decisions and adjustment plan for Zentao story1546.
## Structure
- The document includes Chapter 9.
- Anchors: section 1 at line 7, section 2 at 14, section 3 at 27 (3.1 at 29, 3.2 at 38, 3.3 at 51, 3.4 at 58), section 4 ER at 62, section 5 at 84, section 6 at 92, and section 8 validation plan at 170.
## Finalized Decisions
- Chapter 9 finalized five decisions: property verification can be staged, C-end interfaces are implemented separately, housing information is backfilled from external interfaces, applicantType is added, and SUFB users are individuals only.
- Seven backend adjustment items with evidence line numbers needed new work: C-end Controller and login, applicantType propagation, verification-info backfill by id, fixed individual-rights-holder branch, and progress-node mapping.
## Purpose
- The document covers new and changed interfaces and clearly states purpose, inputs, and outputs.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "design_document",
  "name": "story1546_design_doc",
  "source_extraction_id": "a8c29f1ae6ce4b0ca5eb7784d827236a",
  "version": 1,
  "memory_type": "entities"
}
-->