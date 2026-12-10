package com.zhishu.autonomy.suggestTopic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.domain.SuggestBatchSaveVo;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestTopic.domain.*;
import com.zhishu.autonomy.suggestTopic.mapper.SuggestTopicMapper;
import com.zhishu.autonomy.suggestTopic.service.SuggestTopicService;
import com.zhishu.autonomy.suggestTopicMatter.domain.SuggestTopicMatter;
import com.zhishu.autonomy.suggestTopicMatter.service.SuggestTopicMatterService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.mybatis.domain.BaseDO;
import com.zhishu.property.api.ctUserIdentity.RemoteCtUserIdentityService;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityByConfirmUserIdNumberListVo;
import com.zhishu.security.api.ctUser.RemoteCtUserService;
import com.zhishu.security.api.ctUser.domain.CtUserVo;
import com.zhishu.system.api.dictData.RemoteDictService;
import com.zhishu.system.api.dictData.domain.SysDictData;
import com.zhishu.system.api.user.RemoteUserService;
import com.zhishu.system.api.user.domain.SysUser;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 倡议议题Service业务层处理
 *
 * @author zhishu
 * @date 2023-08-11
 */
@Service
public class SuggestTopicServiceImpl
        extends ServiceImpl<SuggestTopicMapper, SuggestTopic> implements SuggestTopicService {

    @Autowired
    public SuggestService suggestService;

    @Autowired
    public SuggestTopicMapper suggestTopicMapper;

    @Autowired
    RemoteCtUserIdentityService remoteCtUserIdentityService;

    @Autowired
    private RemoteDictService remoteDictService;
    @Autowired
    private RemoteUserService remoteUserService;
    @Autowired
    private RemoteCtUserService ctUserService;
    @Autowired
    private SuggestTopicMatterService suggestTopicMatterService;

    /**
     * 查询倡议议题列表
     *
     * @param queryDto 倡议议题
     * @return 倡议议题列表
     */
    @Override
    public List<SuggestTopicListVo> list(SuggestTopicQueryDto queryDto) {
        LambdaQueryWrapper<SuggestTopic> queryWrapper = createWrapper(queryDto);
        List<SuggestTopic> list = list(queryWrapper);
        return list.stream().map(item -> BeanUtil.toBean(item, SuggestTopicListVo.class)).collect(Collectors.toList());
    }

    @Override
    public List<SuggestTopicListVo> listSuggestWithoutParent(SuggestTopicQueryDto queryDto) {
        LambdaQueryWrapper<SuggestTopic> wrapper = new LambdaQueryWrapper<>();
        wrapper.isNull(SuggestTopic::getSuggestTopicParentId)
                .eq(SuggestTopic::getIsEnable, DataConstants.WhetherStatus.YES)
                .eq(ObjectUtil.isNotNull(queryDto.getSuggestTopicId()), SuggestTopic::getSuggestTopicId, queryDto.getSuggestTopicId())
                .like(StrUtil.isNotBlank(queryDto.getSuggestTopicName()), SuggestTopic::getSuggestTopicName, queryDto.getSuggestTopicName());
        List<SuggestTopic> list = list(wrapper);
        return BeanUtil.copyToList(list, SuggestTopicListVo.class);
    }

    /**
     * 获取议题下拉列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<SuggestTopicDownVo> listSuggestTopicDown(SuggestTopicQueryDto queryDto) {
        List<SuggestTopicDownVo> selectSuggestTopicDownList = suggestTopicMapper.selectSuggestTopicDownList(queryDto);
        return CollectionUtils.isEmpty(selectSuggestTopicDownList) ? new ArrayList<>() : selectSuggestTopicDownList;
    }

    /**
     * 获取树形结构
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<SuggestTopicVo> listSuggestParentTree(SuggestTopicQueryDto queryDto) {
        LambdaQueryWrapper<SuggestTopic> queryWrapper = createWrapper(queryDto);

        if (StringUtils.isNotBlank(queryDto.getSuggestTopicName())) {
            queryWrapper.like(SuggestTopic::getSuggestTopicName, queryDto.getSuggestTopicName());
        }

        List<SuggestTopic> suggestTopicVos = CollectionUtils.isEmpty(list(queryWrapper)) ? new ArrayList<>() : list(queryWrapper);

        List<String> userNames = suggestTopicVos.stream()
                .map(BaseDO::getCreateUser)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        Map<String, String> userNameNickNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userNames)) {
            JsonResult<List<SysUser>> listJsonResult = remoteUserService.listByUserNames(userNames);
            if (listJsonResult.isSuccess() && listJsonResult.getData() != null) {
                userNameNickNameMap = listJsonResult.getData().stream().collect(Collectors.toMap(SysUser::getUserName, SysUser::getNickName, (k1, k2) -> k1));
            }
        }

        Map<String, String> finalUserNameNickNameMap = userNameNickNameMap;
        List<SuggestTopicVo> treeList = suggestTopicVos.stream()
                .map(i -> {
                    SuggestTopicVo topicVo = suggestTopic2Vo(i);
                    topicVo.setCreateUserName(finalUserNameNickNameMap.get(i.getCreateUser()));
                    return topicVo;
                }).collect(Collectors.toList());
        // 获取所有id 列表，
        List<Long> idList = treeList.stream().map(SuggestTopicVo::getSuggestTopicId).distinct().collect(Collectors.toList());
        List<SuggestTopicVo> collect = treeList.stream()
                //构造最外层节点，即parentid==null 或 即parentid 在 idList 数据中不存在 的节点
                .filter(item -> item.getSuggestTopicParentId() == null || !idList.contains(item.getSuggestTopicParentId()))
                .map(item -> {
                    item.setChildrenList(getChildren(item, treeList));//parentid==null的节点就为他设置孩子节点
                    return item;
                })
                .collect(Collectors.toList());

        List<SuggestTopicVo> childCollect = treeList.stream()
                .filter(item -> item.getSuggestTopicParentId() != null)
                .collect(Collectors.toList());

        return CollectionUtils.isEmpty(collect) ? childCollect : collect;
    }

    @Override
    public IPage<SuggestTopicListVo> page(Integer pageNum, Integer pageSize, SuggestTopicQueryDto queryDto) {
        Page<SuggestTopic> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<SuggestTopic> queryWrapper = createWrapper(queryDto);
        //只获取父级议题
        queryWrapper.isNull(SuggestTopic::getSuggestTopicParentId);
        page = page(page, queryWrapper);
        if(CollUtil.isEmpty(page.getRecords())){
            return new Page<>(pageNum, pageSize);
        }

        List<String> userNames = page.getRecords().stream()
                .map(BaseDO::getCreateUser)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        Map<String, String> userNameNickNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userNames)) {
            JsonResult<List<SysUser>> listJsonResult = remoteUserService.listByUserNames(userNames);
            if (listJsonResult.isSuccess() && listJsonResult.getData() != null) {
                userNameNickNameMap = listJsonResult.getData().stream().collect(Collectors.toMap(SysUser::getUserName, SysUser::getNickName, (k1, k2) -> k1));
            }
        }

        //获取议题事项
        List<SuggestTopic> parentList = page.getRecords();
        List<SuggestTopicMatter> childList = suggestTopicMatterService.list(new LambdaQueryWrapper<SuggestTopicMatter>()
                .eq(SuggestTopicMatter::getTheState, DataConstants.TheState.VALID)
                .in(SuggestTopicMatter::getSuggestTopicId, parentList.stream().map(SuggestTopic::getSuggestTopicId).collect(Collectors.toList())));
        //转Map
        Map<Long, List<SuggestTopicMatter>> matterMap = childList.stream().collect(Collectors.groupingBy(SuggestTopicMatter::getSuggestTopicId));
        Map<String, String> finalUserNameNickNameMap = userNameNickNameMap;
        return page.convert(i -> {
            SuggestTopicListVo suggestTopicListVo = BeanUtil.copyProperties(i, SuggestTopicListVo.class);
            suggestTopicListVo.setCreateUserName(finalUserNameNickNameMap.get(i.getCreateUser()));
            List<SuggestTopicMatter> matterList = matterMap.get(suggestTopicListVo.getSuggestTopicId());
            if(CollUtil.isNotEmpty(matterList)){
                //排序
                matterList.sort(Comparator.comparing(SuggestTopicMatter::getSerial));
                suggestTopicListVo.setSuggestTopicMatter(matterList.stream().map(SuggestTopicMatter::getSuggestTopicMatterName).collect(Collectors.joining(",")));
            }

            return suggestTopicListVo;
        });
    }

    private static LambdaQueryWrapper<SuggestTopic> createWrapper(SuggestTopicQueryDto queryDto) {
        LambdaQueryWrapper<SuggestTopic> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StrUtil.isNotBlank(queryDto.getSuggestTopicTitle()), SuggestTopic::getSuggestTopicTitle, queryDto.getSuggestTopicTitle())
                .like(StrUtil.isNotBlank(queryDto.getSuggestTopicName()), SuggestTopic::getSuggestTopicName, queryDto.getSuggestTopicName())
                .eq(ObjectUtil.isNotNull(queryDto.getSuggestTopicParentId()), SuggestTopic::getSuggestTopicParentId, queryDto.getSuggestTopicParentId())
                .eq(StrUtil.isNotBlank(queryDto.getIsEnable()), SuggestTopic::getIsEnable, queryDto.getIsEnable())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), SuggestTopic::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), SuggestTopic::getUpdateUser, queryDto.getUpdateUser())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), SuggestTopic::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), SuggestTopic::getApproveState, queryDto.getApproveState())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), SuggestTopic::getRecordTime, queryDto.getRecordTime())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), SuggestTopic::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), SuggestTopic::getDeptId, queryDto.getDeptId())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), SuggestTopic::getTheState, queryDto.getTheState())
                .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), SuggestTopic::getPlatformTenantId, queryDto.getPlatformTenantId());
        return queryWrapper;
    }

    /**
     * 获取倡议议题详细信息
     *
     * @param suggestTopicId 主键
     * @return 倡议议题详细信息
     */
    @Override
    public SuggestTopicVo getBySuggestTopicId(Long suggestTopicId) {
        if (suggestTopicId == null) {
            return new SuggestTopicVo();
        }
        SuggestTopic suggestTopic = baseMapper.selectById(suggestTopicId);
        return suggestTopic2Vo(suggestTopic);
    }

    /**
     * 新增倡议议题
     *
     * @param suggestTopicDto 倡议议题
     * @return 主键
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long add(SuggestTopicDto suggestTopicDto) {
        SuggestTopic suggestTopic = BeanUtil.copyProperties(suggestTopicDto, SuggestTopic.class);
        suggestTopic.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        suggestTopic.setCreateTime(new Date());
        suggestTopic.setCreateUser(SecurityUtils.getUserLoginInfo().getUserName());
        save(suggestTopic);

        //新增倡议事项
        List<SuggestTopicMatter> matterList = suggestTopicDto.getMatterList();
        if(CollUtil.isEmpty(matterList)){
            throw new ServiceException("议题事项不能为空!");
        }
        //设置序号1、2、3...
        for (int i = 0; i < matterList.size(); i++) {
            SuggestTopicMatter suggestTopicMatter = matterList.get(i);
            suggestTopicMatter.setSerial(String.valueOf(i + 1));
            suggestTopicMatter.setSuggestTopicId(suggestTopic.getSuggestTopicId());
            suggestTopicMatter.setSuggestTopicName(suggestTopic.getSuggestTopicName());
        }
        suggestTopicMatterService.saveBatch(matterList);

        return suggestTopic.getSuggestTopicId();
    }

    /**
     * 修改倡议议题
     *
     * @param suggestTopicDto 倡议议题
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Boolean update(SuggestTopicDto suggestTopicDto) {
        SuggestTopic suggestTopic = BeanUtil.copyProperties(suggestTopicDto, SuggestTopic.class);
        updateById(suggestTopic);
            
        //修改倡议事项
        List<SuggestTopicMatter> matterList = suggestTopicDto.getMatterList();
        if(CollUtil.isNotEmpty(matterList)){
            // 删除原有的倡议事项
            LambdaQueryWrapper<SuggestTopicMatter> deleteWrapper = new LambdaQueryWrapper<>();
            deleteWrapper.eq(SuggestTopicMatter::getTheState, DataConstants.TheState.VALID);
            deleteWrapper.eq(SuggestTopicMatter::getSuggestTopicId, suggestTopicDto.getSuggestTopicId());
            suggestTopicMatterService.remove(deleteWrapper);
                
            //设置序号1、2、3...
            for (int i = 0; i < matterList.size(); i++) {
                SuggestTopicMatter suggestTopicMatter = matterList.get(i);
                suggestTopicMatter.setSerial(String.valueOf(i + 1));
                suggestTopicMatter.setSuggestTopicId(suggestTopic.getSuggestTopicId());
                suggestTopicMatter.setSuggestTopicName(suggestTopic.getSuggestTopicName());
                suggestTopicMatter.setId(null);
            }
            // 保存新的倡议事项
            suggestTopicMatterService.saveBatch(matterList);
        }
            
        return true;
    }

    /**
     * 删除倡议议题
     *
     * @param suggestTopicIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> suggestTopicIds) {
        LambdaQueryWrapper<SuggestTopic> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SuggestTopic::getTheState, DataConstants.TheState.VALID)
                .in(SuggestTopic::getSuggestTopicId, suggestTopicIds);
        List<SuggestTopic> list = this.list(queryWrapper);
        if(CollUtil.isEmpty( list)){
            throw new ServiceException("倡议议题数据不存在!");
        }
        //判断是否有禁用中的数据
        if(list.stream().anyMatch(item -> item.getIsEnable().equals(DataConstants.WhetherStatus.YES))){
            throw new ServiceException("存在启用中的数据,不允许删除!");
        }
        return removeBatchByIds(suggestTopicIds);
    }


    private SuggestTopicVo suggestTopic2Vo(SuggestTopic suggestTopic) {
        SuggestTopicVo suggestTopicVo = new SuggestTopicVo();
        BeanUtil.copyProperties(suggestTopic, suggestTopicVo);

        //获取倡议事项信息
        List<SuggestTopicMatter> matterList = suggestTopicMatterService.list(new LambdaQueryWrapper<SuggestTopicMatter>()
                .eq(SuggestTopicMatter::getTheState, DataConstants.TheState.VALID)
                .eq(SuggestTopicMatter::getSuggestTopicId, suggestTopic.getSuggestTopicId()));
        if(CollUtil.isNotEmpty(matterList)){
            //排序
            matterList.sort(Comparator.comparing(SuggestTopicMatter::getSerial));
            suggestTopicVo.setMatterList(matterList);
        }
        return suggestTopicVo;
    }

    //获得孩子节点
    private static List<SuggestTopicVo> getChildren(SuggestTopicVo suggestTopic, List<SuggestTopicVo> suggestTopicList) {
        List<SuggestTopicVo> collect = suggestTopicList.stream()
                .filter(item -> suggestTopic.getSuggestTopicId().equals(item.getSuggestTopicParentId()))//判断当前节点的父id是不是要设置节点的id
                .map(item -> {
                    item.setChildrenList(getChildren(item, suggestTopicList));//如果是 为其设置孩子节点 通过递归 为每个除了最外层节点的节点设置孩子节点
                    //默认为两级
                    //item.setChildrenList(null);//如果是 为其设置孩子节点 通过递归 为每个除了最外层节点的节点设置孩子节点
                    return item;
                })
                .collect(Collectors.toList());
        return collect;
    }

    private SuggestTopicAppVo suggestTopicApp2Vo(SuggestTopic suggestTopic) {
        SuggestTopicAppVo suggestTopicAppVo = new SuggestTopicAppVo();
        BeanUtil.copyProperties(suggestTopic, suggestTopicAppVo);
        return suggestTopicAppVo;
    }

    public void saveSuggest(Suggest tSuggest, CtUserIdentityByConfirmUserIdNumberListVo responseByConfirmUserIdNumber
            , Long houseId, SuggestBatchSaveVo.SuggestBatchSaveTopicVo tSuggestAppSaveVo, Long suggestTopicId, SuggestBatchSaveVo batchSaveVo, CtUserVo ctUserVo) {
        List<Suggest> suggestList = new ArrayList<>();
        tSuggest.setInitiatorIdNumber(ctUserVo.getIdNumber());
        tSuggest.setInitiatorIdType(ctUserVo.getIdType());
        tSuggest.setInitiatorPhone(ctUserVo.getPhone());
        tSuggest.setInitiatorName(ctUserVo.getRealName());
        tSuggest.setComplexId(Long.parseLong(responseByConfirmUserIdNumber.getComplexId()));
        tSuggest.setComplexCode(responseByConfirmUserIdNumber.getComplexCode());
        tSuggest.setComplexName(responseByConfirmUserIdNumber.getComplexName());
        tSuggest.setInitiatorHouse(responseByConfirmUserIdNumber.getAddress());
        tSuggest.setApproveState(FlowableConstants.ApproveState.IN_APPROVAL);
        tSuggest.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        tSuggest.setHouseId(houseId);
        tSuggest.setSuggestSourceType(DictConstant.SuggestSourceType.ONLINE);
        if (null != tSuggestAppSaveVo) {
            tSuggest.setSuggestDescription(tSuggestAppSaveVo.getSuggestDescription());
            tSuggest.setFileUrl(tSuggestAppSaveVo.getFileUrl());
        }
        tSuggest.setCreateTime(new Date());
        tSuggest.setSuggestTopicInitTime(new Date());
        tSuggest.setCreateUser(ctUserVo.getRealName());
        tSuggest.setSuggestStatus(DictConstant.SuggestStatusType.UNAUDITED);
        suggestList.add(tSuggest);
        suggestService.saveBatch(suggestList);

        LambdaQueryWrapper<Suggest> querySuggestsWrapper = new LambdaQueryWrapper<>();
        //获取当前倡议的id
        querySuggestsWrapper.eq(Suggest::getSuggestTopicId, suggestTopicId);
        querySuggestsWrapper.eq(Suggest::getComplexId, batchSaveVo.getComplexId());
        querySuggestsWrapper.eq(Suggest::getInitiatorIdNumber, batchSaveVo.getInitiatorIdNumber());
        querySuggestsWrapper.orderByDesc(Suggest::getCreateTime);
        List<Suggest> tSuggestSubmit = suggestService.list(querySuggestsWrapper);
        if (CollectionUtils.isEmpty(tSuggestSubmit)) {
            throw new ServiceException("未查询到当前倡议!");
        }
        SubmitInfoDto submitInfoDto = new SubmitInfoDto();
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_BUSCODE_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为121312312
        String busCode = StringUtils.isBlank(deptCheckedData) ? "121312312" : deptCheckedData;

        //字典获取部门ID
        SysDictData sysDictDataPath = new SysDictData();
        sysDictDataPath.setDictType(DictConstant.SUGGEST_PATH_DICT_TYPE);
        String deptCheckedDataPath = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为/suggest/suggest/
        String path = StringUtils.isBlank(deptCheckedDataPath) ? "/suggest/suggest/" + tSuggestSubmit.get(0).getSuggestId() : deptCheckedDataPath;

        submitInfoDto.setId(tSuggestSubmit.get(0).getSuggestId());

        submitInfoDto.setBusCode(busCode);
        submitInfoDto.setPath(path);
        //默认管理员
        submitInfoDto.setDeptId(1L);

        suggestService.submit(submitInfoDto);
    }

}
