# Sufuban Housing Lease Filing Module（记录）
A housing lease filing module added to the Sufuban App to replace the original "Leasing One Thing" (租赁一件事), with form and attachment requirements matching the PC side.

## Sources and Entry
- Based on the "个人住房租赁备案需求说明书" (spec_id 1574) and detailed requirement spec_id 1695; backend implementation is in the Suzhou Real Estate Testing V3 backend repository
- Entry: "房屋租赁一件事" under "办事服务" on the Sufuban App home page, reusing the original icon and name
- Clicking the entry while logged out first runs Sufuban unified identity authentication, then returns to the home page without repeat login; jumps from other modules land consistently

## Filing Home and Roles
- Home shows filing statistics (pending submission, reviewing, filed, rejected counts matching actual "my filings" totals and refreshing live), the my-filings list, and an apply entry; statistic cards are display-only
- Records show house address, status, role marker, submission time, and lease period, sorted by submission time descending
- The apply modal confirms identity as lessor or lessee; role decides which side is prefilled; without a selection "Confirm and Continue" is disabled, and clicking the overlay or backing out creates no record or draft
- Selecting lessor prefills the lessor as property owner for verification with name and ID greyed out; selecting lessee prefills the lessee individual and the property owner comes from verification

## Application Workflow
- Five steps: property verification, house information, lease information, both parties' information, attachment upload and submission
- Property verification requires region, certificate type and number, owner name/ID type/ID number; no match shows a property-not-found prompt; an existing reviewing or filed whole-unit application shows a duplicate-filing prompt
- House information is read-only from verification plus house use (residential/non-residential); lease information includes dates, months, monthly rent, payment method, lease type (whole/shared), rented area not exceeding building area, and remarks
- Lease end date is calculated as start date plus signed months minus one day
- Four required attachment types plus checking the truthfulness commitment and service agreement consent

## Submission and Identity Rules
- Draft save on each step page stores current content and step; the home draft card resumes at that step and overwrites the previous draft
- Successful submission shows "filing application submitted", adds a reviewing record pinned to the top, offers return-home and view-progress buttons, and review takes 1-3 working days
- PC approval management shows submitted data with channel source "租赁一件事" and a new channel filter
- On 2026-12-09 it was confirmed Sufuban has only individual users; both lessor and lessee are individuals, with no enterprises and no unified social credit codes
- "我的备案" (my filings) is queried only by whether the logged-in user submitted the application, not by lessor/lessee role; role is a per-record attribute and one user may submit both roles

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "sufuban_lease_filing",
  "source_extraction_id": "1f35378da407420184b34ed2898eb97b",
  "version": 1,
  "memory_type": "entities"
}
-->