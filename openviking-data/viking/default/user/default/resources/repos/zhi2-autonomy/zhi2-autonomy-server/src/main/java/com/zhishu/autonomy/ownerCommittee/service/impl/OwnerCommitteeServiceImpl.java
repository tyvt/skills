package com.zhishu.autonomy.ownerCommittee.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.ownerCommittee.constant.OwnerCommitteeConstants;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommittee;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeDto;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeVo;
import com.zhishu.autonomy.ownerCommittee.mapper.OwnerCommitteeMapper;
import com.zhishu.autonomy.ownerCommittee.service.OwnerCommitteeService;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMember;
import com.zhishu.autonomy.ownerCommitteeMember.mapper.OwnerCommitteeMemberMapper;
import com.zhishu.be.core.constant.NumConstants;
import com.zhishu.be.core.utils.RedisUtil;
import com.zhishu.be.flowable.service.ApprovalService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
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
import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 业主委员会备案Service业务层处理
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Service
@Slf4j
public class OwnerCommitteeServiceImpl implements OwnerCommitteeService {

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private OwnerCommitteeService ownerCommitteeService;

    @Autowired
    private ApprovalService approvalService;

    @Autowired
    private OwnerCommitteeMapper ownerCommitteeMapper;

    @Autowired
    private OwnerCommitteeMemberMapper ownerCommitteeMemberMapper;

    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    private RemoteComplexService remoteComplexService;

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    /**
     * 查询业主委员会备案列表
     *
     * @param ownerCommittee 业主委员会备案
     * @return 业主委员会备案
     */
    @Override
    public List<OwnerCommittee> list(OwnerCommittee ownerCommittee) {
        ownerCommittee.setTheState(DataConstants.TheState.VALID);
        return ownerCommitteeMapper.selectOwnerCommitteeList(ownerCommittee);
    }

    @Override
    public List<OwnerCommitteeVo> listVo(OwnerCommittee ownerCommittee) {
        ownerCommittee.setTheState(DataConstants.TheState.VALID);
        return ownerCommitteeMapper.selectOwnerCommitteeListVO(ownerCommittee);
    }

    @Override
    public IPage<OwnerCommitteeDto> pagePreviousByComplexId(Integer pageNum, Integer pageSize, Long complexId) {
        Page<OwnerCommitteeDto> page = new Page<>(pageNum, pageSize);
        IPage<OwnerCommitteeDto> res = ownerCommitteeService.pagePreviousSessionByComplexId(page, complexId);
        List<OwnerCommitteeDto> records = res.getRecords();
        records.forEach(item -> {
            Long committeeId = item.getCommitteeId();
            //查询主任，job=0
            String directorName = String.join(",", ownerCommitteeMemberMapper.selectPeopleList("0", committeeId));

            //查询副主任姓名， job=1
            String deputyDirectorName = String.join(",", ownerCommitteeMemberMapper.selectPeopleList("1", committeeId));
            item.setDirectorName(directorName);
            item.setDeputyDirectorName(deputyDirectorName);
            //查询委员数量
            OwnerCommitteeDto dtoCount = ownerCommitteeMemberMapper.selectCountManager(committeeId);
            if (ObjectUtil.isNotEmpty(dtoCount)) {
                item.setMemberCount(dtoCount.getMemberCount());
                item.setAlternateMemberCount(dtoCount.getAlternateMemberCount());
            }
        });
        return res.setRecords(records);
    }

    @Override
    public IPage<OwnerCommitteeDto> pagePreviousSessionByComplexId(Page<OwnerCommitteeDto> page, Long propertyId) {
        return ownerCommitteeMapper.selectPreviousSession(page, propertyId);
    }

    /**
     * 查询业主委员会备案
     *
     * @param committeeId 业主委员会备案主键
     * @return 业主委员会备案
     */
    @Override
    public OwnerCommittee getByCommitteeId(Long committeeId) {
        return ownerCommitteeMapper.selectOwnerCommitteeById(committeeId);
    }

    @Override
    public JsonResult<OwnerCommitteeDto> getCurrentByComplexId(Long complexId) {
        OwnerCommitteeDto res = ownerCommitteeService.getCurrentSessionByComplexId(complexId);
        if (ObjectUtil.isEmpty(res)) {
            return JsonResult.fail("未查询到业委会备案信息");
        }
        Long committeeId = res.getCommitteeId();
        //查询主任，job=0
        String directorName = String.join(",", ownerCommitteeMemberMapper.selectPeopleList("0", committeeId));

        //查询副主任姓名， job=1
        String deputyDirectorName = String.join(",", ownerCommitteeMemberMapper.selectPeopleList("1", committeeId));
        res.setDirectorName(directorName);
        res.setDeputyDirectorName(deputyDirectorName);
        //查询委员数量
        OwnerCommitteeDto dtoCount = ownerCommitteeMemberMapper.selectCountManager(committeeId);
        if (ObjectUtil.isNotEmpty(dtoCount)) {
            res.setMemberCount(dtoCount.getMemberCount());
            res.setAlternateMemberCount(dtoCount.getAlternateMemberCount());
        }
        return JsonResult.success(res);
    }

    @Override
    public OwnerCommitteeDto getCurrentSessionByComplexId(Long propertyId) {
        //查询当届业委会
        return ownerCommitteeMapper.selectCurrentSession(propertyId);
    }

    @Override
    public Long getCurrentSessionIdByComplexId(Long propertyId) {
        //查询当届业委会
        OwnerCommitteeDto ownerCommitteeDto = ownerCommitteeMapper.selectCurrentSession(propertyId);
        if (ObjectUtil.isEmpty(ownerCommitteeDto)) {
            log.error("未查询到当届业委会信息");
            return null;
        }
        return ownerCommitteeDto.getCommitteeId();
    }

    /**
     * 新增业主委员会备案
     *
     * @param ownerCommittee 业主委员会备案
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int add(OwnerCommittee ownerCommittee) {
        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCommittee.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();

        ownerCommittee.setDeptId(complex.getDeptId());
        //注册编号
        ownerCommittee.setRegistrationCode(this.getTheUniqueNo(OwnerCommitteeConstants.HOMEOWNERSASSOCIA_PREFIX,
                OwnerCommitteeConstants.HOMEOWNERSASSOCIA_REDIS_KEY));
        //2-申请中
        ownerCommittee.setCommitteeType(NumConstants.TWO);
        ownerCommittee.setTheState(DataConstants.TheState.VALID);
        ownerCommittee.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        ownerCommittee.setCreateUser(SecurityUtils.getUsername());
        ownerCommittee.setCreateTime(DateUtils.getNowDate());
        return ownerCommitteeMapper.insertOwnerCommittee(ownerCommittee);
    }

    /**
     * 修改业主委员会备案
     *
     * @param ownerCommittee 业主委员会备案
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public int update(OwnerCommittee ownerCommittee) {
        ownerCommittee.setUpdateUser(SecurityUtils.getUsername());
        ownerCommittee.setUpdateTime(DateUtils.getNowDate());
        return ownerCommitteeMapper.updateOwnerCommittee(ownerCommittee);
    }

    /**
     * 批量删除业主委员会备案
     *
     * @param committeeIds 需要删除的业主委员会备案主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteByIds(Long[] committeeIds) {
        Map<String, Object> parMap = new HashMap<>();
        parMap.put("bizState", FlowableConstants.BizState.FINISHED);
        parMap.put("committeeIds", committeeIds);
        List<OwnerCommittee> list = ownerCommitteeMapper.selectOwnerCommitteeByMap(parMap);
        if (!CollectionUtils.isEmpty(list)) {
            throw new ServiceException("已备案数据不能删除");
        }
        int i = ownerCommitteeMapper.deleteOwnerCommitteeByIds(committeeIds);
        //删除子表
        logger.info("委员会信息删除start");
        ownerCommitteeMemberMapper.deleteCommitteeMemberByMap(parMap);
        logger.info("委员会信息删除end");
        return i;
    }

    /**
     * 删除业主委员会备案信息
     *
     * @param committeeId 业主委员会备案主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteById(Long committeeId) {
        return ownerCommitteeMapper.deleteOwnerCommitteeById(committeeId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void endTermById(Long committeeId) {
        OwnerCommittee ownerCommittee = ownerCommitteeMapper.selectOwnerCommitteeById(committeeId);
        if (ownerCommittee == null) {
            throw new ServiceException("单据不存在");
        }
        OwnerCommittee updateObj = new OwnerCommittee();
        updateObj.setCommitteeId(committeeId);
        updateObj.setCommitteeState(NumConstants.ZERO);
        updateObj.setUpdateUser(SecurityUtils.getUsername());
        updateObj.setUpdateTime(new Date());
        ownerCommitteeMapper.updateOwnerCommittee(updateObj);
    }

    @Override
    // 改为seata的全局事务
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        if (null == dto.getId()) {
            throw new ServiceException("请选择需要提交的数据！");
        }
        OwnerCommittee ownerCommittee = ownerCommitteeMapper
                .selectOwnerCommitteeById(dto.getId());
        if (null == ownerCommittee) {
            throw new ServiceException("数据不存在,请联系运维人员查看！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(ownerCommittee.getBizState())) {
            throw new ServiceException("当前数据已提交！");
        }

        // 校验任期是否重叠
        // 现在取消校验任期重叠 备案成功后 原物管会或者业委会自动停用
        //checkTerm(ownerCommittee);

        dto.setDeptId(ownerCommittee.getDeptId());

        //提交业务校验
        Map<String, Object> parMap = new HashMap<>();

        parMap.put("committeeId", dto.getId());
        List<OwnerCommitteeMember> list = ownerCommitteeMemberMapper.selectCommitteeMemberByMap(parMap);
        String submitTittle = null;
        String businessType = ownerCommittee.getBusinessType();
        if (CollectionUtils.isEmpty(list)) {
            if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(businessType)) {
                throw new ServiceException("请维护监委会成员");
            } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(businessType)) {
                throw new ServiceException("请维护物管会成员");
            } else {
                throw new ServiceException("请维护业委会成员");
            }
        }
        if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(businessType)) {
            submitTittle = "监委会编号：" + ownerCommittee.getCommitteeCode();
        } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(businessType)) {
            submitTittle = "物管会编号：" + ownerCommittee.getCommitteeCode();
        } else {
            submitTittle = "业委会编号：" + ownerCommittee.getCommitteeCode();
        }

        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitInfoVoR = remoteFlowDefinitionService
                .startProcessInstance(dto, SecurityConstants.FROM_SOURCE);
        if (HttpStatus.SUCCESS != submitInfoVoR.getCode()) {
            throw new ServiceException(submitInfoVoR.getMsg());
        }

        if (ObjectUtils.isEmpty(submitInfoVoR.getData()) || submitInfoVoR.getData().getEndTime() != null) {
            // 终审通过业务处理(提交即备案)
            ownerCommittee.setApproveState(FlowableConstants.ApproveState.FINISHED);
            ownerCommittee.setBizState(FlowableConstants.BizState.FINISHED);
            ownerCommittee.setRecordUser(SecurityUtils.getUsername());
            ownerCommittee.setRecordTime(new Date());
        } else {
            // 中间节点审批通过，只做状态修改
            ownerCommittee.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            ownerCommittee.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        }

        // 备案后
        // 备案状态
        String bizState = ownerCommittee.getBizState() == null ? FlowableConstants.BizState.PENDING_SUBMIT
                : ownerCommittee.getBizState();
        if (bizState.equals(FlowableConstants.BizState.FINISHED)) {
            //备案后业务处理
            try {
                this.approvalHandle(ownerCommittee);

            } catch (Exception e) {
                e.printStackTrace();
                logger.error("备案后业委会状态更新异常：{}", e.getMessage());
                throw new ServiceException("备案后业委会状态更新异常");
            }

        }

        ownerCommittee.setUpdateUser(SecurityUtils.getUsername());
        ownerCommittee.setUpdateTime(DateUtils.getNowDate());
        ownerCommitteeMapper.updateOwnerCommittee(ownerCommittee);
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)// 改为seata的全局事务
    public void approval(ApprovalInfoDto dto) {

        if (null == dto.getDataId()) {
            throw new ServiceException("请选择需要提交的数据！");
        }
        OwnerCommittee ownerCommittee = ownerCommitteeMapper
                .selectOwnerCommitteeById(dto.getDataId());
        if (null == ownerCommittee) {
            throw new ServiceException("数据不存在,请联系运维人员查看！");
        }

        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                ownerCommittee.setApproveState(approvalInfoVo.getApproveState());
                ownerCommittee.setBizState(approvalInfoVo.getBizState());
                ownerCommittee.setRecordUser(approvalInfoVo.getRecordUser());
                ownerCommittee.setRecordTime(approvalInfoVo.getRecordDate());
            } else {
                // 中间节点审批通过，只做状态修改
                ownerCommittee.setApproveState(FlowableConstants.BizState.READ_COMMITTED);
                ownerCommittee.setBizState(FlowableConstants.ApproveState.IN_APPROVAL);
            }
        } else {
            // 中间节点审批，只做状态修改
            ownerCommittee.setApproveState(approvalInfoVo.getApproveState());
            ownerCommittee.setBizState(approvalInfoVo.getBizState());
        }


        // 备案后
        // 备案状态
        String bizState = ownerCommittee.getBizState() == null ? FlowableConstants.BizState.PENDING_SUBMIT
                : ownerCommittee.getBizState();
        if (bizState.equals(FlowableConstants.BizState.FINISHED)) {
            //备案后业务处理
            try {

                this.approvalHandle(ownerCommittee);
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("备案后业委会状态更新异常：{}", e.getMessage());
                throw new ServiceException("备案后业委会状态更新异常");
            }

        }

        ownerCommittee.setUpdateUser(SecurityUtils.getUsername());
        ownerCommittee.setUpdateTime(DateUtils.getNowDate());
        ownerCommitteeMapper.updateOwnerCommittee(ownerCommittee);
    }

    /**
     * 备案后判断处理
     *
     * @param ownerCommittee
     * @return
     */
    /**
     * 备案后判断处理
     *
     * @param ownerCommittee
     * @return
     */
    private void approvalHandle(OwnerCommittee ownerCommittee) {
        Map<String, Object> parMap = new HashMap<>();
        parMap.put("complexId", ownerCommittee.getComplexId());
        parMap.put("committeeState", NumConstants.ONE);
        parMap.put("businessType", ownerCommittee.getBusinessType());

        // 查询当前有效的业委会信息
        List<OwnerCommittee> list = ownerCommitteeMapper.selectOwnerCommitteeByMap(parMap);
        logger.info("查询到的有效业委会列表：{}", list);

        if (CollectionUtils.isEmpty(list)) {
            logger.warn("未查询到有效的业委会信息，设置为成立状态");
            // 0-成立  1-换届
            ownerCommittee.setCommitteeType(NumConstants.ZERO);
            // 0-停用 1-启用
            ownerCommittee.setCommitteeState(NumConstants.ONE);
        } else {
            OwnerCommittee ownerCommitteeOld = list.get(0);
            Date termEndDate = ownerCommitteeOld.getTermEndDate();
            Date termStartDate = ownerCommittee.getTermStartDate();

            // 添加日志记录任期信息
            logger.info("当前业委会任期开始时间：{}，结束时间：{}", termStartDate, termEndDate);

            // 校验日期是否为空
            if (termStartDate == null || termEndDate == null) {
                logger.error("任期开始时间或结束时间为空，无法进行比较");
                throw new ServiceException("任期开始时间或结束时间不能为空");
            }

            // 比较任期时间
            if (termStartDate.before(termEndDate)) {
                logger.info("当前任期开始时间早于上届任期结束时间，调整上届任期结束时间");
                ownerCommitteeOld.setTermEndDate(org.apache.commons.lang3.time.DateUtils.addDays(termStartDate, -1));
                ownerCommitteeOld.setCancellationDate(DateUtils.getNowDate());
            }

            // 更新上届业委会状态
            ownerCommitteeOld.setCommitteeState(NumConstants.ZERO);
            try {
                ownerCommitteeMapper.updateOwnerCommittee(ownerCommitteeOld);
                logger.info("上届业委会状态更新成功");
            } catch (Exception e) {
                logger.error("更新上届业委会状态失败：{}", e.getMessage(), e);
                throw new ServiceException("更新上届业委会状态失败");
            }

            // 设置当前业委会状态
            ownerCommittee.setCommitteeType(NumConstants.ONE);
            // 0-停用 1-启用
            ownerCommittee.setCommitteeState(NumConstants.ONE);
        }
    }


    /**
     * 检查任期
     *
     * @param ownerCommittee
     */
    private void checkTerm(OwnerCommittee ownerCommittee) {
        String businessType = ownerCommittee.getBusinessType();
        Long complexId = ownerCommittee.getComplexId();
        Date termStartDate = ownerCommittee.getTermStartDate();
        Date termEndDate = ownerCommittee.getTermEndDate();
        OwnerCommittee query = new OwnerCommittee();
        query.setComplexId(complexId);
        query.setTermStartDate(termStartDate);
        query.setTermEndDate(termEndDate);
        if (OwnerCommitteeConstants.business_type.OWNER.equals(businessType) || businessType == null) {
            query.setBusinessType(OwnerCommitteeConstants.business_type.MANAGEMENT);
            int count = ownerCommitteeMapper.countActiveInTerm(query);
            if (count > 0) {
                throw new ServiceException("当前所选任期内存在任期未结束的物管会");
            }
        } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(businessType)) {
            query.setBusinessType(OwnerCommitteeConstants.business_type.OWNER);
            int count = ownerCommitteeMapper.countActiveInTerm(query);
            if (count > 0) {
                throw new ServiceException("当前所选任期内存在任期未结束的业委会");
            }
        }
    }

    /**
     * 生成唯一编号
     *
     * @param prefix 编号前缀
     * @param redisKey Redis键
     * @return 生成的唯一编号
     */
    private String getTheUniqueNo(String prefix, String redisKey) {
        String dateTime = DateUtils.dateTime();
        initRedisSerialNumberIfNeeded(prefix, redisKey, dateTime);
        long incr = incrementRedisSerialNumber(redisKey, dateTime);
        return buildFinalNumber(prefix, dateTime, incr);
    }

    /**
     * 初始化Redis中的流水号（如果不存在）
     *
     * @param prefix 编号前缀
     * @param redisKey Redis键
     * @param dateTime 当前日期字符串
     */
    private void initRedisSerialNumberIfNeeded(String prefix, String redisKey, String dateTime) {
        if (!redisUtil.hasKey(redisKey + dateTime)) {
            long serialNo = ownerCommitteeMapper.selectSerialNumber(prefix);
            logger.info("当天流水号:{}", serialNo);
            redisUtil.set(redisKey + dateTime, serialNo - 1, 3600 * 24 * 2L);
        }
    }

    /**
     * 递增Redis中的流水号
     *
     * @param redisKey Redis键
     * @param dateTime 当前日期字符串
     * @return 递增后的流水号
     */
    private long incrementRedisSerialNumber(String redisKey, String dateTime) {
        return redisUtil.incr(redisKey + dateTime, 1L);
    }

    /**
     * 构建最终编号字符串
     *
     * @param prefix 编号前缀
     * @param dateTime 当前日期字符串
     * @param serialNumber 流水号
     * @return 完整的编号字符串
     */
    private String buildFinalNumber(String prefix, String dateTime, long serialNumber) {
        return prefix + dateTime + String.format("%06d", serialNumber);
    }
}
