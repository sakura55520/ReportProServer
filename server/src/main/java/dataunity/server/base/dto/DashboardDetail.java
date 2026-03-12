package dataunity.server.base.dto;

import dataunity.core.entity.Dashboard;
import dataunity.core.entity.Datachart;
import dataunity.core.entity.Variable;
import dataunity.core.entity.View;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class DashboardDetail extends Dashboard {

    private String parentId;

    private Double index;

    private String config;

    private List<WidgetDetail> widgets;

    private List<View> views;

    private List<Datachart> datacharts;

    private List<Variable> queryVariables;

    private boolean download;
}