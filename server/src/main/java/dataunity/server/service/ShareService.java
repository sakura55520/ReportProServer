package dataunity.server.service;

import dataunity.core.data.provider.Dataframe;
import dataunity.core.data.provider.StdSqlOperator;
import dataunity.core.entity.Download;
import dataunity.core.entity.Share;
import dataunity.core.mappers.ext.ShareMapperExt;
import dataunity.server.base.dto.ShareInfo;
import dataunity.server.base.params.ShareCreateParam;
import dataunity.server.base.params.ShareDownloadParam;
import dataunity.server.base.params.ShareToken;
import dataunity.server.base.params.ShareUpdateParam;
import dataunity.server.base.params.ShareVizDetail;
import dataunity.server.base.params.ViewExecuteParam;

import java.util.List;
import java.util.Set;

public interface ShareService extends BaseCRUDService<Share, ShareMapperExt> {

    ShareToken createShare(ShareCreateParam createParam);

    ShareToken createShare(String shareUser, ShareCreateParam createParam);

    ShareInfo updateShare(ShareUpdateParam updateParam);

    List<ShareInfo> listShare(String vizId);

    ShareVizDetail getShareViz(ShareToken shareToken);

    Dataframe execute(ShareToken shareToken, ViewExecuteParam executeParam) throws Exception;

    Download createDownload(String clientId, ShareDownloadParam downloadCreateParams);

    List<Download> listDownloadTask(ShareToken shareToken, String clientId);

    Download download(ShareToken shareToken, String downloadId);

    Set<StdSqlOperator> supportedStdFunctions(ShareToken shareToken, String sourceId);

}