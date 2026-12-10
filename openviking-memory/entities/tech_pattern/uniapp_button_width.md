# 摘要
# Uni-app Flex Button Width
In uni-app H5, default `uni-button` auto margins shrink buttons inside a flex-column container instead of stretching them to full width.

## Symptom and Evidence
- On the rental-filing homepage, banner, list, and stats measured 366px wide at x=445, while four card `<uni-button>` elements measured 296px at x=480 with about 35px left/right auto margins.
- Default `uni-button` CSS includes `margin-left:auto`, `margin-right:auto`, `box-sizing:border-box`, `padding-left/right:14px`, and a content-based width.
- Inside a flex-column container, the auto margins cancel stretch alignment, making the buttons about 56px narrower than the container.

## Fix
- Adding `width:100%` (Tailwind `w-full`) to the card buttons makes them 366px with zero margins, matching the banner and the bottom button.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "uniapp_button_width",
  "source_extraction_id": "c104aa9aeb0a4d168cd8c69d03b13cfb",
  "version": 1,
  "memory_type": "entities"
}
-->