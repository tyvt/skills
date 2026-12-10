package com.zhishu.autonomy.app.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.zhishu.autonomy.app.domain.appDto.DecisionManageView;
import com.zhishu.autonomy.app.domain.appDto.DecisionView;
import com.zhishu.autonomy.app.domain.appDto.SortOption;
import com.zhishu.autonomy.app.service.APPDecisionService;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.domain.AjaxResult;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Api(tags = "app决策接口")
@RestController
@RequestMapping("/v2.0/autonomy/AppDecision")
public class APPDecisionController extends BaseController {

    @Resource
    private APPDecisionService appDecisionService;
    @Resource
    private DecisionService decisionService;

    @Resource
    private DecisionOptionMapper decisionOptionMapper;
    @Autowired
    private DecisionManageService decisionManageService;

    /**
     * 查询业主决策主表列表
     *
     * @param decisionView 业主决策主表
     * @return 业主决策主表集合
     */
    @ApiOperation("查询业主决策主表列表")
    @PostMapping("/listDecisionView")
    public TableDataInfo<DecisionView> listDecisionView(@RequestBody DecisionView decisionView) {
        if(StrUtil.isBlank(decisionView.getIdNumber())){
            //获取当前登录人身份证信息
            UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
            Map<String, String> extensions = userLoginInfo.getExtensions();
            if (CollUtil.isEmpty(extensions)) {
                throw new ServiceException("获取当前登录人信息失败!");
            }
            String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
            if(StrUtil.isEmpty(idNumber)){
                throw new ServiceException("获取当前登录人身份证信息失败!");
            }
            decisionView.setIdNumber(idNumber);
        }

        List<DecisionView> decisionViews = appDecisionService.listDecisionView(decisionView);
        return getDataTable(decisionViews);
    }

    /**
     * 查询改用户当前决策的上一次投票选项
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询改用户当前决策的上一次投票选项")
    @PostMapping("/listLastDecisionOptionId")
    public TableDataInfo<Long> listLastDecisionOptionId(@RequestBody DecisionView decisionView) {
        List<Long> longs = appDecisionService.listLastDecisionOptionId(decisionView);
        return getDataTable(longs);
    }


    /**
     * 查询改用户当前决策的上一次投票选项
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询改用户当前决策的上一次投票选项")
    @PostMapping("/listLastSortOption")
    public TableDataInfo<SortOption> listLastSortOption(@RequestBody DecisionView decisionView) {
        List<SortOption> sortOptions = appDecisionService.listLastSortOption(decisionView);
        return getDataTable(sortOptions);
    }

    /**
     * 查询决策详情，附带分组，选项
     */
    @ApiOperation("查询决策详情，附带分组，选项")
    @GetMapping(value = "/{decisionId}")
    public JsonResult<DecisionView> getInfo(@PathVariable("decisionId") Long decisionId) {
        DecisionView view = appDecisionService.getDecisionViewByDecisionId(decisionId);
        DecisionOption decisionOption = new DecisionOption();
        decisionOption.setTheState(DataConstants.TheState.VALID);
        decisionOption.setDecisionId(decisionId);
        decisionOption.setBizState("2");
        List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
        view.setWaiverOption(new DecisionOption());
        if (optionList != null && !optionList.isEmpty()) {
            view.setWaiverOption(optionList.get(0));
        }
        JsonResult success = JsonResult.success(view);
        return success;
    }


    /**
     * 查询选举接货和当选人已及我的候选人
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询选举接货和当选人已及我的候选人")
    @PostMapping("/getDecisionResult")
    public JsonResult<DecisionView> getDecisionResult(@RequestBody DecisionView decisionView) {
        return JsonResult.success(appDecisionService.getDecisionResult(decisionView));
    }

    /**
     * 查询维修资金选举结果和当选人已及我的候选人
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询维修资金选举结果和当选人已及我的候选人")
    @PostMapping("/getMaintainResult")
    public JsonResult<DecisionView> getMaintainResult(@RequestBody DecisionView decisionView) {
        return JsonResult.success(appDecisionService.getMaintainResult(decisionView));
    }

    /**
     * 查询排序表决结果
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询排序表决结果")
    @PostMapping("/getSortResult")
    public JsonResult<DecisionView> getSortResult(@RequestBody DecisionView decisionView) {
        return JsonResult.success(appDecisionService.getSortResult(decisionView));
    }

    /**
     * 查询表决范围Id
     *
     * @param decisionId
     * @param idNumber
     * @return
     */
    @ApiOperation("查询表决范围Id")
    @GetMapping("/getDecisionRangeId")
    public JsonResult<Long> getDecisionRangeId(@RequestParam Long decisionId, @RequestParam String idNumber) {
        return JsonResult.success(appDecisionService.getDecisionRangeId(decisionId, idNumber));
    }

    /**
     * 查询表决范围Id
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("查询表决范围Id")
    @GetMapping("/listDecisionRangeId")
    public JsonResult<List<Long>> listDecisionRangeId(@RequestParam Long decisionId) {
        return JsonResult.success(appDecisionService.listDecisionRangeId(decisionId));
    }

    /**
     * 获取决策范围Id更改投票状态为已送达未投票
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("获取决策范围Id更改投票状态为已送达未投票")
    @PostMapping("/haveBeenSent")
    public AjaxResult haveBeenSent(@RequestBody DecisionView decisionView) {
        return AjaxResult.success(appDecisionService.haveBeenSent(decisionView));
    }

    /**
     * 获取决策范围Id更改投票状态为已送达未投票
     *
     * @param decisionOptionResponse
     * @return
     */
    @ApiOperation("获取决策范围Id更改投票状态为已送达未投票")
    @PostMapping("/listDecisionOptionResponseByDecisionResponseId")
    public TableDataInfo<DecisionOptionResponse> listDecisionOptionResponseByDecisionResponseId(@RequestBody DecisionOptionResponse decisionOptionResponse) {
        Long decisionResponseId = decisionOptionResponse.getDecisionResponseId();
        if (decisionResponseId == null) {
            throw new ServiceException("请选择决策记录");
        }
        return getDataTable(appDecisionService.listDecisionOptionResponseByDecisionResponseId(decisionResponseId));
    }

    /**
     * 查询每个选项下的其他附件
     */
    @ApiOperation("查询每个选项下的其他附件")
    @PostMapping("/listDecisionOptionFile")
    public TableDataInfo<AttachmentVo> selectOptionFile(@RequestBody AttachmentRequestVo requestVo) {
        List<AttachmentVo> ownerFiles = appDecisionService.listDecisionOptionFile(requestVo);
        return getDataTable(ownerFiles);
    }

    /**
     * 查询改用户当前决策的上一次投票选项(多议题)
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询改用户当前决策的上一次投票选项")
    @PostMapping("/manage/listLastDecisionOptionId")
    public JsonResult<Map<Long, List<Long>>> listLastDecisionManageOptionId(@RequestBody DecisionView decisionView) {
        return JsonResult.success(appDecisionService.manageListLastDecisionOptionId(decisionView));
    }

    /**
     * 获取业主决策管理表(多议题)详细信息 包含子议题选项
     */
    @ApiOperation("获取业主决策管理表(多议题)详细信息")
    @GetMapping(value = "/manage/{decisionManageId}")
    public JsonResult<DecisionManageView> getManageInfo(@PathVariable("decisionManageId") Long decisionManageId) {
        DecisionManage decisionManage = decisionManageService.getByDecisionManageId(decisionManageId);
        if (decisionManage == null) {
            return JsonResult.fail("未查询到表决信息");
        }
        DecisionManageView decisionManageView = BeanUtil.copyProperties(decisionManage, DecisionManageView.class);
        if (CollUtil.isNotEmpty(decisionManage.getDecisionList())) {
            List<DecisionView> decisionViews = new ArrayList<>();
            for (Decision decision : decisionManage.getDecisionList()) {
                DecisionView view = appDecisionService.getDecisionViewByDecisionId(decision.getDecisionId());
                DecisionOption decisionOption = new DecisionOption();
                decisionOption.setTheState(DataConstants.TheState.VALID);
                decisionOption.setDecisionId(decision.getDecisionId());
                decisionOption.setBizState("2");
                List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
                view.setWaiverOption(new DecisionOption());
                if (optionList != null && !optionList.isEmpty()) {
                    view.setWaiverOption(optionList.get(0));
                }
                decisionViews.add(view);
            }
            decisionManageView.setDecisionList(decisionViews);
        }
        return JsonResult.success(decisionManageView);
    }

    /**
     * 查询表决范围Id
     *
     * @param manageId
     * @return
     */
    @ApiOperation("查询表决范围Id")
    @GetMapping("/manage/listDecisionRangeId")
    public JsonResult<Map<Long, List<Long>>> listDecisionRangeIdByManageId(@RequestParam Long manageId) {
        return JsonResult.success(appDecisionService.listDecisionRangeIdByManageId(manageId));
    }

    /**
     * 查询维修资金选举结果和当选人已及我的候选人
     *
     * @param decisionView
     * @return
     */
    @ApiOperation("查询维修资金选举结果和当选人已及我的候选人")
    @PostMapping("/manage/getMaintainResult")
    public JsonResult<List<DecisionView>> getManageMaintainResult(@RequestBody DecisionView decisionView) {
        return JsonResult.success(appDecisionService.getManageMaintainResult(decisionView));
    }


    /**
     * 获取表决统计图表
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("获取表决统计图表")
    @GetMapping(value = "/calculationChart/{decisionId}")
    public JsonResult<DecisionChartVo> calculationChart(@PathVariable("decisionId") Long decisionId) {
        return JsonResult
                .success(decisionService.calculationChart(decisionId));
    }
}
