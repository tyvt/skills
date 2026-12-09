# config/buy_amount.py
config/buy_amount.py defines default and per-index buy amount settings for the fund repository.

## Defaults
- `BUY_AMOUNT_DEFAULT` is set with `_env_float("BUY_AMOUNT_DEFAULT", 50)`.
- `BUY_AMOUNT_BASE_BY_CODE` uses `_env_float` with per-code environment variables for NDX, SPX, 399006, 000688, H30269, 000922, and 930955.
- Configured environment variables are `NDX_BUY_AMOUNT`, `SPX_BUY_AMOUNT`, `399006_BUY_AMOUNT`, `000688_BUY_AMOUNT`, `H30269_BUY_AMOUNT`, `000922_BUY_AMOUNT`, and `930955_BUY_AMOUNT`.
- Each per-code setting falls back to `BUY_AMOUNT_DEFAULT` when its environment variable is unset.

## Lookup
- One lookup uses `BUY_AMOUNT_BASE_BY_CODE.get(index_code, BUY_AMOUNT_DEFAULT)`.
- Another lookup uses `BUY_AMOUNT_BASE_BY_CODE.get(code, BUY_AMOUNT_DEFAULT)`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "config_buy_amount",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->