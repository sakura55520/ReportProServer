package dataunity.server.base.dto;

import dataunity.core.entity.RelWidgetWidget;
import dataunity.core.entity.Widget;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class WidgetDetail extends Widget {

    private List<String> viewIds;

    private String datachartId;

    private List<RelWidgetWidget> relations;

}
