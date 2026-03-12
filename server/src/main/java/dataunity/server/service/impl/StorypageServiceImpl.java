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

import dataunity.core.entity.Role;
import dataunity.core.entity.Storyboard;
import dataunity.core.entity.Storypage;
import dataunity.core.mappers.ext.StorypageMapperExt;
import dataunity.security.base.Permission;
import dataunity.security.util.PermissionHelper;
import dataunity.server.service.BaseService;
import dataunity.server.service.RoleService;
import dataunity.server.service.StorypageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StorypageServiceImpl extends BaseService implements StorypageService {

    private final StorypageMapperExt spMapper;

    private final RoleService roleService;

    public StorypageServiceImpl(StorypageMapperExt spMapper, RoleService roleService) {
        this.spMapper = spMapper;
        this.roleService = roleService;
    }

    @Override
    public void requirePermission(Storypage entity, int permission) {
        Storyboard sb = retrieve(entity.getStoryboardId(), Storyboard.class);
        if (securityManager.isOrgOwner(sb.getOrgId())) {
            return;
        }
        List<Role> roles = roleService.listUserRoles(sb.getOrgId(), getCurrentUser().getId());
        List<Permission> permissions = roles.stream()
            .map(item -> PermissionHelper.vizPermission(sb.getOrgId(), item.getId(), sb.getId(),
                permission))
            .collect(Collectors.toList());
        securityManager.requireAllPermissions(permissions.toArray(new Permission[0]));
    }

    @Override
    public List<Storypage> listByStoryboard(String storyboardId) {
        return spMapper.listByStoryboardId(storyboardId);
    }

    @Override
    public boolean deleteByStoryboard(String storyboardId) {
        return spMapper.deleteByStoryboard(storyboardId) >= 0;
    }

    @Override
    @Transactional
    public boolean delete(String id) {
        return StorypageService.super.delete(id);
    }
}
