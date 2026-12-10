package com.zhishu.autonomy.publicityDecisionRel.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.autonomy.publicityDecisionRel.domain.*;
import com.zhishu.autonomy.publicityDecisionRel.mapper.TPublicityDecisionRelMapper;
import com.zhishu.autonomy.publicityDecisionRel.service.TPublicityDecisionRelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 公示表决关系Service业务层处理
 *
 * @author zhishu
 * @date 2026-01-13
 */
@Service
public class TPublicityDecisionRelServiceImpl
        extends ServiceImpl<TPublicityDecisionRelMapper, TPublicityDecisionRel>  implements TPublicityDecisionRelService{

    @Resource
    private PublicityService publicityService;
    @Resource
    private DecisionService decisionService;

    /**
     * 查询公示决关系列表
     * @param queryDto 公示决关系
     * @return 公示决关系列表
     */
    @Override
    public List<TPublicityDecisionRelListDto> list(TPublicityDecisionRelQueryDto queryDto){
       LambdaQueryWrapper<TPublicityDecisionRel> queryWrapper=createWrapper(queryDto);
       List<TPublicityDecisionRel> list = list(queryWrapper);
       return list.stream().map(i -> BeanUtil.copyProperties(i, TPublicityDecisionRelListDto.class)).collect(Collectors.toList());
    }

    /**
     * 分页查询公示决关系列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 公示决关系
     * @return 公示决关系列表
     */
    @Override
    public IPage<TPublicityDecisionRelListDto> page(Integer pageNum,Integer pageSize,TPublicityDecisionRelQueryDto queryDto){
        Page<TPublicityDecisionRel> page=new Page<>(pageNum,pageSize);

        LambdaQueryWrapper<TPublicityDecisionRel> queryWrapper=createWrapper(queryDto);
        page = page(page,queryWrapper);
        return page.convert(i-> BeanUtil.copyProperties(i, TPublicityDecisionRelListDto.class));
    }

    private static LambdaQueryWrapper<TPublicityDecisionRel> createWrapper(TPublicityDecisionRelQueryDto queryDto) {
       LambdaQueryWrapper<TPublicityDecisionRel> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper
             .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()),TPublicityDecisionRel::getPlatformTenantId,queryDto.getPlatformTenantId())
             .eq(ObjectUtil.isNotNull(queryDto.getDeptId()),TPublicityDecisionRel::getDeptId,queryDto.getDeptId())
             .eq(ObjectUtil.isNotNull(queryDto.getRelBusinessId()),TPublicityDecisionRel::getRelBusinessId,queryDto.getRelBusinessId())
             .eq(StrUtil.isNotBlank(queryDto.getRelBusinessType()),TPublicityDecisionRel::getRelBusinessType,queryDto.getRelBusinessType())
             .eq(StrUtil.isNotBlank(queryDto.getRelBusinessCode()),TPublicityDecisionRel::getRelBusinessCode,queryDto.getRelBusinessCode())
             .eq(ObjectUtil.isNotNull(queryDto.getPublicityDecisionRelId()),TPublicityDecisionRel::getPublicityDecisionRelId,queryDto.getPublicityDecisionRelId())
             .eq(StrUtil.isNotBlank(queryDto.getPublicityDecisionRelCode()),TPublicityDecisionRel::getPublicityDecisionRelCode,queryDto.getPublicityDecisionRelCode())
             .eq(StrUtil.isNotBlank(queryDto.getTheState()),TPublicityDecisionRel::getTheState,queryDto.getTheState())
             .eq(StrUtil.isNotBlank(queryDto.getCreateUser()),TPublicityDecisionRel::getCreateUser,queryDto.getCreateUser());
       return queryWrapper;
    }

    /**
     * 获取公示决关系详细信息
     * @param platformTenantId 主键
     * @return 公示决关系详细信息
     */
    @Override
    public TPublicityDecisionRelDto getByPlatformTenantId(Long platformTenantId) {
        if (platformTenantId == null) {
            return new TPublicityDecisionRelDto();
        }
        TPublicityDecisionRel tPublicityDecisionRel = baseMapper.selectById(platformTenantId);
        return tPublicityDecisionRel2Dto(tPublicityDecisionRel);
    }

    /**
     * 新增公示决关系
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(TPublicityDecisionRelSaveDto dto){
        TPublicityDecisionRel tPublicityDecisionRel = BeanUtil.copyProperties(dto, TPublicityDecisionRel.class);
        save(tPublicityDecisionRel);
        return tPublicityDecisionRel.getId();
    }

    private TPublicityDecisionRelDto tPublicityDecisionRel2Dto(TPublicityDecisionRel tPublicityDecisionRel) {
        TPublicityDecisionRelDto tPublicityDecisionRelDto = new TPublicityDecisionRelDto();
        BeanUtil.copyProperties(tPublicityDecisionRel, tPublicityDecisionRelDto);
        return tPublicityDecisionRelDto;
    }
}
