package dataunity.server.service;

import dataunity.core.base.consts.AttachmentType;
import dataunity.core.base.consts.Const;
import dataunity.core.base.exception.Exceptions;
import dataunity.core.common.Application;
import dataunity.core.common.FileUtils;
import dataunity.server.base.params.DownloadCreateParam;
import dataunity.server.service.impl.AttachmentExcelServiceImpl;
import dataunity.server.service.impl.AttachmentImageServiceImpl;
import dataunity.server.service.impl.AttachmentPdfServiceImpl;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;

import java.io.File;
import java.util.Calendar;

public interface AttachmentService {

    String SHARE_USER = "SCHEDULER_";

    static AttachmentService matchAttachmentService(AttachmentType type) {
        switch (type) {
            case EXCEL:
                return Application.getBean(AttachmentExcelServiceImpl.class);
            case IMAGE:
                return Application.getBean(AttachmentImageServiceImpl.class);
            case PDF:
                return Application.getBean(AttachmentPdfServiceImpl.class);
            default:
                Exceptions.msg("unsupported download type." + type);
                return null;
        }
    }

    File getFile(DownloadCreateParam downloadCreateParam, String path, String fileName)
        throws Exception;

    default String generateFileName(String path, String fileName, AttachmentType attachmentType) {
        path = FileUtils.withBasePath(path);
        String timeStr = DateFormatUtils.format(Calendar.getInstance(),
            Const.FILE_SUFFIX_DATE_FORMAT);
        String randomStr = RandomStringUtils.randomNumeric(3);
        fileName = fileName + "_" + timeStr + "_" + randomStr + attachmentType.getSuffix();
        return FileUtils.concatPath(path, fileName);
    }

}
