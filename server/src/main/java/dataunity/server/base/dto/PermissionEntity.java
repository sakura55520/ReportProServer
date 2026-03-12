//package dataunity.server.base.dto;
//
//import dataunity.security.base.ResourceType;
//import dataunity.security.base.RoleType;
//import lombok.Data;
//
//import javax.validation.constraints.Max;
//import javax.validation.constraints.Min;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
//
//@NotNull
//@Data
//public class PermissionEntity {
//
//    private String orgId;
//
//    private RoleType roleType;
//
//    @NotBlank
//    private String roleId;
//
//    @NotBlank
//    private ResourceType resourceType;
//
//    @NotBlank
//    private String resourceId;
//
//    @Max(16)
//    @Min(0)
//    private int permission;
//}