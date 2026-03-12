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

import dataunity.core.entity.OrgSettings;
import dataunity.core.entity.UserSettings;
import dataunity.server.base.dto.ResponseData;
import dataunity.server.base.params.OrgSettingsCreateParam;
import dataunity.server.base.params.OrgSettingsUpdateParam;
import dataunity.server.base.params.UserSettingsCreateParam;
import dataunity.server.base.params.UserSettingsUpdateParam;
import dataunity.server.service.OrgSettingService;
import dataunity.server.service.UserSettingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = SettingController.PER_PATH)
@Slf4j
@RestController
@RequestMapping(value = SettingController.PER_PATH)
public class SettingController extends BaseController {

    public static final String PER_PATH = "/settings";

    private final OrgSettingService orgSettingService;

    private final UserSettingService userSettingService;

    public SettingController(OrgSettingService orgSettingService,
        UserSettingService userSettingService) {
        this.orgSettingService = orgSettingService;
        this.userSettingService = userSettingService;
    }

    @Operation(summary  = "list user settings")
    @GetMapping(value = "/user")
    public ResponseData<List<UserSettings>> listUserSettings() {
        return ResponseData.success(userSettingService.listUserSettings());
    }

    @Operation(summary  = "create a user setting")
    @PostMapping(value = "/user")
    public ResponseData<UserSettings> createUserSetting(
        @Validated @RequestBody UserSettingsCreateParam createParam) {
        return ResponseData.success(userSettingService.create(createParam));
    }

    @Operation(summary  = "update a user setting")
    @PutMapping(value = "/user/{id}")
    public ResponseData<Boolean> updateUserSetting(@PathVariable String id,
        @Validated @RequestBody UserSettingsUpdateParam updateParam) {
        return ResponseData.success(userSettingService.update(updateParam));
    }

    @Operation(summary  = "delete a user setting")
    @DeleteMapping(value = "/user/{id}")
    public ResponseData<Boolean> deleteUserSetting(@PathVariable String id) {
        return ResponseData.success(userSettingService.delete(id));
    }

    @Operation(summary  = "list org settings")
    @GetMapping(value = "/org/{orgId}")
    public ResponseData<List<OrgSettings>> listOrgSettings(@PathVariable String orgId) {
        checkBlank(orgId, "orgId");
        return ResponseData.success(orgSettingService.listOrgSettings(orgId));
    }

    @Operation(summary  = "create a org setting")
    @PostMapping(value = "/org")
    public ResponseData<OrgSettings> createOrgSetting(
        @Validated @RequestBody OrgSettingsCreateParam createParam) {
        return ResponseData.success(orgSettingService.create(createParam));
    }

    @Operation(summary  = "update a org setting")
    @PutMapping(value = "/org/{id}")
    public ResponseData<Boolean> updateOrgSetting(@PathVariable String id,
        @Validated @RequestBody OrgSettingsUpdateParam updateParam) {
        return ResponseData.success(orgSettingService.update(updateParam));
    }

    @Operation(summary  = "delete a org setting")
    @DeleteMapping(value = "/org/{id}")
    public ResponseData<Boolean> deleteOrgSetting(@PathVariable String id) {
        checkBlank(id, "id");
        return ResponseData.success(orgSettingService.delete(id));
    }

}