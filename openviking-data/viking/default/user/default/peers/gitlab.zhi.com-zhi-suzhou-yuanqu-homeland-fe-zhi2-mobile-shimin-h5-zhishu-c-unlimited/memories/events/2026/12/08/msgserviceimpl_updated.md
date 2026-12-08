# Summary
On 2026-12-08, MsgServiceImpl.java was updated so page() returns PageResult<AnnouncementVo>, withReadFlag maps SysMsgVo to AnnouncementVo and fills readFlag from MsgReadRecord records, and markRead requires login, deduplicates message IDs, limits them to 200, and creates read records for missing IDs.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: Now I'll replace the rest of `page()` and add the two helper methods:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: The file D:\repository\estate-manage\zhi2-property\zhi2-property-server\src\main\java\com\zhishu\property\msg\service\impl\MsgServiceImpl.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom=D:\repository\家园区一网通办; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-property\zhi2-property-server\src\main\java\com\zhishu\property\msg\service\impl\MsgServiceImpl.java (Lines 69-183 of 276) ===
[Notice: revision=ae835ee18e87222746fbabb4b1d58ca5082c551dade0d4e09e7ffaeb54f22ae7; bytes=12315.]
69 |     @Autowired
70 |     private HouseService houseService;
71 |
72 |     @Autowired
73 |     private ComplexRangeService complexRangeService;
74 |
75 |     @Resource
76 |     private MsgReadRecordMapper msgReadRecordMapper;
77 |
78 |     @Override
79 |     public PageResult<AnnouncementVo> page(Integer pageNum, Integer pageSize, String code, String displayLocation, List<String> msgType, String keyWord, String startTime, String endTime,String isEffective, String msgBizType) {
80 |         //是否登录
81 |         List<Long> deptIds = new ArrayList<>();
82 |         Long userId = null;
83 |         if (SecurityUtils.isLogin()) {
84 |             userId = SecurityUtils.getUserId();
85 |             //查询登录用户所属的小区以及社区街道对应的deptId
86 |             deptIds = listComplexCommunitySubdistrictByUserId(userId);
87 |         }else {
88 |             return new PageResult<>();
89 |         }
90 |         PageResult<SysMsgVo> src;
91 |         //如果code为空，表示首页的公示公告，查询最新的即可
92 |         if (ObjectUtil.isEmpty(code)) {
93 |             src = remoteNoticeService.listLastest(pageNum, pageSize, displayLocation, msgType, deptIds, keyWord, startTime, endTime, msgBizType);
94 |         } else {
95 |             Long deptId = null;
96 |             //小区
97 |             if (MsgDisplayLocation.COMPLEX.equals(displayLocation)) {
98 |                 //如果是小区，查询小区的deptId
99 |                 Complex complex = complexService.getById(Long.valueOf(code));
100 |                 if (ObjectUtil.isNotEmpty(complex)) {
101 |                     deptId = complex.getDeptId();
102 |                 }
103 |             }
104 |             //社区
105 |             if (MsgDisplayLocation.COMMUNITY.equals(displayLocation)) {
106 |                 CommunityVo communityVo = communityService.getByCode(code);
107 |                 if (ObjectUtil.isNotEmpty(communityVo)) {
108 |                     deptId = communityVo.getDeptId();
109 |                 } else {
110 |                     return new PageResult<>();
111 |                 }
112 |             }
113 |             //街道
114 |             if (MsgDisplayLocation.SUBDISTRICT.equals(displayLocation)) {
115 |                 SubdistrictVo subdistrictVo = subdistrictService.getByCode(code);
116 |                 if (ObjectUtil.isEmpty(subdistrictVo)) {
117 |                     return new PageResult<>();
118 |                 }
119 |                 deptId = subdistrictVo.getDeptId();
120 |             }
121 |             if (ObjectUtil.isEmpty(deptId)) {
122 |                 return new PageResult<>();
123 |             }
124 |
125 |             src = remoteNoticeService.list(pageNum, pageSize, displayLocation, msgType, keyWord, deptId, startTime, endTime, isEffective, msgBizType);
126 |         }
127 |         return withReadFlag(src, userId);
128 |     }
129 |
130 |     /**
131 |      * 按当前用户回填公告已读状态：SysMsgVo -> AnnouncementVo，批量查已读记录
132 |      */
133 |     private PageResult<AnnouncementVo> withReadFlag(PageResult<SysMsgVo> src, Long userId) {
134 |         PageResult<AnnouncementVo> result = new PageResult<>();
135 |         if (src == null) {
136 |             return result;
137 |         }
138 |         result.setTotal(src.getTotal());
139 |         List<SysMsgVo> rows = src.getRows();
140 |         if (CollectionUtils.isEmpty(rows)) {
141 |             result.setRows(new ArrayList<>());
142 |             return result;
143 |         }
144 |         List<Long> msgIds = rows.stream().map(SysMsgVo::getMsgId).filter(Objects::nonNull).collect(Collectors.toList());
145 |         Set<Long> readIds = msgIds.isEmpty() ? new java.util.HashSet<>() : msgReadRecordMapper.selectList(
146 |                 new LambdaQueryWrapper<MsgReadRecord>()
147 |                         .eq(MsgReadRecord::getUserId, userId)
148 |                         .in(MsgReadRecord::getMsgId, msgIds))
149 |                 .stream().map(MsgReadRecord::getMsgId).collect(Collectors.toSet());
150 |         List<AnnouncementVo> voRows = new ArrayList<>();
151 |         for (SysMsgVo row : rows) {
152 |             AnnouncementVo vo = new AnnouncementVo();
153 |             BeanUtil.copyProperties(row, vo);
154 |             vo.setReadFlag(readIds.contains(row.getMsgId()) ? 1 : 0);
155 |             voRows.add(vo);
156 |         }
157 |         result.setRows(voRows);
158 |         return result;
159 |     }
160 |
161 |     /**
162 |      * 公告标记已读（当前登录用户，幂等）
163 |      */
164 |     @Override
165 |     public void markRead(List<Long> msgIds) {
166 |         if (!SecurityUtils.isLogin()) {
167 |             throw new ServiceException("请先登录");
168 |         }
169 |         if (CollectionUtils.isEmpty(msgIds)) {
170 |             return;
171 |         }
172 |         Long userId = SecurityUtils.getUserId();
173 |         // 去重 + 限长，避免超大入参
174 |         List<Long> ids = msgIds.stream().filter(Objects::nonNull).distinct().limit(200).collect(Collectors.toList());
175 |         for (Long msgId : ids) {
176 |             Long exist = msgReadRecordMapper.selectCount(new LambdaQueryWrapper<MsgReadRecord>()
177 |                     .eq(MsgReadRecord::getUserId, userId)
178 |                     .eq(MsgReadRecord::getMsgId, msgId));
179 |             if (exist != null && exist > 0) {
180 |                 continue;
181 |             }
182 |             MsgReadRecord record = new MsgReadRecord();
183 |             record.setUserId(userId);
[Notice: 115 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=184; omitted=93; matched=276; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "msgserviceimpl_updated",
  "goal": "Track backend service update",
  "summary": "On 2026-12-08, MsgServiceImpl.java was updated so page() returns PageResult<AnnouncementVo>, withReadFlag maps SysMsgVo to AnnouncementVo and fills readFlag from MsgReadRecord records, and markRead requires login, deduplicates message IDs, limits them to 200, and creates read records for missing IDs.",
  "ranges": "19-20,41-86",
  "source_extraction_id": "2c80def3030d420cab3b71213462fd53",
  "version": 1,
  "memory_type": "events"
}
-->