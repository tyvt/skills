# Homeland Notice Push Requirement
The homeland notice push requirement defines approval-triggered C-end pushes, notice filtering, and business redirects for 家园区一网通办.

## Push Requirements
- After a backend public-notice form is approved, it triggers a push request to C-end locations: Personal Center > Messages and Community Announcements.
- Approval pushes the announcement to the announcement list and pushes the corresponding business system message to the message list.
- The specific redirect for each business follows the requirement's third section.

## Community Announcement Filtering
- The Community Announcement list supports filtering by business type and announcement date.
- Business types include maintenance funds (budget estimate, budget, and final-account maintenance-fund use announcements), owner-committee election (preparatory-group member confirmation, owner-committee candidate confirmation, and election result), public revenue (leasing application and fund-use application), and other types.
- "Other" covers other vote/publicity types such as adding elevators.

## Business Redirects
- Budget-estimate maintenance-fund use announcements redirect to the corresponding estimate statistics page, which was still in development and tied to story 1402.
- Budget maintenance-fund use announcements redirect to the corresponding budget statistics page, which was still in development and tied to story 1402.
- Owner-committee candidate confirmation requires a new C-end page using backend data from Owner Autonomy > Owner Committee Management > Owner Committee Candidate Management > Owner Committee Candidate Collection Confirmation.
- Owner-committee filing requires a new C-end page using backend data from Owner Autonomy > Owner Committee Management > Owner Committee Filing > Owner Committee Filing.
- Public-revenue leasing applications require a new C-end page using data from Public Revenue > Leasing Application > Asset Leasing Application, Advertisement Space Leasing Application, and Public Venue Leasing Application; other vote announcements redirect to the vote result statistics page under Owner Vote > Ended Votes > Result Statistics.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "requirement",
  "name": "homeland_notice_push",
  "source_extraction_id": "11cd4bcc1a5b4e1d8e8095d6a11e8fba",
  "version": 1,
  "memory_type": "entities"
}
-->