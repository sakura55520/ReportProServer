package dataunity.server.config;

import dataunity.core.entity.BaseEntity;
import dataunity.core.log.AccessType;
import dataunity.security.base.ResourceType;
import dataunity.server.service.AsyncAccessLogService;

import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class AccessLogAdvice {

    private final AsyncAccessLogService logService;

    public AccessLogAdvice(AsyncAccessLogService logService) {
        this.logService = logService;
    }

    @Before(value = "execution(* dataunity.core.mappers..*.selectByPrimaryKey(java.lang.String)) && args(id)")
    public void selectByPrimaryKey(JoinPoint jp, String id) {
        MethodSignature signature = (MethodSignature) jp.getSignature();
        String requestURI = getCurrentRequestURI();
        String javaMethod = signature.getName();
        String userName = getCurrentMesUserName();
        log(AccessType.READ, id, requestURI, javaMethod, signature.getReturnType(),userName);
    }

    @Before(value = "execution(* dataunity.core.mappers..*.deleteByPrimaryKey(java.lang.String)) && args(id)")
    public void deleteByPrimaryKey(JoinPoint jp, String id) {
        MethodSignature signature = (MethodSignature) jp.getSignature();
        String typeName = signature.getDeclaringTypeName();
        String javaMethod = signature.getName();
        String requestUri = getCurrentRequestURI();
        String userName = getCurrentMesUserName();
        log(AccessType.DELETE, id, typeName.replace("Mapper", "").replace("Ext", ""), requestUri, javaMethod,userName);
    }

    @Before(value = "execution(* dataunity.core.mappers..*.insert(dataunity.core.entity.BaseEntity)) && args(entity)")
    public void insert(JoinPoint jp, BaseEntity entity) {
        String requestURI = getCurrentRequestURI();
        MethodSignature signature = (MethodSignature) jp.getSignature();
        String javaMethod = signature.getName();
        String userName = getCurrentMesUserName();
        log(AccessType.CREATE, entity.getId(), requestURI, javaMethod, entity.getClass(),userName);
    }

    @Before(value = "execution(* dataunity.core.mappers..*.updateByPrimaryKey*(dataunity.core.entity.BaseEntity)) && args(entity)")
    public void updateByPrimaryKey(JoinPoint jp, BaseEntity entity) {
        String requestURI = getCurrentRequestURI();
        MethodSignature signature = (MethodSignature) jp.getSignature();
        String javaMethod = signature.getName();
        String userName = getCurrentMesUserName();
        log(AccessType.UPDATE, entity.getId(), requestURI, javaMethod, entity.getClass(),userName);
    }

    private void log(AccessType accessType, String id,  String requestURI, String javaMethod, Class<?> clz,String userName) {
        try {
            logService.log(accessType, getResourceType(clz), id, new Date(), requestURI, javaMethod,  null,userName);
        } catch (Exception ignored) {
        }
    }


    private void log(AccessType accessType, String id, Class<?> clz) {
        try {
            logService.log(accessType, getResourceType(clz), id);
        } catch (Exception ignored) {
        }
    }


    private void log(AccessType accessType, String id, String name, String requestUri, String javaMethod,String userName) {
        try {
            logService.log(accessType, ResourceType.valueOf(name.toUpperCase()), id, requestUri, javaMethod,userName);
        } catch (Exception ignored) {
        }
    }

    // 获取当前请求的路径
    private String getCurrentRequestURI() {
        HttpServletRequest request = getCurrentHttpRequest();
        return (request != null) ? request.getRequestURI() : "";
    }

    // 获取当前请求的路径
    private String getCurrentMesUserName() {
        HttpServletRequest request = getCurrentHttpRequest();
        return (request != null) ? request.getParameter("mesUserName") : null;
    }

    // 辅助方法：获取当前的 HttpServletRequest
    private HttpServletRequest getCurrentHttpRequest() {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes) {
            return ((ServletRequestAttributes) requestAttributes).getRequest();
        }
        return null;
    }

    private ResourceType getResourceType(Class<?> clz) {
        try {
            return ResourceType.valueOf(clz.getSimpleName().toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }

}
