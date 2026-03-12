package dataunity.server.base.dto;

import dataunity.core.entity.Datachart;
import dataunity.core.entity.Variable;
import dataunity.core.entity.View;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class DatachartDetail extends Datachart {

    private String parentId;

    private Double index;

    private View view;

    private List<Variable> queryVariables;

    private boolean download;

}
