package dataunity.security.manager;

import dataunity.core.entity.User;
import dataunity.security.base.PasswordToken;
import dataunity.security.base.Permission;
import dataunity.security.exception.AuthException;
import dataunity.security.exception.PermissionDeniedException;

public interface DataUnitySecurityManager {

    void login(PasswordToken token) throws AuthException;

    boolean validateUser(String username, String password) throws AuthException;

    String login(String jwtToken) throws AuthException;

    void logoutCurrent();

    boolean isAuthenticated();

    void requireAllPermissions(Permission... permission) throws PermissionDeniedException;

    void requireAnyPermission(Permission... permissions) throws PermissionDeniedException;

    void requireOrgOwner(String orgId) throws PermissionDeniedException;

    boolean isOrgOwner(String orgId);

    boolean hasPermission(Permission... permission);

    User getCurrentUser();

    void runAs(String userNameOrEmail);

    void releaseRunAs();

}