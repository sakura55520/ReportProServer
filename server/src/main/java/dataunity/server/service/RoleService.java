package dataunity.server.service;

import dataunity.core.entity.Role;
import dataunity.core.entity.User;
import dataunity.core.entity.ext.UserBaseInfo;
import dataunity.core.mappers.ext.RoleMapperExt;
import dataunity.security.base.PermissionInfo;
import dataunity.security.base.ResourceType;
import dataunity.security.base.SubjectType;
import dataunity.server.base.dto.ResourcePermissions;
import dataunity.server.base.dto.SubjectPermissions;
import dataunity.server.base.dto.ViewPermission;
import dataunity.server.base.params.GrantPermissionParam;
import dataunity.server.base.params.ViewPermissionParam;

import java.util.List;
import java.util.Set;

public interface RoleService extends BaseCRUDService<Role, RoleMapperExt> {

    boolean updateUsersForRole(String roleId, Set<String> userIds);

    boolean updateRolesForUser(String userId, String orgId, Set<String> roleIds);

    Role getPerUserRole(String orgId, String userId);

    User getPerUserRoleUser(String roleId);

    List<Role> listUserRoles(String orgId, String userId);

    List<UserBaseInfo> listRoleUsers(String roleId);

    boolean grantPermission(List<PermissionInfo> permissionInfo);

    boolean grantOrgOwner(String orgId, String userId, boolean checkPermission);

    boolean revokeOrgOwner(String orgId, String userId);

    List<PermissionInfo> grantPermission(GrantPermissionParam grantPermissionParam);

    SubjectPermissions getSubjectPermissions(String orgId, SubjectType subjectType,
        String subjectId);

    ResourcePermissions getResourcePermission(String orgId, ResourceType resourceType,
        String resourceId);

    List<ViewPermission> listRoleViewPermission(String orgId, SubjectType subjectType,
        String subjectId);

    List<ViewPermission> listViewPermission(String viewId);

    boolean grantViewPermission(ViewPermissionParam viewPermissionParam);

}