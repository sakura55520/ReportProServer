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

package dataunity.server.controller;

import dataunity.core.base.annotations.SkipLogin;
import dataunity.core.base.exception.Exceptions;
import dataunity.core.common.Application;
import dataunity.security.exception.PermissionDeniedException;
import dataunity.server.base.dto.ResponseData;
import dataunity.server.base.params.LicenseChangeParam;
import dataunity.server.base.params.LicenseMessageParam;
import dataunity.server.service.LicenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.MessagingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.List;

import com.jc.license.client.model.LicenseData;
import com.jc.license.client.model.LicenseHardwareCheckModelV1;
import com.jc.license.client.model.LicenseMessage;


@Tag(name = "LicenseController")
@Slf4j
@RestController
@RequestMapping(value = "/licenses")
public class LicenseController extends BaseController {

    private final LicenseService licenseService;

    public LicenseController(LicenseService licenseService) {
        this.licenseService = licenseService;
    }

    @Operation(summary  = "Change license")
    @PostMapping("/change")
    public ResponseData change(@Validated @RequestBody LicenseChangeParam licenseChangeParam) {
        if (!Application.isInitialized()) {
            Exceptions.tr(PermissionDeniedException.class,
                "message.provider.execute.operation.denied");
        }

        licenseService.change(licenseChangeParam);
        return ResponseData.success("更换证书成功");
    }


    @Operation(summary  = "SkipLogin Change license")
    @PostMapping("/skipLoginChange")
    @SkipLogin
    public ResponseData skipLoginChange(
        @Validated @RequestBody LicenseChangeParam licenseChangeParam) {
        if (!Application.isInitialized()) {
            Exceptions.tr(PermissionDeniedException.class,
                "message.provider.execute.operation.denied");
        }

        licenseService.change(licenseChangeParam);
        return ResponseData.success("更换证书成功");
    }

    @Operation(summary  = "get license expire")
    @GetMapping("/notExpire")
    @SkipLogin
    public ResponseData<Boolean> notExpire() {
        if (!Application.isInitialized()) {
            Exceptions.tr(PermissionDeniedException.class,
                "message.provider.execute.operation.denied");
        }

        licenseService.notExpire();
        return ResponseData.success(true);
    }

    @Operation(summary  = "Get license")
    @GetMapping("/get")
    public ResponseData<LicenseData<LicenseHardwareCheckModelV1>> get()
        throws MessagingException, UnsupportedEncodingException {
        if (!Application.isInitialized()) {
            Exceptions.tr(PermissionDeniedException.class,
                "message.provider.execute.operation.denied");
        }

        return ResponseData.success(licenseService.getLicenseData());
    }

    @Operation(summary  = "Get license notices")
    @GetMapping("/notices")
    public ResponseData<LicenseMessageParam> notices() {
        if (!Application.isInitialized()) {
            Exceptions.tr(PermissionDeniedException.class,
                "message.provider.execute.operation.denied");
        }

        return ResponseData.success(licenseService.listMessages());
    }

}