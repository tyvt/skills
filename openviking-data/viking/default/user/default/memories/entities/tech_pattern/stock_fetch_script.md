# Stock Fetch Script
fetch.py is the data acquisition and refresh script for the stock dashboard's static JSON files.

## Environment and Sources
- akshare was installed at version 1.18.74.
- fetch.py was adapted to akshare 1.18.74: after Eastmoney interface connection resets, it uses Sina daily data, Juchao dividends and Tonghuashun annual reports.
- The dividend column-name changes under akshare 1.18.74 were fixed.
- The annual-report finance symbol key matching issue was fixed.
- Printing the ✅ emoji under GBK stdout caused an error, so reruns switched to UTF-8 output encoding.

## Data Refresh Behavior
- fetch.py was rerun to add transaction amount and turnover rate fields.
- nan ratios were normalized to 0.
- Writes use atomic replacement to prevent interruption damage.

## Data File Counts
- data/600900.json contains 5170 K-line records, latest 2026-11-30, 25 dividend records and 26 annual-report records.
- data/003816.json contains 1760 K-line records, latest 2026-11-30, 7 dividend records and 13 annual-report records.


<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "stock_fetch_script",
  "source_extraction_id": "975020aded274617bab1a4ba2af742f9",
  "version": 1,
  "memory_type": "entities"
}
-->