# Suzhou Rental H5 Tailwind Theme（记录）
The Suzhou urban rental one-thing H5 project has a custom Tailwind theme in `D:/repository/苏州市区租赁一件事H5/index.html` and `D:/repository/苏州市区租赁一件事H5/tailwind.config.js`, with custom `fontSize` tokens configured in `D:/repository/苏州市区租赁一件事H5/tailwind.config.js`; it includes Material Design 3-style color tokens, typography scales, spacing, and Material Symbols icons.

## Typography
- headline and title fonts use Mulish; body and label fonts use Instrument Sans; mono uses Source Code Pro
- fontSize: headline-lg 22px/30px/700 with letterSpacing -0.2px; headline-md 18px/26px/700, title-lg 20px/28px/700, and title-md 16px/24px/700 with letterSpacing 0px
- fontSize: body-md 14px/20px/400 and body-sm 12px/16px/400 with letterSpacing 0px; label-lg 14px/20px/600, label-sm 12px/16px/500, mono-md 14px/20px/500

## Spacing And Radius
- borderRadius: sm 6px, DEFAULT 10px, md 12px, lg 16px, full 9999px
- spacing: gutter-xs 4px, gutter-sm 8px, page-margin 12px, card-gap 12px, card-padding 16px, section 24px, field-row 54px

## Colors And Icons
- darkMode is 'class'; dark tokens include dark-background and dark-surface #10131B, dark-outline #8B90A0, dark-error #FFB4AB, dark-tertiary #FFB695, dark-inverse-primary #0059C7
- success palette: success #15803D, on-success #FFFFFF, success-container #DCFCE7
- icons are Material Symbols Outlined (arrow_drop_down, image, check_circle with aria-label 已上传, delete) used with text-light-outline / text-light-primary classes
- project: 苏州市区租赁一件事H5


<!-- MEMORY_FIELDS
{
  "category": "rental_h5_tech",
  "name": "h5_tailwind_theme",
  "source_extraction_id": "ab5908eccb2f4cf3b9de6b1b1b058323",
  "version": 2,
  "memory_type": "entities"
}
-->