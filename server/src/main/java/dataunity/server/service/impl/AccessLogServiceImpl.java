package dataunity.server.service.impl;

import cn.hutool.core.util.StrUtil;
import dataunity.core.common.UUIDGenerator;
import dataunity.core.entity.AccessLog;
import dataunity.core.log.AccessType;
import dataunity.core.mappers.ext.AccessLogMapperExt;
import dataunity.security.base.ResourceType;
import dataunity.server.service.AsyncAccessLogService;
import dataunity.server.service.BaseService;

import javax.annotation.PostConstruct;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.concurrent.LinkedBlockingQueue;

@Service
@Slf4j
public class AccessLogServiceImpl extends BaseService implements AsyncAccessLogService {

    private final LinkedBlockingQueue<AccessLog> logQueue = new LinkedBlockingQueue<>();

    private final Thread logThread;

    private boolean stop = false;

    @PostConstruct
    public void init() {
        if(!stop){
            accessLogService.start();
        }
    }

    public AccessLogServiceImpl(AccessLogMapperExt logMapper) {
        logThread = new Thread(() -> {
            while (!stop) {
                try {
                    AccessLog accessLog = logQueue.take();
                    logMapper.insert(accessLog);
                } catch (Exception e) {
                    log.error("access log insert error", e);
                }
            }
        });
//        logThread.start();
    }

    @Override
    public void start() {
        logThread.start();
    }

    @Override
    public AccessLog log(AccessLog log) {
        log.setId(UUIDGenerator.generate());
        logQueue.add(log);
        return log;
    }

    @Override
    public AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId, String javaMethod, String requestUri,String userName){
        return log(accessType, resourceType, resourceId, new Date(), javaMethod, requestUri ,null,userName);
    }

    @Override
    public AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId) {
        return log(accessType, resourceType, resourceId, new Date(),null);
    }

    @Override
    public AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId,
        Date accessTime,String userName) {
        return log(accessType, resourceType, resourceId, accessTime, null, null, null,userName);
    }

    @Override
    public AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId,
        Date accessTime, String requestUri, String javaMethod, Integer duration,String userName) {
        AccessLog log = new AccessLog();
        log.setUser(StrUtil.isBlank(userName) ? getCurrentUser().getUsername() : userName);
        log.setAccessType(accessType.name());
        log.setResourceType(resourceType != null ? resourceType.name() : null);
        log.setResourceId(resourceId);
        log.setAccessTime(accessTime);
        log.setRequestUri(requestUri);
        log.setRequestMethod(javaMethod);
        log.setDuration(duration);
        return log(log);
    }

    @Override
    public void stop() {
        stop = true;
    }


}
