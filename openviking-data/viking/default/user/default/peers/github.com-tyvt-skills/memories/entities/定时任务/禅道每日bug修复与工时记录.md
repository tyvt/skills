# 禅道每日 bug 修复与工时记录
github.com-tyvt-skills 的工作日定时任务，处理禅道（ZenTao）中 tiany 账号当天解决的 bug 并补充关联任务与工时。

## 触发与数据表
- 工作日（周一至周五）00:00（Asia/Shanghai）触发。
- 涉及表：zt_bug(id,title,toTask,project,execution,module,product,openedBy,resolvedBy,resolvedDate,status)；zt_task(id,fromBug,name,project,execution,module,openedBy,assignedTo,status,left,consumed)；zt_effort(account,objectType,objectID,product,project,execution,work,date,consumed,left)。
- 代码仓库在 `D:\repository` 下（惠山二期G、苏住房G 等），用 `git log --since=D --until=D+1 --format='%ai'` 取当天最后提交时间。

## 处理规则
- 目标日 D=运行时刻前一自然日；查 resolvedBy='tiany' 且 D 当天解决的 bug（deleted=0），按 resolvedDate 升序。
- 未转任务（toTask=0）的 bug 新建关联任务（fromBug=bug.id、name=bug.title、project/execution/module 取 bug 同名、openedBy='tiany'、assignedTo=bug.openedBy、status='closed'、version=1、vision='rnd'、left=0、consumed=0）并回写 zt_bug.toTask；转前查 zt_task.fromBug 防重，已存在则复用。
- 总工时 T=8h 保底；若 D 当天最后一次 git 提交超过 18:00，T=8+(提交时刻−18:00) 小时；当天无提交则 T=8h。取所有仓库当天最晚 %ai。
- 把 T 按当天任务（bug 转出任务与已有工时行）的解决时间顺序均分，逐条微调保证合计=T；所有 consumed 必须是 0.1 整数倍（一位小数），禁止 0.53 等。
- 写 zt_effort：account='tiany'、objectType='task'、objectID=任务id、work=任务标题、date=D、consumed=分配工时、left=0、product=','+bug.product+','、project/execution 取任务同名字段；插入前按 account/objectID/date 查重，已存在则 UPDATE consumed。
- 把当天 work LIKE '提交:%' 的 zt_effort.work 改为对应任务标题。

## 写入与复核
- 走 DBX 事务会话：dbx_open_session(enable_transactions=true)→dbx_begin_transaction→单表 INSERT/UPDATE（带 JOIN 的 UPDATE 用子查询；事务内禁 CASE/SUM 等非白名单函数）→SELECT 复核→dbx_commit_transaction→dbx_close_session。
- 事务内与提交后各复核：work LIKE '提交:%' 且 date<=D 计数为 0；当天 SUM(consumed)=T；逐行确认 consumed 为一位小数；目标 bug 的 toTask>0 且任务当天有工时。
- 收尾回报新增任务数、记工时条数、最后提交时间、T、任务标题；当天无 tiany 解决的 bug 也无已填工时则回报「无需处理」且不写库。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "定时任务",
  "name": "禅道每日bug修复与工时记录",
  "source_extraction_id": "9b93de34744f4c0ab3c983494e6e4691",
  "version": 1,
  "memory_type": "entities"
}
-->