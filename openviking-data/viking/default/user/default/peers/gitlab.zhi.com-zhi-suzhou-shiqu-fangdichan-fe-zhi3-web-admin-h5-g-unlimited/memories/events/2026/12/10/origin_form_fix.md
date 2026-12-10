# Summary
On 2026-12-10, during the bug7389 masked-phone investigation, `originForm` assignments in agency detail forms were inspected and `toB/agencyRecord/detail.vue` was updated so unchanged backend-masked phone values skip format validation.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Found 2 matches

zhi2-web-admin/src/views/toB/agencyRecord/detail.vue
Line 311:         this.originForm = Object.assign({}, this.form)
Line 341:       this.originForm = Object.assign({}, this.form)
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: <path>D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\company\companyRecordAgency\change\detail.vue</path>
<type>file</type>
<content>
178:         registeredAssets: [{ required: true, message: '注册资本不能为空', trigger: ['blur'] }],
179:         legalPersonName: [{ required: true, message: '法定代表人姓名不能为空', trigger: ['blur'] }],
180:         legalPersonIdType: [{ required: true, message: '法定代表人证件类型不能为空', trigger: ['change'] }],
181:         legalPersonIdNumber: [{ required: true, message: '法定代表人证件号码不能为空', trigger: ['blur'] }],
182:         legalPersonPhone: [
183:           { required: true, message: '法定代表人联系电话不能为空', trigger: ['blur'] },
184:           { validator: this.contactPhoneValidator('legalPersonPhone'), trigger: ['blur'] }
185:         ],
186:         adminName: [{ required: true, message: '管理员姓名不能为空', trigger: ['blur'] }],
187:         adminPhone: [{ required: true, message: '管理员联系电话不能为空', trigger: ['blur'] }],
188:         adminIdType: [{ required: true, message: '管理员证件类型不能为空', trigger: ['change'] }],
189:         adminIdNumber: [{ required: true, message: '管理员证件号码不能为空', trigger: ['blur'] }],
190:         officePhone: [{ validator: this.contactPhoneValidator('officePhone'), trigger: ['blur'] }]
191:       }
192:       if (!this.isLeaseOrgan) {
193:         base.brandId = [{ required: true, message: '请选择加盟品牌', trigger: ['change'] }]
194:         base.businessAddress = [{ required: true, message: '经营地址不能为空', trigger: ['blur'] }]
195:       }
196:       return base
197:     }
198:   },
199:   created() {
200:     if (this.formMode === 'add') {
201:       this.loadSourceRecord()
202:     }
203:   },
204:   methods: {
205:     /**
206:      * 联系电话格式校验：接口原值（含后端脱敏值，如 136****5155）未改动时跳过格式校验，
207:      * 避免脱敏串因含 * 被 contactPhone 正则判失败；其余情况仍按原正则校验。
208:      */
209:     contactPhoneValidator(field) {
210:       return (rule, value, callback) => {
211:         // 与加载时的表单原值（或原备案快照）一致视为未改动，含后端脱敏值，跳过格式校验
212:         if (value === this.originForm[field] || value === this.beforeForm[field]) {
213:           callback()
214:           return
215:         }
216:         if (!value) {
217:           // 空值交给 required 规则处理
218:           callback()
219:           return
220:         }
221:         if (this.patterns.contactPhone.test(value)) {
222:           callback()
223:         } else {
224:           callback(new Error('请输入正确的联系电话'))
225:         }
226:       }
227:     },
228:     validateDetailRequiredParams() {
229:       return this.formMode === 'add'
230:         ? Boolean(this.sourceCompanyRecordId)
231:         : Boolean(this.companyRecordChangeId)
232:     },

(Showing lines 178-232 of 370. Use offset=233 to continue.)
</content>
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\plan\苏州市房地产监测V3\session-66b5b6ed-ae0c-4d55-8c70-19b393204228.md has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\toB\agencyRecord\detail.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\toB\agencyRecord\detail.vue has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Found 3 matches

zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue
Line 212:         if (value === this.originForm[field] || value === this.beforeForm[field]) {
Line 275:         this.originForm = { ...this.form }
Line 308:         this.originForm = { ...this.form }

<!-- MEMORY_FIELDS
{
  "event_name": "origin_form_fix",
  "goal": "Fix masked phone validation",
  "summary": "On 2026-12-10, during the bug7389 masked-phone investigation, `originForm` assignments in agency detail forms were inspected and `toB/agencyRecord/detail.vue` was updated so unchanged backend-masked phone values skip format validation.",
  "ranges": "1-23,25-26,28-29",
  "source_extraction_id": "60492fb5cc534b94abf0868242f9bceb",
  "version": 1,
  "memory_type": "events"
}
-->