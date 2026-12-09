# Summary
On 2026-12-09, the assistant reported that the initial C-end and G-end baseline runs exited with Windows NTSTATUS codes -2147483645 and -1073740791 rather than compile errors, attributed them to concurrent build resource contention, and chose to rerun frontend baselines serially while backend changes proceeded.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: ...(Omitted 37347 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-e9bc8421c80b\2e569f1efee2-job_output.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 基线结果分析:
- **后端:BUILD SUCCESS** ✅(1294 源文件编译通过)
- **C 端 / G 端:异常退出**(exitCode 是 Windows NTSTATUS 崩溃码 `-2147483645`/`-1073740791`,不是编译错误——典型并发三 build 资源竞争)

这是改代码前的基线,报错属环境问题非编译错误。我串行重跑前端基线避免并发,同时后端基线已通过可以并行改后端代码。

先起 G 端基线重跑,同时改后端(DTO + Controller):
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房C"; cwdSource="workingDirectory"]
started background job bash-1f42e67fa207403a ("串行重跑 G 端基线构建")

<!-- MEMORY_FIELDS
{
  "event_name": "baseline_contention_diagnosis",
  "goal": "Diagnose build crashes",
  "summary": "On 2026-12-09, the assistant reported that the initial C-end and G-end baseline runs exited with Windows NTSTATUS codes -2147483645 and -1073740791 rather than compile errors, attributed them to concurrent build resource contention, and chose to rerun frontend baselines serially while backend changes proceeded.",
  "ranges": "43-45",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 1,
  "memory_type": "events"
}
-->