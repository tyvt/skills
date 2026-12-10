# Stock Report Links（记录）
The stock dashboard report tables localize Juchao (巨潮) financial reports by linking dates to local PDF files.

## Localization Behavior
- The 2026-11-30 goal included localizing all Juchao (巨潮) financial reports so clicking a date opens a local PDF.
- Report date links use target=_blank.
- Both pages were verified in-browser with report dates opening local PDFs.

## Verified Link Counts
- 003816.html showed a 财报原文 table with 48 clickable blue date links.
- 600900.html showed 142 report links with target=_blank.
- 600900's first report link was 2026-10-31 -> reports/600900/1225648852.pdf.
- 600900's last report link was 2004-03-31 -> reports/600900/13856145.pdf.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "stock_report_links",
  "source_extraction_id": "975020aded274617bab1a4ba2af742f9",
  "version": 1,
  "memory_type": "entities"
}
-->