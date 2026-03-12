package dataunity.server.service;

import dataunity.core.entity.UserSettings;
import dataunity.core.mappers.ext.UserSettingsMapperExt;

import java.util.List;

public interface UserSettingService extends BaseCRUDService<UserSettings, UserSettingsMapperExt> {

    List<UserSettings> listUserSettings();

    boolean deleteByUserId(String userId);

}
