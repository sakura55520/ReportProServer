package dataunity.server.service;

import dataunity.core.entity.Dashboard;
import dataunity.core.entity.Folder;
import dataunity.core.mappers.ext.DashboardMapperExt;
import dataunity.server.base.dto.DashboardBaseInfo;
import dataunity.server.base.dto.DashboardDetail;
import dataunity.server.base.params.DashboardCreateParam;
import dataunity.server.base.transfer.model.DashboardResourceModel;
import dataunity.server.base.transfer.model.DashboardTemplateModel;

import java.io.IOException;
import java.util.List;

public interface DashboardService extends VizCRUDService<Dashboard, DashboardMapperExt>,
    ResourceTransferService<Folder, DashboardResourceModel, DashboardTemplateModel, Folder> {

    List<DashboardBaseInfo> listDashboard(String orgId);

    Folder createWithFolder(DashboardCreateParam createParam);

    DashboardDetail getDashboardDetail(String dashboardId);

    Folder copyDashboard(DashboardCreateParam dashboard) throws IOException;

}