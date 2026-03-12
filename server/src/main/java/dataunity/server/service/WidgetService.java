package dataunity.server.service;

import dataunity.core.entity.Widget;
import dataunity.core.mappers.WidgetMapper;
import dataunity.server.base.params.WidgetCreateParam;
import dataunity.server.base.params.WidgetUpdateParam;

import java.util.List;

public interface WidgetService extends BaseCRUDService<Widget, WidgetMapper> {

    List<Widget> createWidgets(List<WidgetCreateParam> createParams);

    boolean updateWidgets(List<WidgetUpdateParam> updateParams);

    boolean deleteWidgets(List<String> widgetIds);

}
