package dataunity.server.base.dto;

import dataunity.security.base.PermissionInfo;
import dataunity.security.base.SubjectType;
import lombok.Data;

import java.util.List;

@Data
public class SubjectPermissions {

    private String orgId;

    private String subjectId;

    private SubjectType subjectType;

    private boolean orgOwner;

    private List<PermissionInfo> permissionInfos;

}
