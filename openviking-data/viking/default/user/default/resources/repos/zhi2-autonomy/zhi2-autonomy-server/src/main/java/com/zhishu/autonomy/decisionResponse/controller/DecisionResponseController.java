package com.zhishu.autonomy.decisionResponse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseImportVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseManageVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseVo;
import com.zhishu.autonomy.decisionResponse.service.DecisionResponseService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.domain.AjaxResult;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 决策记录Controller
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Api(tags = "决策记录")
@RestController
@RequestMapping("/v2.0/autonomy/decisionResponse")
public class DecisionResponseController extends BaseController {

    @Autowired
    private DecisionResponseService decisionResponseService;

    /**
     * 查询决策记录列表
     */
    @ApiOperation("查询决策记录列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionResponse> page(DecisionResponse decisionResponse) {
        startPage();
        List<DecisionResponse> list = decisionResponseService.list(decisionResponse);
        return getDataTable(list);
    }

    /**
     * 导出决策记录列表
     */
    @ApiOperation("导出决策记录列表")
    @Log(title = "决策记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionResponse decisionResponse) throws IOException {
        List<DecisionResponse> list = decisionResponseService.list(decisionResponse);
        ExcelUtil<DecisionResponse> util = new ExcelUtil<DecisionResponse>(DecisionResponse.class, new DictProviderImpl());
        util.exportExcel(response, list, "决策记录数据");
    }

    /**
     * 获取决策记录详细信息
     */
    @ApiOperation("获取决策记录详细信息")
    @GetMapping(value = "/{decisionResponseId}")
    public JsonResult<DecisionResponse> getInfo(@PathVariable("decisionResponseId") Long decisionResponseId) {
        return JsonResult
                .success(decisionResponseService.getByDecisionResponseId(decisionResponseId));
    }

    /**
     * 获取决策记录详细信息(h5)
     */
    @ApiOperation("获取决策记录详细信息(h5)")
    @GetMapping(value = "/app/{decisionResponseId}")
    public JsonResult<DecisionResponseVo> getInfoForApp(@PathVariable("decisionResponseId") Long decisionResponseId) {
        return JsonResult
                .success(decisionResponseService.getInfoForApp(decisionResponseId));
    }

    /**
     * 新增决策记录
     */
    @ApiOperation("新增决策记录")
    @Log(title = "决策记录", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionResponse decisionResponse) {

        if(StrUtil.isBlank(decisionResponse.getDecisionPlayerIdNumber())) {
            //获取当前登录人身份证信息
            UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
            Map<String, String> extensions = userLoginInfo.getExtensions();
            if (CollUtil.isEmpty(extensions)) {
                throw new ServiceException("获取当前登录人信息失败!");
            }
            String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
//            if(StrUtil.isEmpty(idNumber)){
//                throw new ServiceException("获取当前登录人身份证信息失败!");
//            }
            decisionResponse.setDecisionPlayerIdNumber(idNumber);
        }
        decisionResponseService.add(decisionResponse);
        return JsonResult.success(decisionResponse.getDecisionResponseId());
    }

    /**
     * 修改决策记录
     */
    @ApiOperation("修改决策记录")
    @Log(title = "决策记录", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionResponse decisionResponse) {
        return toAjax(decisionResponseService.update(decisionResponse));
    }

    /**
     * 删除决策记录
     */
    @ApiOperation("删除决策记录")
    @Log(title = "决策记录", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{decisionResponseIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] decisionResponseIds) {
        return toAjax(decisionResponseService.deleteByDecisionResponseIds(decisionResponseIds));
    }

    /**
     * 投票记录导入
     */
    @ApiOperation("投票记录导入")
    @Log(title = "投票记录导入", businessType = BusinessType.IMPORT)
    //    @PreAuthorize(hasPermi = "system:houseinfo:import")
    @PostMapping("/importDecisionResponse")
    public AjaxResult importDecisionResponse(MultipartFile file, String decisionCode) throws Exception {
        Assert.notNull(decisionCode, "决策编号不能为空");

        List<DecisionResponseImportVo> importVos = new ArrayList<>();
        ExcelUtil<DecisionResponseImportVo> util = new ExcelUtil<>(DecisionResponseImportVo.class);
        importVos = util.importExcel(file.getInputStream());
        decisionResponseService.importDecisionResponse(importVos, decisionCode);
        return AjaxResult.success();
    }

    /**
     * 新增决策记录 多议题
     */
    @ApiOperation("新增决策记录 多议题")
    @Log(title = "决策记录", businessType = BusinessType.INSERT)
    @PostMapping("/manage")
    public JsonResult addManage(@RequestBody DecisionResponseManageVo decisionResponseManageVo) {
        decisionResponseService.addManage(decisionResponseManageVo);
        return JsonResult.success();
    }

    /**
     * 修改决策记录 多议题
     */
    @ApiOperation("修改决策记录 多议题")
    @Log(title = "决策记录", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/manage", headers = "zs-method=put")
    public JsonResult updateManage(@RequestBody DecisionResponseManageVo decisionResponseManageVo) {
        decisionResponseService.updateManage(decisionResponseManageVo);
        return JsonResult.success();
    }
}
