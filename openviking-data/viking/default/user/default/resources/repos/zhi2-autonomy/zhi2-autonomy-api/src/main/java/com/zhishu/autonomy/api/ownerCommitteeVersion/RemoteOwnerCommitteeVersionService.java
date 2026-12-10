package com.zhishu.autonomy.api.ownerCommitteeVersion;

import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionApiVo;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionStatisticsDto;
import com.zhishu.autonomy.api.ownerCommitteeVersion.factory.RemoteOwnerCommitteeVersionFallbackFactory;
import com.zhishu.common.web.domain.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        contextId = "remoteOwnerCommitteeVersionService",
        value = "${feign-service.autonomy:zhi2-autonomy}",
        fallbackFactory = RemoteOwnerCommitteeVersionFallbackFactory.class
)
public interface RemoteOwnerCommitteeVersionService {

    @GetMapping("/v2.0/autonomy/ownerCommitteeLog/countByRegionCode/{region}")
    JsonResult<List<OwnerCommitteeVersionStatisticsDto>> countByRegionCode(@PathVariable("region") String region);

    @GetMapping("/v2.0/autonomy/ownerCommitteeLog/queryOwnerCommitteeVersionListByComplexId/{complexId}")
    JsonResult<List<OwnerCommitteeVersionApiVo>> queryOwnerCommitteeVersionListByComplexId(@PathVariable("complexId") Long complexId, @RequestParam("businessType") String businessType);

    @PostMapping("/v2.0/autonomy/ownerCommitteeLog/countByComplexIdList")
    JsonResult<OwnerCommitteeVersionStatisticsDto> countByComplexIdList(@RequestBody List<Long> complexIdList);
}
