# 摘要
# RegisterPageHeader
RegisterPageHeader is the shared component that renders registration top banners in zhi2-web-admin.
## Usage
- It is used by companyRegister.vue, InstitutionRegisterPage.vue, and their two route entries, covering companyRegister, institutionRegister, and leaseInstitutionRegister.
- /unitRegister and /propertyRegister use a "logo + platform name" text header with no image, outside the banner replacement scope.
## Banner Change
- RegisterPageHeader/index.vue changed background from @/assets/images/register-page-banner.svg to @/assets/images/register-page-banner.png, aspect-ratio from 1024 / 128 to 3840 / 322, and background-position from right center to center center; the old SVG remains unreferenced.
- The current register-page-banner.png replaced portal_city_banner.png, is 3840×322, shows a Suzhou city skyline plus platform title, and has the same SHA256 as the source.
- Post-deploy cropping must be checked at 1366-pixel and ultrawide screens; the dev server was not started.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "register_page_header",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->