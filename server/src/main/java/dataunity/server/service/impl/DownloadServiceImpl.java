/*
 * ReportX
 * <p>
 * Copyright 2021
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dataunity.server.service.impl;

import dataunity.core.base.consts.AttachmentType;
import dataunity.core.base.consts.Const;
import dataunity.core.base.consts.FileOwner;
import dataunity.core.base.exception.Exceptions;
import dataunity.core.base.exception.NotAllowedException;
import dataunity.core.common.FileUtils;
import dataunity.core.common.TaskExecutor;
import dataunity.core.common.UUIDGenerator;
import dataunity.core.entity.Download;
import dataunity.core.entity.User;
import dataunity.core.mappers.ext.DownloadMapperExt;
import dataunity.data.provider.base.DataProviderException;
import dataunity.server.base.params.DownloadCreateParam;
import dataunity.server.service.AttachmentService;
import dataunity.server.service.BaseService;
import dataunity.server.service.DownloadService;
import dataunity.server.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class DownloadServiceImpl extends BaseService implements DownloadService {

    private final DownloadMapperExt downloadMapper;

    public DownloadServiceImpl(DownloadMapperExt downloadMapper) {
        this.downloadMapper = downloadMapper;
    }

    @Override
    public void requirePermission(Download entity, int permission) {

    }

    @Override
    @Transactional
    public Download submitDownloadTask(DownloadCreateParam downloadParams) {
        return submitDownloadTask(downloadParams, getCurrentUser().getId());
    }

    @Resource
    private UserService userService;

    @Override
    public Download directDownloadExcel(DownloadCreateParam downloadParams) throws Exception {
        String downloadUser = "";
        try {
            downloadUser = getCurrentUser().getUsername();
        } catch (Exception e) {
            downloadUser = "admin";
        }

        String clientId = "";
        try {

            clientId = getCurrentUser().getId();
        } catch (Exception e) {
            User user = userService.getUserByName(downloadUser);
            clientId = user.getId();
        }
        if (downloadParams == null || downloadParams.getDownloadParams() == null) {
            return null;
        }
        final Download download = new Download();
        BeanUtils.copyProperties(downloadParams, download);
        download.setCreateTime(new Date());
        download.setId(UUIDGenerator.generate());
        download.setName(downloadParams.getFileName());
        download.setStatus((byte) 0);
        if (StringUtils.isNoneBlank(downloadParams.getMesUserName())){
            download.setCreateBy(downloadParams.getMesUserName());
        }else {
            download.setCreateBy(clientId);
        }
        downloadMapper.insert(download);

        try {
            securityManager.runAs(downloadUser);

            String fileName = downloadParams.getFileName();
            fileName = StringUtils.isEmpty(fileName) ? "download" : fileName;
            try {
                if (null == downloadParams.getDownloadType()) {
                    downloadParams.setDownloadType(AttachmentType.EXCEL);
                }
                AttachmentService attachmentService = AttachmentService.matchAttachmentService(
                    downloadParams.getDownloadType());
                File file = attachmentService.getFile(downloadParams,
                    FileUtils.withBasePath(FileOwner.DOWNLOAD.getPath()), fileName);
                download.setPath(
                    FileUtils.concatPath(FileOwner.DOWNLOAD.getPath(), file.getName()));
                download.setLastDownloadTime(new Date());
                download.setStatus((byte) 2);
                downloadMapper.updateByPrimaryKey(download);
                return download;

            } catch (Exception e) {
                log.error("Download Task execute error", e);
                download.setStatus((byte) -1);
            }
            downloadMapper.updateByPrimaryKey(download);
        } finally {
            securityManager.logoutCurrent();
        }
        Exceptions.tr(DataProviderException.class, "message.download.export.error");
        return null;
    }

    @Override
    @Transactional
    public Download submitDownloadTask(DownloadCreateParam downloadParams, String clientId) {

        if (downloadParams == null || downloadParams.getDownloadParams() == null) {
            return null;
        }
        final Download download = new Download();
        BeanUtils.copyProperties(downloadParams, download);
        download.setCreateTime(new Date());
        download.setId(UUIDGenerator.generate());
        download.setName(downloadParams.getFileName());
        download.setStatus((byte) 0);
        download.setCreateBy(clientId);
        downloadMapper.insert(download);
        requirePermission(download, Const.DOWNLOAD);
        final String downloadUser = getCurrentUser().getUsername();

        TaskExecutor.submit(() -> {

            try {
                securityManager.runAs(downloadUser);

                String fileName = downloadParams.getFileName();
                fileName = StringUtils.isEmpty(fileName) ? "download" : fileName;
                try {
                    if (null == downloadParams.getDownloadType()) {
                        downloadParams.setDownloadType(AttachmentType.EXCEL);
                    }
                    AttachmentService attachmentService = AttachmentService.matchAttachmentService(
                        downloadParams.getDownloadType());
                    File file = attachmentService.getFile(downloadParams,
                        FileUtils.withBasePath(FileOwner.DOWNLOAD.getPath()), fileName);
                    download.setPath(
                        FileUtils.concatPath(FileOwner.DOWNLOAD.getPath(), file.getName()));
                    download.setStatus((byte) 1);
                } catch (Exception e) {
                    log.error("Download Task execute error", e);
                    download.setStatus((byte) -1);
                }
                downloadMapper.updateByPrimaryKey(download);
            } finally {
                securityManager.logoutCurrent();
            }
        });
        return download;
    }

    @Override
    public List<Download> listDownloadTasks() {
        return downloadMapper.selectByCreator(getCurrentUser().getId());
    }

    @Override
    public List<Download> listDownloadTasks(String clientId) {
        return downloadMapper.selectByCreator(clientId);
    }

    @Override
    public Download downloadFile(String downloadId) {
        Download download = downloadMapper.selectByPrimaryKey(downloadId);
        if (download.getStatus() < 1) {
            Exceptions.tr(NotAllowedException.class, "message.download.not.finished");
        }
        download.setLastDownloadTime(new Date());
        download.setStatus((byte) 2);
        downloadMapper.updateByPrimaryKey(download);
        return download;
    }

}
