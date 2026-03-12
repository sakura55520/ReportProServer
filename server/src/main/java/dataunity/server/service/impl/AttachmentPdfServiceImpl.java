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
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Date;

@Service("pdfAttachmentService")
@Slf4j
public class AttachmentPdfServiceImpl implements AttachmentService {

    protected final AttachmentType attachmentType = AttachmentType.PDF;

    private final DataUnitySecurityManager securityManager;

    private final ShareService shareService;

    private final FolderService folderService;

    public AttachmentPdfServiceImpl(DataUnitySecurityManager securityManager,
        ShareService shareService, FolderService folderService) {
        this.securityManager = securityManager;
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
        log.info("share url {} ", url);

        File imageFile = WebUtils.screenShot2File(url, FileUtils.withBasePath(path),
            downloadCreateParam.getImageWidth());
        File file = new File(generateFileName(path, fileName, attachmentType));
        createPDFFromImage(file.getPath(), imageFile.getPath());

        log.info("create pdf file complete.");
        imageFile.delete();
        shareService.delete(share.getId(), false);
        return file;
    }

    /**
     * 使用Apache pdfbox将图片生成pdf
     *
     * @param pdfPath
     * @param imagePath
     * @throws Exception
     */
    public void createPDFFromImage(String pdfPath, String imagePath) throws Exception {
        PDDocument doc = new PDDocument();
        PDImageXObject pdImage = PDImageXObject.createFromFile(imagePath, doc);
        float width = pdImage.getWidth();
        float height = pdImage.getHeight();
        PDPage page = new PDPage(new PDRectangle(width, height));
        doc.addPage(page);
        PDPageContentStream contents = new PDPageContentStream(doc, page);
        contents.drawImage(pdImage, 0, 0, width, height);
        contents.close();
        doc.save(pdfPath);
        doc.close();
    }
}
