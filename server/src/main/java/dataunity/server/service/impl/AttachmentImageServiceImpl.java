package dataunity.server.service.impl;

import dataunity.core.base.consts.AttachmentType;
import dataunity.core.base.consts.ShareAuthenticationMode;
import dataunity.core.base.consts.ShareRowPermissionBy;
import dataunity.core.common.Application;
import dataunity.core.common.FileUtils;
import dataunity.core.common.WebUtils;
import dataunity.core.entity.Folder;
import dataunity.security.base.ResourceType;
import dataunity.security.manager.DataUnitySecurityManager;
import dataunity.server.base.params.DownloadCreateParam;
import dataunity.server.base.params.ShareCreateParam;
import dataunity.server.base.params.ShareToken;
import dataunity.server.base.params.ViewExecuteParam;
import dataunity.server.service.AttachmentService;
import dataunity.server.service.FolderService;
import dataunity.server.service.ShareService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Date;

@Service("imageAttachmentService")
@Slf4j
public class AttachmentImageServiceImpl implements AttachmentService {

    protected final AttachmentType attachmentType = AttachmentType.IMAGE;

    private final DataUnitySecurityManager securityManager;

    private final ShareService shareService;

    private final FolderService folderService;

    public AttachmentImageServiceImpl(DataUnitySecurityManager dataUnitySecurityManager,
        ShareService shareService, FolderService folderService) {
        this.securityManager = dataUnitySecurityManager;
        this.shareService = shareService;
        this.folderService = folderService;
    }

    @Override
    public File getFile(DownloadCreateParam downloadCreateParam, String path, String fileName)
        throws Exception {
        ViewExecuteParam viewExecuteParam = downloadCreateParam.getDownloadParams().size() > 0
            ? downloadCreateParam.getDownloadParams().get(0) : new ViewExecuteParam();
        String folderId = viewExecuteParam.getVizId();
        Folder folder = folderService.retrieve(folderId);
        ShareCreateParam shareCreateParam = new ShareCreateParam();
        shareCreateParam.setVizId(folder.getRelId());
        shareCreateParam.setVizType(ResourceType.valueOf(folder.getRelType()));
        shareCreateParam.setExpiryDate(DateUtils.addHours(new Date(), 1));
        shareCreateParam.setAuthenticationMode(ShareAuthenticationMode.NONE);
        shareCreateParam.setRowPermissionBy(ShareRowPermissionBy.CREATOR);
        ShareToken share = shareService.createShare(
            SHARE_USER + securityManager.getCurrentUser().getId(), shareCreateParam);

        String url =
            Application.getWebRootURL() + "/" + shareCreateParam.getVizType().getShareRoute() + "/"
                + share.getId() + "?eager=true&type=" + share.getAuthenticationMode();
        log.info("created share url: {} ", url);
        File target = WebUtils.screenShot2File(url, FileUtils.withBasePath(path),
            downloadCreateParam.getImageWidth());

        path = generateFileName(path, fileName, attachmentType);
        File file = new File(path);
        target.renameTo(file);
        log.info("create image file complete.");
        shareService.delete(share.getId(), false);
        return file;
    }

}
