package com.zhishu.autonomy.version.controller;

import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.version.api.vo.VersionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2.0/zhi2-autonomy/version")
public class VersionController {

    @Value("${git.branch:}")
    private String gitBranch;

    @Value("${git.build.time:}")
    private String buildTime;

    @Value("${git.closest.tag.name:}")
    private String closestTagName;

    @Value("${git.remote.origin.url:}")
    private String remoteOriginUrl;

    @GetMapping("")
    public JsonResult<VersionResponse> getVersionInfo() {
        VersionResponse response = new VersionResponse();
        response.setBranch(gitBranch);
        response.setBuildTime(buildTime);
        response.setTag(closestTagName);
        response.setGitName(getGitNameFromUrl(remoteOriginUrl));
        return JsonResult.success(response);
    }

    private String getGitNameFromUrl(String url) {
        if (url == null || url.isEmpty()) {
            return "";
        }
        int lastSlash = url.lastIndexOf('/');
        if (lastSlash == -1) {
            return "";
        }
        String name = url.substring(lastSlash + 1);
        if (name.endsWith(".git")) {
            name = name.substring(0, name.length() - 4);
        }
        return name;
    }
}
