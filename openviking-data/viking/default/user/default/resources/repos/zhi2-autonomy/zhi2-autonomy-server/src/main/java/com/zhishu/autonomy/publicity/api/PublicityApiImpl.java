package com.zhishu.autonomy.publicity.api;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zhishu.autonomy.api.publicity.RemotePublicityService;
import com.zhishu.autonomy.api.publicity.domain.PublicityDto;
import com.zhishu.autonomy.api.publicity.domain.PublicityVo;
import com.zhishu.autonomy.app.utils.StringUtils;
import com.zhishu.autonomy.publicity.constant.PublicityState;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.constant.FlowableConstants;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Api(tags = "Api接口：公示接口")
public class PublicityApiImpl implements RemotePublicityService {
    @Autowired
    private PublicityService publicityService;

    /**
     * 查询公示信息
     *
     * @param publicityId
     * @return
     */
    @ApiOperation("根据id查询公示")
    @Override
    public JsonResult<PublicityVo> queryByPublicityId(Long publicityId) {
        Publicity publicity = publicityService.getByPublicityId(publicityId);
        PublicityVo publicityVo = BeanUtil.copyProperties(publicity, PublicityVo.class);
        return JsonResult.success(publicityVo);
    }

    @Override
    public JsonResult<List<PublicityVo>> listPublicity(PublicityVo publicityVo) {
        List<Publicity> list = publicityService.list(new LambdaQueryWrapper<Publicity>()
                .eq(Publicity::getRelBusinessCode, publicityVo.getRelBusinessCode())
                .eq(Publicity::getTheState, DataConstants.TheState.VALID));
        return JsonResult.success(BeanUtil.copyToList(list, PublicityVo.class));
    }


    @Override
    public JsonResult<String> getConclusion(String publicityType, Long relBusinessId) {
        Publicity publicity = new Publicity();
        publicity.setPublicityType(publicityType);
        publicity.setRelBusinessId(relBusinessId);
        List<Publicity> list = publicityService.list(publicity);

        for(Publicity item : list){
            if(StringUtils.isNotBlank(item.getBizState())
                    && !PublicityState.CANCEL.equals(item.getPublicityState())
                    && StringUtils.isNotBlank(item.getPublicityConclusion())){
                return JsonResult.success("",item.getPublicityConclusion());
            }
        }
        return JsonResult.success();
    }

    @Override
    public JsonResult<Long> add(PublicityDto dto) {
        Publicity publicity = new Publicity();
        BeanUtil.copyProperties(dto, publicity);
        return JsonResult.success(publicityService.add(publicity));
    }

    @Override
    public JsonResult<Boolean> updateOldToCancel(Long oldPublicityId) {
        Publicity publicity = publicityService.getByPublicityId(oldPublicityId);
        if(publicity != null && DataConstants.TheState.VALID.equals(publicity.getTheState())) {
            publicity.setBizState(FlowableConstants.BizState.TERMINATION);
            publicity.setPublicityState(PublicityState.CANCEL);
            publicity.setUpdateUser(SecurityUtils.getUsername());
            publicity.setUpdateTime(DateUtils.getNowDate());
            return JsonResult.success(publicityService.updateById(publicity));
        }
        return JsonResult.success(Boolean.TRUE);
    }
}
