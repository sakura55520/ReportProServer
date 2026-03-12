package dataunity.server.base.params;

import dataunity.security.base.ResourceType;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StorypageUpdateParam extends VizUpdateParam {

    private String relId;

    private ResourceType relType;

    private String config;

}