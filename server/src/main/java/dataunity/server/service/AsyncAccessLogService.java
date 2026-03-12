package dataunity.server.service;

import dataunity.core.entity.AccessLog;
import dataunity.core.log.AccessType;
import dataunity.security.base.ResourceType;

import java.util.Date;

public interface AsyncAccessLogService {

    void start();

    AccessLog log(AccessLog log);

    AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId, String javaMethod, String requestUri,String userName);

    AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId);

    AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId,
        Date accessTime,String userName);

    AccessLog log(AccessType accessType, ResourceType resourceType, String resourceId,
        Date accessTime, String requestURI, String javaMethod, Integer duration,String userName);

    void stop();

}