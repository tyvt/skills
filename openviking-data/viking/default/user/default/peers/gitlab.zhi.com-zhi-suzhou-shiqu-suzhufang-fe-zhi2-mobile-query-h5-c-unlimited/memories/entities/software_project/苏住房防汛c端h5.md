# 苏住房防汛C端H5
苏住房防汛C端H5 is a C-end mobile H5 project whose real-interface login enforces a graphical captcha and SMS triple verification.

## Login Flow
- portal/appLogin/captcha returns a uuid plus a 4-digit image; the page fetches it on mount and enforces the graphical captcha.
- Login submits three items in sequence: phone, idNumberSuffix (last digits of the ID number), and an SMS verification code.
- The login is an SMS triple-verification flow; the original headless form flow cannot obtain a token.

## Captcha Notes
- As of 2026-11-24 the graphical captcha is still enforced, with math examples such as 9-0=? (9), 7+6=? (13), and 4+5=? (9).
- Captcha images are often small and blurry, so they must be cropped and enlarged to read them accurately.

## Access Limitation
- The user once provided SMS code 123456 but lacked phone and idNumberSuffix, so the assistant could not log in or pull real data directly.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "software_project",
  "name": "苏住房防汛C端H5",
  "source_extraction_id": "d2235be4d54b425db6f9dfbb8e6474ac",
  "version": 1,
  "memory_type": "entities"
}
-->