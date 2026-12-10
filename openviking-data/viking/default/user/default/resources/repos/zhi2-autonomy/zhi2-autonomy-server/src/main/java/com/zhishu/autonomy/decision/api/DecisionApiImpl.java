package com.zhishu.autonomy.decision.api;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zhishu.autonomy.api.decision.RemoteDecisionService;
import com.zhishu.autonomy.api.decision.domain.DecisionResultVo;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decision.domain.DecisionVo;
import com.zhishu.autonomy.app.domain.appDto.DecisionView;
import com.zhishu.autonomy.app.service.APPDecisionService;
import com.zhishu.autonomy.app.utils.StringUtils;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.web.domain.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;

@Api(tags = "Api接口：业主决策")
@RestController
@RequestMapping
public class DecisionApiImpl implements RemoteDecisionService {
    @Autowired
    private DecisionService decisionService;


    @Resource
    private APPDecisionService appDecisionService;

    /**
     * 创建业主表决
     *
     * @param decisionSaveDto
     * @return
     */
    @Override
    @ApiOperation("创建业主表决")
    public JsonResult<Long> createDecision(DecisionSaveDto decisionSaveDto) {
        return JsonResult.success(decisionService.addByDecisionSaveDto(decisionSaveDto));
    }

    /**
     * 查询表决主表信息
     *
     * @param decisionIds
     * @return
     */
    @Override
    @ApiOperation("查询表决主表信息")
    public JsonResult<List<DecisionVo>> queryByDecisionIds(List<Long> decisionIds) {
        List<DecisionVo> vos = decisionService.listByDecisionIds(decisionIds);
        return JsonResult.success(vos);
    }

    @Override
    public JsonResult<List<DecisionVo>> listByParams(DecisionVo decisionVo) {
        List<DecisionVo> vos = BeanUtil.copyToList(decisionService.list(BeanUtil.copyProperties(decisionVo, Decision.class)), DecisionVo.class);
        return JsonResult.success(vos);
    }

    /**
     * 查询表决主表信息
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("根据Id查询表决")
    @Override
    public JsonResult<DecisionVo> queryByDecisionId(Long decisionId) {
        DecisionVo vo = decisionService.getVoByDecisionId(decisionId);
        return JsonResult.success(vo);
    }

    /**
     * 查询表决结果
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("查询表决结果")
    @Override
    public JsonResult<DecisionResultVo> queryDecisionResult(Long decisionId) {
        DecisionResultVo vo = decisionService.getDecisionResultByDecisionId(decisionId);
        return JsonResult.success(vo);
    }

    @Override
    public JsonResult<DecisionVo> queryDecisionByIdNumber(Long decisionId, String idNumber) {
        DecisionVo vo = decisionService.getVoByDecisionId(decisionId);
        DecisionView queryDto = new DecisionView();
        queryDto.setIdNumber(idNumber);
        queryDto.setIsDoing(true);
        List<DecisionView> decisionViewList = appDecisionService.listDecisionView(queryDto);
        DecisionView decisionView = decisionViewList.stream().filter(range -> ObjectUtil.equals(range.getDecisionId(), decisionId)).findFirst().orElse( new DecisionView());
        vo.setDecisionRangeId(decisionView.getDecisionRangeId());
        vo.setFilterChar(decisionView.getFilterChar());
        return JsonResult.success(vo);
    }

    @Override
    public JsonResult<String> getResResult(String businessType, Long relBusiness) {
        List<DecisionEntity> decisions = decisionService.list(
                new LambdaQueryWrapper<DecisionEntity>()
                        .eq(DecisionEntity::getRelBusinessType, businessType)
                        .eq(DecisionEntity::getRelBusiness, relBusiness)
                        .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
        );
        if (CollectionUtil.isNotEmpty(decisions)) {
            //按照时间升序排序，取创建时间最新的数据
            DecisionEntity decision = decisions.stream().max(Comparator.comparing(DecisionEntity::getCreateTime)).orElse(null);
            if (null != decision && StringUtils.isNotBlank(decision.getResult())){
                return JsonResult.success("",decision.getResult());
            }
        }
        return JsonResult.success();
    }

    @Override
    public JsonResult<String> getResultByCode(String relBusinessType, String relBusinessCode) {
        List<DecisionEntity> decisions = decisionService.list(
                new LambdaQueryWrapper<DecisionEntity>()
                        .eq(DecisionEntity::getRelBusinessType, relBusinessType)
                        .like(DecisionEntity::getRelBusinessCode, relBusinessCode)
                        .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
        );
        if (CollectionUtil.isNotEmpty(decisions)) {
            //按照时间升序排序，取创建时间最新的数据
            DecisionEntity decision = decisions.stream().max(Comparator.comparing(DecisionEntity::getCreateTime)).orElse(null);
            if (null != decision && StringUtils.isNotBlank(decision.getResult())){
                return JsonResult.success("",decision.getResult());
            }
        }
        return JsonResult.success();
    }

    @Override
    public JsonResult<String> repeal(DecisionVo decisionVo) {
        DecisionEntity decision = decisionService.getOne(new LambdaQueryWrapper<DecisionEntity>()
                .eq(DecisionEntity::getRelBusiness, decisionVo.getRelBusiness())
                .eq(DecisionEntity::getRelBusinessType, decisionVo.getRelBusinessType())
        );
        if (decision != null) {
            if (StrUtil.isNotEmpty(decisionVo.getRepealReason())) {
                decision.setRepealReason(decisionVo.getRepealReason());
            }
            decisionService.repeal(BeanUtil.copyProperties(decision, Decision.class));
        }
        return JsonResult.success();
    }
}
