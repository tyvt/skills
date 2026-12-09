# story1546 Backend Design Document
The design document records the backend design decisions and adjustment plan for Zentao story1546.

## Structure
- Chapter 9 was appended on 2026-12-09.
- Before the Chapter 9 edit, the document had 175 lines.
- Anchors: section 1 at line 7, section 2 at 14, section 3 at 27 (3.1 at 29, 3.2 at 38, 3.3 at 51, 3.4 at 58), section 4 ER at 62, section 5 at 84, section 6 at 92, and section 8 validation plan at 170.

## Finalized Decisions
- Chapter 9 finalized five decisions: property verification can be staged, C-end interfaces are implemented separately, housing information is backfilled from external interfaces, applicantType is added, and SUFB users are individuals only.
- Seven backend adjustment items with evidence line numbers needed new work: C-end Controller and login, applicantType propagation, verification-info backfill by id, fixed individual-rights-holder branch, and progress-node mapping.
- On 2026-12-09, the user asked for a design document for new and changed interfaces that clearly states purpose, inputs, and outputs; the assistant first read the frontend lease API panorama and backend detail Vo fields.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "design_document",
  "name": "story1546_design_doc",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 1,
  "memory_type": "entities"
}
-->