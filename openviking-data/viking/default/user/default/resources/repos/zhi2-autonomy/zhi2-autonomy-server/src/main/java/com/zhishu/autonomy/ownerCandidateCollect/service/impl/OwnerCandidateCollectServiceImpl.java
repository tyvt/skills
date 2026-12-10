package com.zhishu.autonomy.ownerCandidateCollect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.publicity.constant.PublicityConclusion;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyVo;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
import com.zhishu.autonomy.ownerCandidateCollect.constant.CollectBusinessTypeConstant;
import com.zhishu.autonomy.ownerCandidateCollect.domain.*;
import com.zhishu.autonomy.ownerCandidateCollect.mapper.OwnerCandidateCollectMapper;
import com.zhishu.autonomy.ownerCandidateCollect.service.OwnerCandidateCollectService;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmQueryDto;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmVo;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.preparatoryApply.constant.ProcessStateConstant;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApplyDto;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.regulation.constant.RegulationTypeConstant;
import com.zhishu.autonomy.regulation.constant.VersionTypeConstant;
import com.zhishu.autonomy.regulation.domain.RegulationQueryDto;
import com.zhishu.autonomy.regulation.domain.RegulationVo;
import com.zhishu.autonomy.regulation.service.RegulationService;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.system.api.msg.RemoteNoticeService;
import com.zhishu.system.api.msg.constant.PublishState;
import com.zhishu.system.api.msg.domain.SysMsgDto;
import com.zhishu.utils.code.CodeUtil;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 业主候选人征集Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-21
 */
@Service
public class OwnerCandidateCollectServiceImpl extends ServiceImpl<OwnerCandidateCollectMapper, OwnerCandidateCollect> implements OwnerCandidateCollectService {

    @Autowired
    private OwnerCandidateApplyService candidateApplyService;

    @Autowired
    private PreparatoryApplyService preparatoryApplyService;

    @Autowired
    private RegulationService regulationService;

    @Autowired
    private OwnerCandidateConfirmService ownerCandidateConfirmService;

    @Autowired
    private RemoteComplexService remoteComplexService;

    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    private RemoteNoticeService remoteNoticeService;

    @Autowired
    private HttpServletRequest httpServletRequest;


    @Autowired
    private RedisTemplate redisTemplate;

    private static LambdaQueryWrapper<OwnerCandidateCollect> createWrapper(OwnerCandidateCollectQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPreparatoryApplyId()), OwnerCandidateCollect::getPreparatoryApplyId, queryDto.getPreparatoryApplyId())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), OwnerCandidateCollect::getComplexId, queryDto.getComplexId())
                .like(StringUtils.isNotBlank(queryDto.getCandidateCollectCode()), OwnerCandidateCollect::getCandidateCollectCode, queryDto.getCandidateCollectCode())
                .like(StringUtils.isNotBlank(queryDto.getComplexName()), OwnerCandidateCollect::getComplexName, queryDto.getComplexName())
                .like(StringUtils.isNotBlank(queryDto.getTitle()), OwnerCandidateCollect::getTitle, queryDto.getTitle())
                .eq(StringUtils.isNotBlank(queryDto.getRegionCode()), OwnerCandidateCollect::getRegionCode, queryDto.getRegionCode())
                .eq(StrUtil.isNotBlank(queryDto.getBusinessType()), OwnerCandidateCollect::getBusinessType, queryDto.getBusinessType())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), OwnerCandidateCollect::getBizState, queryDto.getBizState())
                .and(StringUtils.isNotBlank(queryDto.getKeyWord()), wrapper -> wrapper
                        .like(OwnerCandidateCollect::getComplexName, queryDto.getKeyWord())
                        .or()
                        .like(OwnerCandidateCollect::getTitle, queryDto.getKeyWord())
                        .or()
                        .like(OwnerCandidateCollect::getCandidateCollectCode, queryDto.getKeyWord()));
        return queryWrapper;
    }

    /**
     * 查询业主候选人征集列表
     *
     * @param queryDto 业主候选人征集
     * @return 业主候选人征集列表
     */
    @Override
    public List<OwnerCandidateCollectVo> list(OwnerCandidateCollectQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = createWrapper(queryDto);
        List<OwnerCandidateCollect> list = list(queryWrapper);
        return list.stream().map(this::ownerCandidateCollect2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询业主候选人征集列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主候选人征集
     * @return 业主候选人征集列表
     */
    @Override
    @DataScope
    public IPage<OwnerCandidateCollectListVo> page(Integer pageNum, Integer pageSize, OwnerCandidateCollectQueryDto queryDto) {
        Page<OwnerCandidateCollect> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = createWrapper(queryDto);
        queryWrapper.orderByDesc(OwnerCandidateCollect::getEndDate);
        page = page(page, queryWrapper);
        List<Long> collectIds = page.getRecords().stream().map(OwnerCandidateCollect::getCandidateCollectId).collect(Collectors.toList());
        Map<Long, List<OwnerCandidateApplyVo>> applyMap = new HashMap<>();
        if (CollUtil.isNotEmpty(collectIds)) {
            List<OwnerCandidateApplyVo> applyVos = candidateApplyService.listByCollectIds(collectIds);
            applyMap = applyVos.stream().collect(Collectors.groupingBy(OwnerCandidateApplyVo::getCandidateCollectId));
        }
        Map<Long, List<OwnerCandidateApplyVo>> finalApplyMap = applyMap;
        return page.convert(p -> {
            OwnerCandidateCollectListVo listVo = BeanUtil.copyProperties(p, OwnerCandidateCollectListVo.class);
            if (finalApplyMap.containsKey(p.getCandidateCollectId())) {
                listVo.setApplyUserCount(finalApplyMap.get(p.getCandidateCollectId()).size());
            } else {
                listVo.setApplyUserCount(0);
            }
            return listVo;
        });
    }

    @Override
    @DataScope
    public IPage<OwnerCandidateCollectListVo> pageFinished(Integer pageNum, Integer pageSize, OwnerCandidateCollectQueryDto queryDto) {
        Page<OwnerCandidateCollect> page = new Page<>(pageNum, pageSize);
        queryDto.setBizState(FlowableConstants.BizState.FINISHED);
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = createWrapper(queryDto);
        queryWrapper.lt(OwnerCandidateCollect::getEndDate, DateUtils.getStartOfDay(new Date()));
        queryWrapper.orderByDesc(OwnerCandidateCollect::getEndDate);
        page = page(page, queryWrapper);
        List<Long> collectIds = page.getRecords().stream().map(OwnerCandidateCollect::getCandidateCollectId).collect(Collectors.toList());
        Map<Long, List<OwnerCandidateApplyVo>> applyMap = new HashMap<>();
        if (CollUtil.isNotEmpty(collectIds)) {
            List<OwnerCandidateApplyVo> applyVos = candidateApplyService.listByCollectIds(collectIds);
            applyMap = applyVos.stream().collect(Collectors.groupingBy(OwnerCandidateApplyVo::getCandidateCollectId));
        }
        Map<Long, List<OwnerCandidateApplyVo>> finalApplyMap = applyMap;
        return page.convert(p -> {
            OwnerCandidateCollectListVo listVo = BeanUtil.copyProperties(p, OwnerCandidateCollectListVo.class);
            if (finalApplyMap.containsKey(p.getCandidateCollectId())) {
                listVo.setApplyUserCount(finalApplyMap.get(p.getCandidateCollectId()).size());
            } else {
                listVo.setApplyUserCount(0);
            }
            return listVo;
        });
    }

    /**
     * 获取业主候选人征集详细信息
     *
     * @param candidateCollectId 主键
     * @return 业主候选人征集详细信息
     */
    @Override
    public OwnerCandidateCollectVo getByCandidateCollectId(Long candidateCollectId) {
        if (candidateCollectId == null) {
            return new OwnerCandidateCollectVo();
        }
        OwnerCandidateCollect ownerCandidateCollect = baseMapper.selectById(candidateCollectId);
        return ownerCandidateCollect2Vo(ownerCandidateCollect);
    }

    /**
     * 获取业主候选人征集详细信息
     *
     * @param msgId 主键
     * @return 业主候选人征集详细信息
     */
    @Override
    public OwnerCandidateCollectVo getByMsgId(Long msgId) {
        if (msgId == null) {
            return null;
        }
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCandidateCollect::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(OwnerCandidateCollect::getMsgId, msgId);
        OwnerCandidateCollect ownerCandidateCollect = getOne(queryWrapper);
        return ownerCandidateCollect2Vo(ownerCandidateCollect);
    }

    @Override
    public OwnerCandidateCollectVo getLatestByPreparatoryApplyId(Long preparatoryApplyId, String businessType) {
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCandidateCollect::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(OwnerCandidateCollect::getPreparatoryApplyId, preparatoryApplyId)
                .eq(OwnerCandidateCollect::getBusinessType, businessType);
        List<OwnerCandidateCollect> ownerCandidateCollects = list(queryWrapper);
        OwnerCandidateCollect latest = ownerCandidateCollects.stream().max(Comparator.comparing(OwnerCandidateCollect::getEndDate)).orElse(null);
        if (ObjectUtils.isNotNull(latest)) {
            return BeanUtil.copyProperties(latest, OwnerCandidateCollectVo.class);
        }
        return null;
    }

    /**
     * 新增业主候选人征集
     *
     * @param ownerCandidateCollectDto 业主候选人征集
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(OwnerCandidateCollectDto ownerCandidateCollectDto) {
        PreparatoryApplyDto preparatoryApply = preparatoryApplyService.getByPreparatoryApplyId(ownerCandidateCollectDto.getPreparatoryApplyId());
        if (null == preparatoryApply) {
            throw new ServiceException("筹建申请不存在");
        }
        if (!ProcessStateConstant.IN_PROCESS.equals(preparatoryApply.getProcessState())) {
            throw new ServiceException("当前筹建申请不是进行中状态");
        }
        LambdaQueryWrapper<OwnerCandidateCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCandidateCollect::getBusinessType, ownerCandidateCollectDto.getBusinessType())
                .eq(OwnerCandidateCollect::getPreparatoryApplyId, ownerCandidateCollectDto.getPreparatoryApplyId());
        List<OwnerCandidateCollect> exists = list(queryWrapper);
        exists = exists.stream().filter(c -> null != c.getEndDate()).filter(c -> DateUtils.getEndOfDay(c.getEndDate()).after(new Date())).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(exists)) {
            throw new ServiceException("已存在未完成征集单");
        }

        OwnerCandidateConfirmQueryDto confirmQueryDto = new OwnerCandidateConfirmQueryDto();
        confirmQueryDto.setPreparatoryApplyId(ownerCandidateCollectDto.getPreparatoryApplyId());
        confirmQueryDto.setBusinessType(ownerCandidateCollectDto.getBusinessType());
        confirmQueryDto.setBizState(FlowableConstants.BizState.FINISHED);
        confirmQueryDto.setPublicityConclusion(PublicityConclusion.PASS);
        List<OwnerCandidateConfirmVo> confirmVos = ownerCandidateConfirmService.list(confirmQueryDto);
        if (CollectionUtils.isNotEmpty(confirmVos)) {
            throw new ServiceException("筹建申请存在已生效的征集确认单！");
        }
        /*
        if (CollectBusinessTypeConstant.COMMITTEE.equals(ownerCandidateCollectDto.getBusinessType())) {
            RegulationQueryDto regulationQueryDto = new RegulationQueryDto();
            regulationQueryDto.setRelBusinessId(preparatoryApply.getPreparatoryApplyId());
            regulationQueryDto.setVersionType(VersionTypeConstant.FORMAL.getValue());
            regulationQueryDto.setBizState(FlowableConstants.BizState.FINISHED);
            List<RegulationVo> regulationVos = regulationService.list(regulationQueryDto);
            List<RegulationVo> manageRegulationVos = regulationVos.stream().filter(c ->
                    RegulationTypeConstant.MANAGE_REGULATION.getValue().equals(c.getRegulationType())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(manageRegulationVos)) {
                throw new ServiceException("筹建申请未完成管理规约备案");
            }
            List<RegulationVo> procedureRegulationVos = regulationVos.stream().filter(c ->
                    RegulationTypeConstant.PROCEDURE_REGULATION.getValue().equals(c.getRegulationType())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(procedureRegulationVos)) {
                throw new ServiceException("筹建申请未完成议事规则备案");
            }
            //默认苏住房
            String plat = getPlat();
            if (!plat.equals("taizhou.taixing.wuguan")) {
                List<RegulationVo> workRegulationVos = regulationVos.stream().filter(c ->
                        RegulationTypeConstant.WORK_REGULATION.getValue().equals(c.getRegulationType())).collect(Collectors.toList());
                if (CollectionUtils.isEmpty(workRegulationVos)) {
                    throw new ServiceException("筹建申请未完成工作规则备案");
                }
            }
        }
        */
        OwnerCandidateCollect ownerCandidateCollect = BeanUtil.copyProperties(ownerCandidateCollectDto, OwnerCandidateCollect.class);
        ownerCandidateCollect.setPreparatoryApplyCode(preparatoryApply.getPreparatoryApplyCode());
        String prefix = CollectBusinessTypeConstant.COMMITTEE.equals(ownerCandidateCollectDto.getBusinessType())? "YWZJ" : "CBZJ";
        String code = CodeUtil.generate(prefix, "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<OwnerCandidateCollect> wrapper = new QueryWrapper<>();
            wrapper.like("candidate_collect_code", key + "%").select("max(candidate_collect_code) as candidate_collect_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("candidate_collect_code") != null) {
                return String.valueOf(map.get("candidate_collect_code"));
            }
            return null;
        });
        ownerCandidateCollect.setCandidateCollectCode(code);
        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCandidateCollectDto.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("物业管理区域不存在");
        }
        ComplexDto complex = complexResult.getData();
        ownerCandidateCollect.setDeptId(complex.getDeptId());
        ownerCandidateCollect.setRegionCode(complex.getRegion());
        save(ownerCandidateCollect);
        return ownerCandidateCollect.getCandidateCollectId();
    }

    /**
     * 修改业主候选人征集
     *
     * @param ownerCandidateCollectDto 业主候选人征集
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean update(OwnerCandidateCollectDto ownerCandidateCollectDto) {
        if (null == ownerCandidateCollectDto.getStartDate() || null == ownerCandidateCollectDto.getEndDate()) {
            throw new ServiceException("起止日期不能为空");
        }
        PreparatoryApplyDto preparatoryApply = preparatoryApplyService.getByPreparatoryApplyId(ownerCandidateCollectDto.getPreparatoryApplyId());
        if (null == preparatoryApply) {
            throw new ServiceException("筹建申请不存在");
        }
        OwnerCandidateCollect ownerCandidateCollect = BeanUtil.copyProperties(ownerCandidateCollectDto, OwnerCandidateCollect.class);
        ownerCandidateCollect.setPreparatoryApplyCode(preparatoryApply.getPreparatoryApplyCode());

        OwnerCandidateCollect collect = getById(ownerCandidateCollectDto.getCandidateCollectId());
        Boolean isComplexIdChange = !collect.getComplexId().equals(ownerCandidateCollectDto.getComplexId());
        if (isComplexIdChange) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCandidateCollectDto.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            ComplexDto complex = complexResult.getData();
            ownerCandidateCollect.setDeptId(complex.getDeptId());
            ownerCandidateCollect.setRegionCode(complex.getRegion());
        }

        return updateById(ownerCandidateCollect);
    }

    /**
     * 删除业主候选人征集
     *
     * @param candidateCollectIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean deleteByIds(List<Long> candidateCollectIds) {
        return removeBatchByIds(candidateCollectIds);
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        OwnerCandidateCollect collect = getById(dto.getId());
        if (null == collect) {
            throw new ServiceException("未查询到征集信息");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(collect.getBizState())) {
            throw new ServiceException("申请已经提交");
        }
        if (null == collect.getStartDate() || null == collect.getEndDate()) {
            throw new ServiceException("起止日期不能为空");
        }

        dto.setDeptId(collect.getDeptId());

        String submitTittle = "标题：" + collect.getTitle();
        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitResult = remoteFlowDefinitionService.startProcessInstance(dto,
                SecurityConstants.FROM_SOURCE);
        SubmitInfoVo submitInfoVo = submitResult.getCheckedData();

        if (submitInfoVo.getEndTime() != null) {
            finish(collect);
        } else {
            // 中间节点审批通过，只做状态修改
            collect.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            collect.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            collect.setUpdateTime(new Date());
            collect.setUpdateUser(SecurityUtils.getUserLoginInfo().getUserName());
            updateById(collect);
        }
    }

    /**
     * 审批项目
     *
     * @param dto 项目信息对象
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void approval(ApprovalInfoDto dto) {
        OwnerCandidateCollect collect = getById(dto.getDataId());
        if (null == collect) {
            throw new ServiceException("未查询到征集信息");
        }
        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finish(collect);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<OwnerCandidateCollect> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(OwnerCandidateCollect::getCandidateCollectId, collect.getCandidateCollectId())
                        .set(OwnerCandidateCollect::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(OwnerCandidateCollect::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<OwnerCandidateCollect> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(OwnerCandidateCollect::getCandidateCollectId, collect.getCandidateCollectId())
                    .set(OwnerCandidateCollect::getBizState, approvalInfoVo.getBizState())
                    .set(OwnerCandidateCollect::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    private void finish(OwnerCandidateCollect collect) {
        SysMsgDto msg = new SysMsgDto();
        msg.setMsgType("4");
        msg.setDisplayLocation("1");
        msg.setMsgTitle(collect.getTitle());
        msg.setMsgContent(collect.getContent());
        msg.setPublishTime(collect.getStartDate());
        msg.setEffectiveTime(DateUtil.endOfDay(collect.getEndDate()));
        msg.setPublishUnit(collect.getComplexName());
        msg.setUseRange("1");
        msg.setRangeType("1");
        JsonResult<ComplexDto> complex = remoteComplexService.getById(collect.getComplexId());
        msg.setRangeList(Collections.singletonList(complex.getCheckedData().getDeptId()));
        msg.setPublishState(PublishState.UN_PUBLISH);
        JsonResult<Long> result = remoteNoticeService.addFinishedMsg(msg);
        long msgId = result.getCheckedData();
        collect.setMsgId(msgId);
        collect.setBizState(FlowableConstants.BizState.FINISHED);
        collect.setApproveState(FlowableConstants.ApproveState.FINISHED);
        collect.setRecordUser(SecurityUtils.getUserNickName());
        collect.setRecordTime(DateUtils.getNowDate());
        updateById(collect);
    }

    private OwnerCandidateCollectVo ownerCandidateCollect2Vo(OwnerCandidateCollect ownerCandidateCollect) {
        OwnerCandidateCollectVo ownerCandidateCollectVo = new OwnerCandidateCollectVo();
        BeanUtil.copyProperties(ownerCandidateCollect, ownerCandidateCollectVo);
        return ownerCandidateCollectVo;
    }

    private String getPlat() {
        StringBuilder sb = new StringBuilder();
        if (httpServletRequest.getHeaders("zhi-city-id").hasMoreElements()) {
            sb.append(httpServletRequest.getHeaders("zhi-city-id").nextElement());
        }
        if (httpServletRequest.getHeaders("zhi-customer-id").hasMoreElements()) {
            sb.append(".").append(httpServletRequest.getHeaders("zhi-customer-id").nextElement());
        }
        if (httpServletRequest.getHeaders("zhi-project-id").hasMoreElements()) {
            sb.append(".").append(httpServletRequest.getHeaders("zhi-project-id").nextElement());
        }
        return sb.toString();
    }
}
