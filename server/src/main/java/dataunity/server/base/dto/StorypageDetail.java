package dataunity.server.base.dto;

import dataunity.core.entity.BaseEntity;
import dataunity.core.entity.Storypage;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class StorypageDetail extends Storypage {

    BaseEntity vizDetail;

}
