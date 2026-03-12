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

package dataunity.server.service;

import dataunity.core.base.consts.UserIdentityType;
import dataunity.core.base.exception.ServerException;
import dataunity.core.entity.User;
import dataunity.core.entity.ext.UserBaseInfo;
import dataunity.core.mappers.ext.UserMapperExt;
import dataunity.security.base.PasswordToken;
import dataunity.server.base.dto.UserProfile;
import dataunity.server.base.params.ChangeUserPasswordParam;
import dataunity.server.base.params.UserAddParam;
import dataunity.server.base.params.UserRegisterParam;
import dataunity.server.base.params.UserResetPasswordParam;
import dataunity.server.base.params.UserUpdateByIdParam;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;

import java.io.UnsupportedEncodingException;
import java.util.List;
import jakarta.mail.MessagingException;


public interface UserService extends BaseCRUDService<User, UserMapperExt> {

    UserProfile getUserProfile();

    List<UserBaseInfo> listUsersByKeyword(String keyword);

    User getUserByName(String username);

    boolean register(UserRegisterParam user)
        throws MessagingException, UnsupportedEncodingException;

    boolean register(UserRegisterParam user, boolean sendMail)
        throws MessagingException, UnsupportedEncodingException;

    String activeUser(String activeString);

    boolean sendActiveMail(String usernameOrEmail)
        throws UnsupportedEncodingException, MessagingException;

    boolean changeUserPassword(ChangeUserPasswordParam passwordParam);

    boolean updateAvatar(String path);

    String login(PasswordToken passwordToken);

    String forgetPassword(UserIdentityType type, String principal);

    boolean resetPassword(UserResetPasswordParam passwordParam);

    User externalRegist(OAuth2AuthenticationToken oauthAuthToken) throws ServerException;

    User addUserToOrg(UserAddParam userAddParam, String orgId)
        throws MessagingException, UnsupportedEncodingException;

    boolean deleteUserFromOrg(String orgId, String userId);

    boolean updateUserFromOrg(UserUpdateByIdParam userUpdateParam, String orgId);

    UserUpdateByIdParam selectUserById(String userId, String orgId);

    boolean setupUser(UserRegisterParam user)
        throws MessagingException, UnsupportedEncodingException;

    User syncUser(HttpServletRequest request, String userName, Long userId, String pwd);

}
