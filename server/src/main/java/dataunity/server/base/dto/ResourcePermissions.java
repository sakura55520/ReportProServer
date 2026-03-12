package dataunity.server.base.dto;

import dataunity.security.base.PermissionInfo;
import dataunity.security.base.ResourceType;
import lombok.Data;

import java.util.List;

@Data
public class ResourcePermissions {

    private String orgId;

    private ResourceType resourceType;

    private String resourceId;

    private List<PermissionInfo> userPermissions;

    private List<PermissionInfo> rolePermissions;

}
