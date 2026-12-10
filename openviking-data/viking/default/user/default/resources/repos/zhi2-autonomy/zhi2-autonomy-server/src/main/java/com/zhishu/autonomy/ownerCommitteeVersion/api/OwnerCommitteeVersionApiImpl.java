package com.zhishu.autonomy.ownerCommitteeVersion.api;

import com.zhishu.autonomy.api.ownerCommitteeVersion.RemoteOwnerCommitteeVersionService;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionApiVo;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionStatisticsDto;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.common.web.domain.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Api(tags = "Api接口：业委会")
@RestController
@RequestMapping
public class OwnerCommitteeVersionApiImpl implements RemoteOwnerCommitteeVersionService {

    @Autowired
    OwnerCommitteeVersionService ownerCommitteeVersionService;

    @Override
    @ApiOperation("大屏业委会/物管会统计")
    public JsonResult<List<OwnerCommitteeVersionStatisticsDto>> countByRegionCode(String region) {
        return JsonResult.success(ownerCommitteeVersionService.countByRegionCode(region));
    }

    @Override
    @ApiOperation("通过物业ID获取业主委员会信息")
    public JsonResult<List<OwnerCommitteeVersionApiVo>> queryOwnerCommitteeVersionListByComplexId(Long complexId, String businessType) {
        return JsonResult.success(ownerCommitteeVersionService.queryOwnerCommitteeVersionListByComplexId(complexId, businessType));
    }

    @Override
    public JsonResult<OwnerCommitteeVersionStatisticsDto> countByComplexIdList(List<Long> complexIdList) {
        return JsonResult.success(ownerCommitteeVersionService.countByComplexIdList(complexIdList));
    }
}
