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

import com.google.gson.reflect.TypeToken;
import com.jc.license.client.exceptions.LicenseException;
import com.jc.license.client.model.License;
import com.jc.license.client.model.LicenseData;
import com.jc.license.client.model.LicenseHardwareCheckModelV1;
import com.jc.license.client.model.LicenseMessage;
import dataunity.core.base.exception.Exceptions;
import dataunity.security.exception.LicenseExpireException;
import dataunity.server.base.params.LicenseChangeParam;
import dataunity.server.base.params.LicenseMessageParam;
import dataunity.server.service.BaseService;
import dataunity.server.service.LicenseService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

import static com.jc.license.client.service.LicenseCryptService.getPublicKey;
import static com.jc.license.client.service.LicenseService.checkBaseLicenseStatus;
import static com.jc.license.client.service.LicenseService.checkHardware;
import static com.jc.license.client.service.LicenseService.extractLicenseData;
import static com.jc.license.client.service.LicenseService.isExpire;
import static com.jc.license.client.service.LicenseService.parseLicenseCode;
import static com.jc.license.client.service.LicenseService.verifyContent;
import static com.jc.license.client.service.LicenseService.verifySign;
import static com.jc.license.client.utils.DateTimeUtils.format;
import static com.jc.license.client.utils.DateTimeUtils.formatTime;

@Service
@Slf4j
public class LicenseServiceImpl extends BaseService implements LicenseService {

    @Value("${dataunity.license.path:reportx.license}")
    private String path;

//    private static final PublicKey publicKey;
//
//    static {
//        try {
//            publicKey = getPublicKey();
//        } catch (LicenseException e) {
//            throw new RuntimeException(e);
//        }
//    }

    @Override
    public LicenseData<LicenseHardwareCheckModelV1> getLicenseData() {
        Type type = new TypeToken<LicenseData<LicenseHardwareCheckModelV1>>() {
        }.getType();
        return com.jc.license.client.service.LicenseService.getLicenseData(path, type);
    }

    @Override
    public LicenseMessageParam listMessages() {
        LicenseMessageParam param = new LicenseMessageParam();

        LicenseData<LicenseHardwareCheckModelV1> content = getLicenseData();
        List<LicenseMessage> messages = new ArrayList<>();
        param.setMessages(messages);

        String c = "授权给：" + content.getSubject();
        messages.add(new LicenseMessage(c));

        String i = content.getInfo();
        if (StringUtils.isNoneEmpty(i)) {
            messages.add(new LicenseMessage(i));
        }

        String e = "授权期限：" + format(content.getNotAfter().getTime());
        messages.add(new LicenseMessage(e));

        long time = System.currentTimeMillis();
        long expire = content.getNotAfter().getTime();
        if (isExpire(content)) {
            param.setWillExpire(true);
            messages.add(new LicenseMessage("授权已过期"));
        } else if ((expire - time) < 1000 * 3600L * 24 * 7) {
            param.setWillExpire(true);
            messages.add(new LicenseMessage("授权将在" + formatTime(expire - time) + "内过期"));
        }
        return param;
    }

    @Override
    public void valid(String licenseCode) {
        licenseCode = licenseCode.trim();
        License license = null;
        try {
            license = parseLicenseCode(licenseCode);
            verifySign(license.getDocument(), license.getSignature());
            verifyContent(license.getDocument());
        } catch (LicenseException e) {
            Exceptions.msg(e.getMessage());
        }
        if (license == null) {
            Exceptions.msg("证书验证失败");
        }
        try {
            Type type = new TypeToken<LicenseData<LicenseHardwareCheckModelV1>>() {
            }.getType();

            LicenseData<LicenseHardwareCheckModelV1> licenseData = extractLicenseData(
                license.getDocument(), type);
            checkBaseLicenseStatus(licenseData);
            checkHardware(licenseData.getExtra());
        } catch (LicenseException e) {
            Exceptions.msg(e.getMessage());
        }
    }


    @Override
    public void notExpire() {
        try {
//            valid(new String(Files.readAllBytes(Paths.get(path))));
        } catch (Exception e) {
            e.printStackTrace();
            Exceptions.tr(LicenseExpireException.class, "证书验证失败或已过期");
        }
    }


    @Override
    public void change(LicenseChangeParam licenseChangeParam) {
        valid(licenseChangeParam.getLicense());

        try {
            File d = new File(path);
            d.delete();
        } catch (Exception e) {
        }
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path, true));
            writer.write(licenseChangeParam.getLicense());
            writer.close();
        } catch (Exception e) {
            log.info("写入证书文件失败", e);
            Exceptions.msg("写入证书文件失败");
        }
    }
}
