package dataunity.server.service;

import dataunity.core.entity.Dashboard;
import dataunity.core.entity.Datachart;
import dataunity.core.entity.Download;
import dataunity.core.entity.Folder;
import dataunity.core.entity.Storyboard;
import dataunity.core.entity.Storypage;
import dataunity.security.base.ResourceType;
import dataunity.server.base.dto.DashboardDetail;
import dataunity.server.base.dto.DatachartDetail;
import dataunity.server.base.dto.DatachartDetailList;
import dataunity.server.base.dto.StoryboardDetail;
import dataunity.server.base.dto.StorypageDetail;
import dataunity.server.base.params.DashboardCreateParam;
import dataunity.server.base.params.DashboardUpdateParam;
import dataunity.server.base.params.DatachartCreateParam;
import dataunity.server.base.params.DatachartUpdateParam;
import dataunity.server.base.params.FolderCreateParam;
import dataunity.server.base.params.FolderUpdateParam;
import dataunity.server.base.params.StoryboardBaseUpdateParam;
import dataunity.server.base.params.StoryboardCreateParam;
import dataunity.server.base.params.StoryboardUpdateParam;
import dataunity.server.base.params.StorypageCreateParam;
import dataunity.server.base.params.StorypageUpdateParam;
import dataunity.server.base.transfer.DashboardTemplateParam;
import dataunity.server.base.transfer.DatachartTemplateParam;
import dataunity.server.base.transfer.ImportStrategy;
import dataunity.server.base.transfer.ResourceTransferParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public interface VizService {

    boolean checkName(String orgId, String name, String parentId, ResourceType vizType);

    Folder createDatachart(DatachartCreateParam createParam);

    Folder createDashboard(DashboardCreateParam createParam);

    Storypage createStorypage(StorypageCreateParam createParam);

    Storyboard createStoryboard(StoryboardCreateParam createParam);

    DatachartDetail getDatachart(String datachartId);

    DatachartDetailList getDatacharts(Set<String> datachartIds);

    DashboardDetail getDashboard(String dashboardId);

    StorypageDetail getStorypage(String storypageId);

    List<Storypage> listStorypages(String storyboardId);

    StoryboardDetail getStoryboard(String storyboardId);

    boolean updateDatachart(DatachartUpdateParam updateParam);

    boolean updateDashboard(DashboardUpdateParam updateParam);

    boolean updateStorypage(StorypageUpdateParam updateParam);

    boolean updateStoryboard(StoryboardUpdateParam updateParam);

    boolean deleteDatachart(String datachartId, boolean archive);

    boolean deleteDashboard(String dashboardId, boolean archive);

    Folder copyDashboard(DashboardCreateParam createParam) throws IOException;

    boolean deleteStorypage(String storypageId);

    boolean deleteStoryboard(String storyboardId, boolean archive);

    List<Datachart> listArchivedDatachart(String orgId);

    List<Dashboard> listArchivedDashboard(String orgId);

    List<Storyboard> listArchivedStoryboard(String orgId);

    boolean unarchiveViz(String vizId, ResourceType vizType, String newName, String parentId,
        double index);

    List<Folder> listViz(String orgId);

    Folder createFolder(FolderCreateParam createParam);

    boolean updateFolder(FolderUpdateParam updateParam);

    boolean deleteFolder(String folderId);

    List<Storyboard> listStoryboards(String orgId);

    boolean publish(ResourceType resourceType, String vizId);

    boolean unpublish(ResourceType resourceType, String vizId);

    String getChartConfigByVizId(ResourceType resourceType, String vizId);

    Download exportResource(ResourceTransferParam transferParam) throws IOException;

    boolean importResource(MultipartFile file, ImportStrategy importStrategy, String orgId)
        throws IOException;

    Download exportDatachartTemplate(DatachartTemplateParam templateModel);

    Download exportDashboardTemplate(DashboardTemplateParam templateModel);

    Folder importVizTemplate(MultipartFile file, String orgId, String parentId, String name)
        throws Exception;

    boolean updateStoryboardBase(StoryboardBaseUpdateParam updateParam);
}
