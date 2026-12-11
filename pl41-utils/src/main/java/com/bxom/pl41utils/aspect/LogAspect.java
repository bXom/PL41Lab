package com.bxom.pl41utils.aspect;

import com.alibaba.fastjson2.JSON;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.enums.OperateType;
import com.bxom.pl41utils.feign.mysql.SysOperLogInter;
import com.bxom.pl41utils.models.SysOperLog;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.text.Convert;
import com.bxom.pl41utils.tools.ExceptionUtil;
import com.bxom.pl41utils.tools.ServletTools;
import com.bxom.pl41utils.tools.StringTools;
import com.bxom.pl41utils.tools.ip.IpTools;
import com.bxom.pl41utils.tools.uuid.IdTools;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.NamedThreadLocal;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class LogAspect implements Ordered {
    private final SysOperLogInter sysOperLogInter;
    private static final ThreadLocal<Long> TIME_THREADLOCAL = new NamedThreadLocal<Long>("Cost Time");

    /**
     * 处理请求前执行
     */
    @Before(value = "@annotation(logAnno)")
    public void doBefore(JoinPoint joinPoint, LogAnno logAnno) {
        TIME_THREADLOCAL.set(System.currentTimeMillis());
    }

    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @AfterReturning(pointcut = "@annotation(logAnno)", returning = "result", argNames = "joinPoint,logAnno,result")
    public void doAfterReturning(JoinPoint joinPoint, LogAnno logAnno, Object result) {
        handleLog(joinPoint, logAnno, result, null);
    }

    /**
     * 抛异常后执行
     *
     * @param joinPoint 切点
     */
    @AfterThrowing(value = "@annotation(logAnno)", throwing = "exception", argNames = "joinPoint,logAnno,exception")
    public void doAfterThrowing(JoinPoint joinPoint, LogAnno logAnno, Exception exception) {
        handleLog(joinPoint, logAnno, null, exception);
    }

    public void handleLog(final JoinPoint joinPoint, LogAnno logAnno, Object result, final Exception exception) {
        try {
            // 获取方法名称
            OperateType operateType = logAnno.operateType();
            String title = logAnno.title();
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            String func = className + "." + methodName + "()";
            String method = ServletTools.getRequest().getMethod();
            String ip = IpTools.getIpAddr();
            String url = StringTools.substring(ServletTools.getRequest().getRequestURI(), 0, 255);
            long cost = System.currentTimeMillis() - TIME_THREADLOCAL.get();
            User auth = null;
            for (Object arg : joinPoint.getArgs()) {
                if (arg instanceof User) auth = (User) arg;
            }
            String createBy = auth == null ? "-" : (StringTools.isEmpty(auth.getUuid()) ? "-" : auth.getUuid());
            SysOperLog sysOperLog = new SysOperLog().withUuid(IdTools.simpleUUID()).withTitle(title)
                    .withOperateType(operateType.name()).withFunc(func).withRequestMethod(method)
                    .withOperUrl(url).withOperIp(ip)
                    .withOperParam(StringTools.substring(JSON.toJSONString(joinPoint.getArgs()), 0, 2000))
                    .withJsonResult(StringTools.substring(JSON.toJSONString(result), 0, 2000))
                    .withCostTime(cost).withCreateBy(createBy).withUpdateBy(createBy);
            if (exception != null) {
                sysOperLog.withErrorMsg(StringTools.substring(
                        Convert.toStr(exception.getMessage(), ExceptionUtil.getExceptionMessage(exception)), 0, 2000));
            }
            saveSysLog(sysOperLog);
        } finally {
            TIME_THREADLOCAL.remove();
        }
    }

    public void saveSysLog(SysOperLog sysOperLog) {
        sysOperLogInter.insert(sysOperLog);
    }

    /**
     * Get the order value of this object.
     * <p>Higher values are interpreted as lower priority. As a consequence,
     * the object with the lowest value has the highest priority (somewhat
     * analogous to Servlet {@code load-on-startup} values).
     * <p>Same order values will result in arbitrary sort positions for the
     * affected objects.
     *
     * @return the order value
     * @see #HIGHEST_PRECEDENCE
     * @see #LOWEST_PRECEDENCE
     */
    @Override
    public int getOrder() {
        return 0;
    }
}
