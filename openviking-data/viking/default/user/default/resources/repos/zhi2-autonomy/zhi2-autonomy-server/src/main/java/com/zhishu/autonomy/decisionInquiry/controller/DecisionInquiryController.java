package com.zhishu.autonomy.decisionInquiry.controller;

import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryDto;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryListDto;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryQueryDto;
import com.zhishu.autonomy.decisionInquiry.service.DecisionInquiryService;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 意愿征询主表Controller
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Api(tags = "意愿征询主表")
@RestController
@RequestMapping("/v2.0/autonomy/decisionInquiry")
public class DecisionInquiryController extends BaseController {

    @Resource
    private DecisionInquiryService decisionInquiryService;

    @ApiOperation("查询业主决策主表列表")
    @PostMapping("/page")
    @RequiresPermissions(value = "autonomy:decisionInquiry:list")
    public PageResult<DecisionInquiryListDto> page(@RequestBody DecisionInquiryQueryDto queryDto) {
        return new PageResult<>(decisionInquiryService.page(queryDto.getPageNum(), queryDto.getPageSize(), queryDto));
    }


    /**
     * 创建表决
     *
     * @param dto
     * @return
     */
    @ApiOperation("创建表决")
    @PostMapping(value = "/decision")
    public JsonResult<Long> decision(@RequestBody @Validated DecisionInquiryDto dto) {
        Long decisionId = decisionInquiryService.decision(dto);
        return JsonResult.success(decisionId);
    }
}
