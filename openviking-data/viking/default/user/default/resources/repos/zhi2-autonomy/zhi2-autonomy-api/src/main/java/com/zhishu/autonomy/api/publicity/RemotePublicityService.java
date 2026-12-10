package com.zhishu.autonomy.api.publicity;

import com.zhishu.autonomy.api.publicity.domain.PublicityDto;
import com.zhishu.autonomy.api.publicity.domain.PublicityVo;
import com.zhishu.autonomy.api.publicity.factory.RemotePublicityFallbackFactory;
import com.zhishu.common.web.domain.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        contextId = "remotePublicityService",
        value = "${feign-service.autonomy:zhi2-autonomy}",
        fallbackFactory = RemotePublicityFallbackFactory.class
)
public interface RemotePublicityService {
    /**
     * 查询公示信息
     *
     * @param publicityId
     * @return
     */
    @GetMapping("/api/autonomy/publicity/{publicityId}")
    JsonResult<PublicityVo> queryByPublicityId(@PathVariable("publicityId") Long publicityId);

    /**
     * 查询公示信息
     */
    @PostMapping("/api/autonomy/publicity/listPublicity")
    JsonResult<List<PublicityVo>> listPublicity(@RequestBody PublicityVo publicityVo);

    /**
     * 获取对应用户的表决
     */
    @PostMapping("/api/autonomy/publicity/getConclusion/{publicityType}/{relBusinessId}")
    JsonResult<String> getConclusion(@PathVariable("publicityType") String publicityType,
                                     @PathVariable("relBusinessId") Long relBusinessId);

    /**
     * 新增公示信息
     */
    @GetMapping("/api/autonomy/publicity/add")
    JsonResult<Long> add(@RequestBody PublicityDto dto);

    /**
     * 旧公示撤销
     */
    @GetMapping("/api/autonomy/publicity/updateOldToCancel")
    JsonResult<Boolean> updateOldToCancel(@RequestParam(value = "oldPublicityId") Long oldPublicityId);
}
