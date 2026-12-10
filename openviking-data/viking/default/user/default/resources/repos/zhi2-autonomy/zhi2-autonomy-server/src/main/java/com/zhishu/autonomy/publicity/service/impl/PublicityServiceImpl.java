package com.zhishu.autonomy.publicity.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.publicityDecisionRel.constant.PublicityDecisionTypeEnum;
import com.zhishu.autonomy.api.publicity.constant.PublicityCallBackBeanType;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.mapper.PublicityMapper;
import com.zhishu.autonomy.publicity.service.PublicityCallbackService;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.autonomy.publicityDecisionRel.domain.TPublicityDecisionRel;
import com.zhishu.autonomy.publicityDecisionRel.service.TPublicityDecisionRelService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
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
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.utils.code.CodeUtil;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 公示管理Service业务层处理
 *
 * @author zhishu
 * @date 2022-11-01
 */
@Service
public class PublicityServiceImpl extends ServiceImpl<PublicityMapper, Publicity> implements PublicityService {

    @Autowired
    private RedisTemplate redisTemplate;

    @Resource
    private PublicityMapper publicityMapper;

    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private RemoteComplexService remoteComplexService;
    @Resource
    private TPublicityDecisionRelService tPublicityDecisionRelService;

    /**
     * 楼幢流水号
     */
    public final static String PUBLICITY_NO_KET = "publicity_code";

    /**
     * 查询公示管理列表
     *
     * @param publicity 公示管理
     * @return 公示管理
     */
    @Override
    @DataScope
    public List<Publicity> list(Publicity publicity) {
        publicity.setTheState(DataConstants.TheState.VALID);
        return publicityMapper.selectTMfPublicityList(publicity);
    }

    @Override
    public List<Publicity> listByIds(List<Long> publicityIds) {
        if (CollectionUtils.isEmpty(publicityIds)) {
            return new ArrayList<>();
        }
        return publicityMapper.selectByPublicityIds(publicityIds);
    }

    /**
     * 查询公示管理
     *
     * @param publicityId 公示管理主键
     * @return 公示管理
     */
    @Override
    public Publicity getByPublicityId(Long publicityId) {
        Publicity publicity = publicityMapper.selectTMfPublicityByPublicityId(publicityId);
        if (Objects.nonNull(publicity)){
            publicity.setMaintenanceProjectId(publicity.getRelBusinessId());
        }
        return publicity;
    }

    /**
     * 新增公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long add(Publicity publicity) {
        PublicityCallBackBeanType byTypeEnum = PublicityCallBackBeanType.getByType(publicity.getPublicityType());
        if(ObjectUtil.isEmpty(byTypeEnum)){
            throw new ServiceException("公示类型不存在");
        }
        publicity.setPublicityId(null);
        publicity.setPublicityConclusion(null);
        publicity.setTheState(DataConstants.TheState.VALID);
        publicity.setCreateUser(SecurityUtils.getUsername());
        publicity.setCreateTime(DateUtils.getNowDate());
        String code = CodeUtil.generate("GSGL", "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<Publicity> wrapper = new QueryWrapper<>();
            wrapper.like("publicity_code", key + "%").select("max(publicity_code) as publicity_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("publicity_code") != null) {
                return String.valueOf(map.get("publicity_code"));
            }
            return null;
        });
        publicity.setPublicityCode(code);
        publicity.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        publicity.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(publicity.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        publicity.setDeptId(complexResult.getData().getDeptId());
        save(publicity);

        //添加公式表决关系表
        PublicityDecisionTypeEnum publicityDecisionTypeEnum = byTypeEnum.getPublicityDecisionTypeEnum();
        if(ObjectUtil.isEmpty(publicityDecisionTypeEnum)){
            savePublicityDecisionRel(publicity, publicityDecisionTypeEnum);
        }

        PublicityInfo publicityInfo = BeanUtil.copyProperties(publicity, PublicityInfo.class);
        String beanName = byTypeEnum.getBeanName();
        callBackPublicity(beanName).updateOfAddPublicity(publicityInfo);
        return publicity.getPublicityId();
    }

    private void savePublicityDecisionRel(Publicity publicity, PublicityDecisionTypeEnum publicityDecisionTypeEnum) {
        TPublicityDecisionRel publicityDecisionRel = new TPublicityDecisionRel();
        publicityDecisionRel.setDeptId(publicity.getDeptId());
        publicityDecisionRel.setRelBusinessId(publicity.getRelBusinessId());
        publicityDecisionRel.setRelBusinessType(publicityDecisionTypeEnum.getType());
        publicityDecisionRel.setRelBusinessCode(publicity.getRelBusinessCode());
        publicityDecisionRel.setPublicityDecisionRelId(publicity.getPublicityId());
        publicityDecisionRel.setPublicityDecisionRelCode(publicity.getPublicityCode());
        publicityDecisionRel.setTheState(DataConstants.TheState.VALID);
        tPublicityDecisionRelService.save(publicityDecisionRel);
    }

    /**
     * 新增公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public int addFinishedPublicity(Publicity publicity) {

        PublicityCallBackBeanType byTypeEnum = PublicityCallBackBeanType.getByType(publicity.getPublicityType());
        if(ObjectUtil.isEmpty(byTypeEnum)){
            throw new ServiceException("公示类型不存在");
        }

        publicity.setPublicityId(null);
        publicity.setPublicityConclusion(null);
        publicity.setTheState(DataConstants.TheState.VALID);
        publicity.setCreateUser(SecurityUtils.getUsername());
        publicity.setCreateTime(DateUtils.getNowDate());
        String code = CodeUtil.generate("GSGL", "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<Publicity> wrapper = new QueryWrapper<>();
            wrapper.like("publicity_code", key + "%").select("max(publicity_code) as publicity_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("publicity_code") != null) {
                return String.valueOf(map.get("publicity_code"));
            }
            return null;
        });
        publicity.setPublicityCode(code);
        publicity.setApproveState(FlowableConstants.ApproveState.FINISHED);
        publicity.setBizState(FlowableConstants.BizState.FINISHED);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(publicity.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        publicity.setDeptId(complexResult.getData().getDeptId());

        int i = publicityMapper.insertTMfPublicity(publicity);

        //添加公式表决关系表
        PublicityDecisionTypeEnum publicityDecisionTypeEnum = byTypeEnum.getPublicityDecisionTypeEnum();
        if(ObjectUtil.isEmpty(publicityDecisionTypeEnum)){
            savePublicityDecisionRel(publicity, publicityDecisionTypeEnum);
        }

        PublicityInfo publicityInfo = BeanUtil.copyProperties(publicity, PublicityInfo.class);
        String beanName = byTypeEnum.getBeanName();
        callBackPublicity(beanName).updateOfAddPublicity(publicityInfo);
        return i;
    }

    /**
     * 修改公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public int update(Publicity publicity) {

        PublicityCallBackBeanType byTypeEnum = PublicityCallBackBeanType.getByType(publicity.getPublicityType());
        if(ObjectUtil.isEmpty(byTypeEnum)){
            throw new ServiceException("公示类型不存在");
        }

        publicity.setUpdateUser(SecurityUtils.getUsername());
        publicity.setUpdateTime(DateUtils.getNowDate());

        Publicity oldData =  publicityMapper.selectTMfPublicityByPublicityId(publicity.getPublicityId());
        if (oldData != null && !oldData.getComplexId().equals(publicity.getComplexId())) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(publicity.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            publicity.setDeptId(complexResult.getData().getDeptId());
        }
        int i = publicityMapper.updateTMfPublicity(publicity);

        PublicityDecisionTypeEnum publicityDecisionTypeEnum = byTypeEnum.getPublicityDecisionTypeEnum();
        //更新公示表决关系表
        LambdaQueryWrapper<TPublicityDecisionRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TPublicityDecisionRel::getPublicityDecisionRelCode, publicity.getPublicityCode());
        wrapper.last("LIMIT 1");
        TPublicityDecisionRel publicityDecisionRel = tPublicityDecisionRelService.getOne(wrapper);
        if(ObjectUtil.isEmpty(publicityDecisionRel)){
            if(ObjectUtil.isNotEmpty(publicityDecisionTypeEnum)){
                savePublicityDecisionRel(publicity, publicityDecisionTypeEnum);
            }
        }else{
            if(ObjectUtil.isEmpty(publicityDecisionTypeEnum)){
                //删除公示表决关系表
                tPublicityDecisionRelService.removeById(publicityDecisionRel);
            }
            if(ObjectUtil.isNotEmpty(publicityDecisionTypeEnum) && !publicityDecisionRel.getRelBusinessType().equals(publicityDecisionTypeEnum.getType())){
                publicityDecisionRel.setRelBusinessType(publicityDecisionTypeEnum.getType());
                tPublicityDecisionRelService.updateById(publicityDecisionRel);
            }
        }
        return i;
    }

    /**
     * 批量删除公示管理
     *
     * @param publicityIds 需要删除的公示管理主键
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    @PreUpdateCheck(tableNames = "t_publicity")
    public int deleteByIds(Long[] publicityIds) {
        List<String> publicityCodeList = new ArrayList<>();
        for (Long publicityId : publicityIds) {
            Publicity publicity = publicityMapper.selectTMfPublicityByPublicityId(publicityId);
            publicityCodeList.add(publicity.getPublicityCode());
            PublicityInfo publicityInfo = BeanUtil.copyProperties(publicity, PublicityInfo.class);
            String beanName = PublicityCallBackBeanType.getByType(publicity.getPublicityType()).getBeanName();
            callBackPublicity(beanName).updateOfDelPublicity(publicityInfo);
        }

        //删除关联表
        tPublicityDecisionRelService.remove(new LambdaQueryWrapper<TPublicityDecisionRel>()
                .in(TPublicityDecisionRel::getPublicityDecisionRelCode, publicityCodeList)
                .eq(TPublicityDecisionRel::getTheState, DataConstants.TheState.VALID));

        return publicityMapper.deleteTMfPublicityByPublicityIds(publicityIds);
    }

    /**
     * 删除公示管理信息
     *
     * @param publicityId 公示管理主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public int deleteById(Long publicityId) {
        return publicityMapper.deleteTMfPublicityByPublicityId(publicityId);
    }

    /**
     * 维护结果
     *
     * @param tMfPublicity
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void maintainResult(Publicity tMfPublicity) {
        String publicityConclusion = tMfPublicity.getPublicityConclusion();
        if (publicityConclusion == null) {
            throw new ServiceException("公示结果不能为空");
        }

        tMfPublicity.setUpdateTime(DateUtils.getNowDate());
        tMfPublicity.setUpdateUser(SecurityUtils.getUsername());

        Publicity publicity =  publicityMapper.selectTMfPublicityByPublicityId(tMfPublicity.getPublicityId());
        if (publicity != null && !publicity.getComplexId().equals(tMfPublicity.getComplexId())) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(publicity.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            tMfPublicity.setDeptId(complexResult.getData().getDeptId());
            publicity.setDeptId(complexResult.getData().getDeptId());
        }

        publicityMapper.updateTMfPublicity(tMfPublicity);

        PublicityInfo publicityInfo = BeanUtil.copyProperties(publicity, PublicityInfo.class);
        publicityInfo.setPublicityConclusion(publicityConclusion);

        String beanName = PublicityCallBackBeanType.getByType(publicity.getPublicityType()).getBeanName();
        callBackPublicity(beanName).updateOfPublicityResult(publicityInfo);
    }


    /**
     * 完成备案
     */
    public void finishFiled(Publicity detail) {
        detail.setBizState(FlowableConstants.BizState.FINISHED);
        detail.setApproveState(FlowableConstants.ApproveState.FINISHED);
        // 备案人和备案时间
        detail.setRecordUser(SecurityUtils.getUsername());
        detail.setRecordTime(DateUtils.getNowDate());
        publicityMapper.updateTMfPublicity(detail);
        String beanName = PublicityCallBackBeanType.getByType(detail.getPublicityType()).getBeanName();
        PublicityInfo publicityInfo = BeanUtil.copyProperties(detail, PublicityInfo.class);
        callBackPublicity(beanName).updateOfPublicityRecord(publicityInfo);
    }

    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        // 根据主键id查询数据是否存在
        Long id = dto.getId();
        if (null == id) {
            throw new ServiceException("请选择单据！");
        }
        Publicity detail = publicityMapper.selectTMfPublicityByPublicityId(id);
        if (null == detail) {
            throw new ServiceException("单据不存在！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            throw new ServiceException("单据已提交！");
        }

        dto.setDeptId(detail.getDeptId());

        String submitTittle = "公示编号：" + detail.getPublicityCode();
        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitInfoVoR = remoteFlowDefinitionService
                .startProcessInstance(dto, SecurityConstants.FROM_SOURCE);
        if (HttpStatus.SUCCESS != submitInfoVoR.getCode()) {
            throw new ServiceException(submitInfoVoR.getMsg());
        }

        if (ObjectUtils.isEmpty(submitInfoVoR.getData()) || submitInfoVoR.getData().getEndTime() != null) {
            // 终审通过业务处理
            finishFiled(detail);

        } else {
            // 中间节点审批通过，只做状态修改
            detail.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            detail.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            publicityMapper.updateTMfPublicity(detail);
        }
    }

    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void approval(ApprovalInfoDto dto) {
        Publicity detail = publicityMapper.selectTMfPublicityByPublicityId(dto.getDataId());
        if (null == detail) {
            throw new ServiceException("单据不存在！");
        }
        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finishFiled(detail);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<Publicity> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(Publicity::getPublicityId, detail.getPublicityId())
                        .set(Publicity::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(Publicity::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<Publicity> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(Publicity::getPublicityId, detail.getPublicityId())
                    .set(Publicity::getBizState, approvalInfoVo.getBizState())
                    .set(Publicity::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    public PublicityCallbackService callBackPublicity(String beanName) {
        return (PublicityCallbackService) applicationContext.getBean(beanName, PublicityCallbackService.class);
    }

    public synchronized String serialNumber(String key) {
        Boolean hsaKey = redisTemplate.hasKey(key);
        if (hsaKey) {
            return String.format("%09d", redisTemplate.opsForValue().increment(key));
        } else {
            redisTemplate.opsForValue().set(key, 1);
            return "000000001";
        }
    }
}
