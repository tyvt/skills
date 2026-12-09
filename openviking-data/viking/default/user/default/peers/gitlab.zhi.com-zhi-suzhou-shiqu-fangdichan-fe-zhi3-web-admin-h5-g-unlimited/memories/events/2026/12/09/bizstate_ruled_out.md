# Summary
During bug 7312 investigation on 2026-12-09, the selectListByFundPlan mapper SQL was reviewed and found to filter the_state='0' on the outer table and fpd.the_state='0' in the NOT IN subquery, but to contain no bizState condition. Therefore the bizState:2 value in the reselect popup request postData is inert, and the bizState-filtering suspect for the total=0 symptom was ruled out, leaving traffic landing on an unfixed backend instance or local data issues as the remaining causes.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏州市房地产监测V3; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏州市房地产检测V3后端仓库\zhi3-prefund\src\main\resources\mapper\capital\regulatorprojectbuild\RegulatorProjectBuildMapper.xml (Lines 160-219 of 265) ===
[Notice: revision=2ae754415eeef33eeda806eb5d577f988ca63b4c6fea812d0128f4be6c9e2f08; bytes=12091.]
160 |         SELECT
161 |         <include refid="Base_Column_List"/>
162 |         FROM t_jg_regulator_project_build
163 |         <where>
164 |             <include refid="Base_Where"/>
165 |         </where>
166 |         ORDER BY TO_NUMBER(REGEXP_SUBSTR(building_no, '[0-9]*[0-9]', 1))
167 |     </select>
168 |
169 |     <select id="selectListByFundPlan" resultMap="RegulatorProjectBuildVoResult">
170 |         SELECT
171 |         <include refid="Base_Column_List"/>
172 |         FROM t_jg_regulator_project_build
173 |         <where>
174 |             the_state = '0'
175 |             <if test="queryDto.regulatorProjectId != null">
176 |                 AND regulator_project_id = #{queryDto.regulatorProjectId}
177 |             </if>
178 |             <if test="queryDto.projectId != null">
179 |                 AND project_id = #{queryDto.projectId}
180 |             </if>
181 |             <if test="queryDto.deliveryType != null and queryDto.deliveryType != ''">
182 |                 AND building_id IN (SELECT building_id FROM DATA_PROPERTY.T_BUILDING WHERE delivery_type = #{queryDto.deliveryType})
183 |             </if>
184 |             <if test="queryDto.fundPlanId != null">
185 |                 AND building_no NOT IN (SELECT fpd.building_no FROM t_jg_fund_plan_detail fpd
186 |                 WHERE fpd.fund_plan_id = #{queryDto.fundPlanId} AND fpd.building_no IS NOT NULL AND fpd.the_state = '0')
187 |             </if>
188 |         </where>
189 |         ORDER BY TO_NUMBER(REGEXP_SUBSTR(building_no, '[0-9]*[0-9]', 1))
190 |     </select>
191 |
192 |     <select id="selectListByFundPlanChange" resultMap="RegulatorProjectBuildVoResult">
193 |         SELECT
194 |         <include refid="Base_Column_List"/>
195 |         FROM t_jg_regulator_project_build
196 |         <where>
197 |             the_state = '0'
198 |             <if test="queryDto.regulatorProjectId != null">
199 |                 AND regulator_project_id = #{queryDto.regulatorProjectId}
200 |             </if>
201 |             <if test="queryDto.projectId != null">
202 |                 AND project_id = #{queryDto.projectId}
203 |             </if>
204 |             <if test="queryDto.deliveryType != null and queryDto.deliveryType != ''">
205 |                 AND building_id IN (SELECT building_id FROM DATA_PROPERTY.T_BUILDING WHERE delivery_type = #{queryDto.deliveryType})
206 |             </if>
207 |             <if test="queryDto.fundPlanChangeId != null">
208 |                 AND building_no NOT IN (SELECT fpcd.building_no FROM t_jg_fund_plan_change_detail fpcd
209 |                 WHERE fpcd.fund_plan_change_id = #{queryDto.fundPlanChangeId} AND fpcd.building_no IS NOT NULL AND fpcd.the_state = '0')
210 |             </if>
211 |         </where>
212 |         ORDER BY TO_NUMBER(REGEXP_SUBSTR(building_no, '[0-9]*[0-9]', 1))
213 |     </select>
214 |
215 |     <select id="selectBuildingByBuildingId" resultMap="RegulatorProjectBuildVoResult">
216 |         SELECT
217 |         <include refid="Base_Column_List"/>
218 |         FROM t_jg_regulator_project_build
219 |         <where>
[Notice: 60 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=220; omitted=46; matched=265; failed=0.]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏州市房地产监测V3; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=976; skippedFiles=975; skipReasons={"excluded":1,"pattern":975}; matchedObserved=1; matchedTotal=1.]
D:\repository\苏州市房地产检测V3后端仓库\zhi3-prefund\src\main\java\com\zhishu\prefund\capital\regulatorprojectbuild\service\impl\RegulatorProjectBuildServiceImpl.java
[Notice: 1 item displayed; complete=true; TruncatedBy: none; nextOffset=1; omitted=0; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Key finding from the mapper: `selectListByFundPlan` (line 169-190) has **no `bizState` filter at all** — it filters `the_state='0'` on the outer table and `fpd.the_state='0'` in the NOT IN subquery (the fix). So `bizState:2` in postData is not consumed here. Let me confirm how the query DTO is built and where traffic actually lands.

<!-- MEMORY_FIELDS
{
  "event_name": "bizstate_ruled_out",
  "goal": "Identify total=0 root cause",
  "summary": "During bug 7312 investigation on 2026-12-09, the selectListByFundPlan mapper SQL was reviewed and found to filter the_state='0' on the outer table and fpd.the_state='0' in the NOT IN subquery, but to contain no bizState condition. Therefore the bizState:2 value in the reselect popup request postData is inert, and the bizState-filtering suspect for the total=0 symptom was ruled out, leaving traffic landing on an unfixed backend instance or local data issues as the remaining causes.",
  "ranges": "42-75",
  "source_extraction_id": "315853c48d4842d8a906f6bf5dff183c",
  "version": 1,
  "memory_type": "events"
}
-->