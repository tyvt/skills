# Currency Formatter（记录）
The 苏住房G frontend has a currency formatter utility used by table formatters to normalize, round, and add thousands separators.

## Formatter Behavior
- `currencyFormatter(value, min = 2, max = min, fallback = value)` removes commas, trims the string, and returns `fallback` for empty values or values that fail `patterns.number`.
- Valid values are normalized by `normalizeDecimalString(valueStr, min, max)`, then split into integer and decimal parts; the integer part receives `addThousandsSeparator`.
- The final value is `${intWithSep}.${decPart}` when a decimal part exists, otherwise `intWithSep`.

## Decimal Normalization
- `normalizeDecimalString(valueStr, min, max)` detects a leading minus sign, strips it before normalization, and defaults an empty integer part to `0`.
- When `max === 0`, it rounds using the first decimal digit and clears the decimal part.
- When `decPart.length > max`, it keeps `max` decimal digits and rounds up via `incrementDecimalString` when the next digit is `5` or greater.

## Exported Table Formatters
- `percentFormatter` returns `cellValue + '%'`.
- `amountFormatter` calls `currencyFormatter(cellValue, 2, 2, '0.00')`.
- `tenThousandFormatter` is documented as a ten-thousand-unit formatter with thousands separators, two decimal places, and blank display for zero.

<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "currency_formatter",
  "source_extraction_id": "0f5bfe1efbfe41539b9732d690e839f1",
  "version": 1,
  "memory_type": "entities"
}
-->