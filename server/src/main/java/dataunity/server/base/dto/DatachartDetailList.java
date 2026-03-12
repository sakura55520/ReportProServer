package dataunity.server.base.dto;

import dataunity.core.entity.Datachart;
import dataunity.core.entity.Variable;
import dataunity.core.entity.View;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DatachartDetailList {

    private List<Datachart> datacharts;

    private List<View> views;

    private Map<String, List<Variable>> viewVariables;

    private List<Variable> orgVariables;

}
