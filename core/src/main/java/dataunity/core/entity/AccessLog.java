package dataunity.core.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class AccessLog extends BaseEntity {

    private String user;

    private String resourceType;

    private String resourceId;

    private String accessType;

    private String requestMethod;

    private String requestUri;

    private Date accessTime;

    private Integer duration;
}