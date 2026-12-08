# work_order_api
The work-order API module exposes app and back-office endpoints for property work orders in zhi2-mobile-shimin-h5-b-unlimited.

## Property Endpoints
- `src/api/property.js` exposes work-order API calls including `GET /property/workOrder/app/orders/page`, `POST /property/workOrder/order/{id}/reject`, `/urge`, `/transfer`, `/accept`, `/reply`, `/feedback`, `/complete`, `POST /property/workOrder/knowledge/transferToKB`, `GET /property/workOrder/order/{eventReportId}`, `POST /property/workOrder/app/orders/withdraw`, `POST /property/workOrder/satisfaction/app/evaluate`, `GET /property/workOrder/satisfaction/app/metrics/{workOrderId}`, `POST /property/workOrder/app/orders`, `POST /property/workOrder/order`, `GET /property/workOrder/app/categories`, and `GET /property/workOrder/order/page`.

## Related Calls
- `src/api/home.js:42` also calls `/property/workOrder/order/page`.
- `src/api/knowledge.js:34` calls `/property/workOrder/knowledge/search`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "api_module",
  "name": "work_order_api",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->