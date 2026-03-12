package dataunity.server.service;

import dataunity.core.entity.Datachart;
import dataunity.core.entity.Folder;
import dataunity.core.mappers.ext.DatachartMapperExt;
import dataunity.server.base.dto.DatachartDetail;
import dataunity.server.base.params.BaseCreateParam;
import dataunity.server.base.transfer.model.DatachartResourceModel;
import dataunity.server.base.transfer.model.DatachartTemplateModel;

public interface DatachartService extends VizCRUDService<Datachart, DatachartMapperExt>,
    ResourceTransferService<Folder, DatachartResourceModel, DatachartTemplateModel, Folder> {

    DatachartDetail getDatachartDetail(String datachartId);

    Folder createWithFolder(BaseCreateParam createParam);
}
