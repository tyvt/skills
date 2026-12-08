# Summary
On 2026-12-08, tests/e2e/monthly-report-3098.spec.ts was updated with checks for home navigation to 物业管理信息月报, list-to-detail navigation to 物业管理信息月报详情, draft save success, next/previous section switching, submit success, missing-required dialog, and API-failure toast.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房防汛C端; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏住房防汛C端\tests\e2e\monthly-report-3098.spec.ts (Lines 90-172 of 172) ===
[Notice: revision=495964e45d5143614bb25b93acdc68dd22cfbfb7fb00bcaba4027a2eed54b30d; bytes=7464.]
90 |     await nav(page, '#/pages/housing/index')
91 |     const entry = page.getByText('物业管理信息月报表', { exact: true })
92 |     await expect(entry).toBeVisible({ timeout: 20_000 })
93 |     await entry.click()
94 |     await page.waitForFunction(() => location.hash.includes('monthly-report/index'), { timeout: 15_000 })
95 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报')
96 |   })
97 |
98 |   test('列表 → 详情：点击月报卡片进入详情', async ({ page }) => {
99 |     await mockApis(page)
100 |     await nav(page, '#/pages/monthly-report/index')
101 |     await expect(page.getByText('【物业管理信息月报】-【11月】')).toBeVisible({ timeout: 20_000 })
102 |     await page.getByText('【物业管理信息月报】-【11月】').click()
103 |     await page.waitForFunction(() => location.hash.includes('monthly-report/detail'), { timeout: 15_000 })
104 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报详情')
105 |     await expect(page.getByText('姑苏区', { exact: true })).toBeVisible()
106 |   })
107 |
108 |   test('填报暂存：点击「暂存」提示暂存成功', async ({ page }) => {
109 |     await mockApis(page)
110 |     await nav(page, `#/pages/monthly-report/form?id=${LIST_ROW.id}`)
111 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报填报', { timeout: 20_000 })
112 |     await page.getByText('暂存', { exact: true }).click()
113 |     await expect(page.getByText('暂存成功', { exact: true })).toBeVisible({ timeout: 10_000 })
114 |   })
115 |
116 |   test('下一项：切换填报小节', async ({ page }) => {
117 |     await mockApis(page, { twoSections: true })
118 |     await nav(page, `#/pages/monthly-report/form?id=${LIST_ROW.id}`)
119 |     await expect(page.locator('.mr-section-title')).toContainText('01 物业基本情况', { timeout: 20_000 })
120 |     await page.getByText('下一项', { exact: true }).click()
121 |     await expect(page.locator('.mr-section-title')).toContainText('02 人员情况')
122 |     await expect(page.getByText('上一项', { exact: true })).toBeVisible()
123 |   })
124 |
125 |   test('提交：必填齐全后提交成功', async ({ page }) => {
126 |     // 单小节：form.vue:212 提交按钮仅在最后一节（sectionIndex === sections.length-1）渲染
127 |     await mockApis(page, { filled: true, twoSections: false })
128 |     await nav(page, `#/pages/monthly-report/form?id=${LIST_ROW.id}`)
129 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报填报', { timeout: 20_000 })
130 |     await page.getByText('提交', { exact: true }).click()
131 |     await expect(page.getByText('提交成功', { exact: true })).toBeVisible({ timeout: 10_000 })
132 |   })
133 |
134 |   test('失败提示：必填缺失弹窗 + 接口失败 toast', async ({ page }) => {
135 |     await mockApis(page, { filled: true, twoSections: false })
136 |     await nav(page, `#/pages/monthly-report/form?id=${LIST_ROW.id}`)
137 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报填报', { timeout: 20_000 })
138 |
139 |     // 必填缺失：改写 detail 为空值后重新加载
140 |     await page.unroute('**/property/monthlyReport/detail**')
141 |     await page.route('**/property/monthlyReport/detail**', (route) =>
142 |       route.fulfill({
143 |         status: 200,
144 |         contentType: 'application/json',
145 |         body: JSON.stringify({ code: 200, data: detailBody({ filled: false, twoSections: false }) }),
146 |       }),
147 |     )
148 |     await page.reload()
149 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报填报', { timeout: 20_000 })
150 |     await page.getByText('提交', { exact: true }).click()
151 |     await expect(page.getByText('请完善必填项', { exact: true })).toBeVisible({ timeout: 10_000 })
152 |
153 |     // 接口失败：必填齐全但 save 返回业务错误
154 |     await page.getByRole('button', { name: '确定' }).click().catch(() => {})
155 |     await page.unroute('**/property/monthlyReport/save**')
156 |     await page.route('**/property/monthlyReport/save**', (route) =>
157 |       route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify({ code: 500, msg: '模拟保存失败' }) }),
158 |     )
159 |     await page.unroute('**/property/monthlyReport/detail**')
160 |     await page.route('**/property/monthlyReport/detail**', (route) =>
161 |       route.fulfill({
162 |         status: 200,
163 |         contentType: 'application/json',
164 |         body: JSON.stringify({ code: 200, data: detailBody({ filled: true, twoSections: false }) }),
165 |       }),
166 |     )
167 |     await page.reload()
168 |     await expect(page.locator('.mr-header-title')).toHaveText('物业管理信息月报填报', { timeout: 20_000 })
169 |     await page.getByText('提交', { exact: true }).click()
170 |     await expect(page.getByText('提交失败', { exact: true })).toBeVisible({ timeout: 10_000 })
171 |   })
172 | })
[Notice: 83 items displayed; complete=true; TruncatedBy: none; nextOffset=173; omitted=0; matched=172; failed=0.]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\tests\e2e\monthly-report-3098.spec.ts has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "report_e2e_added",
  "goal": "Add monthly report coverage",
  "summary": "On 2026-12-08, tests/e2e/monthly-report-3098.spec.ts was updated with checks for home navigation to 物业管理信息月报, list-to-detail navigation to 物业管理信息月报详情, draft save success, next/previous section switching, submit success, missing-required dialog, and API-failure toast.",
  "ranges": "8-51",
  "source_extraction_id": "427a3e60bdb446b4941fb921f6924f49",
  "version": 1,
  "memory_type": "events"
}
-->