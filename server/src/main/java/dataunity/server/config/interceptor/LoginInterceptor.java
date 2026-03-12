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

package dataunity.server.config.interceptor;

import dataunity.core.base.annotations.SkipLogin;
import dataunity.core.base.consts.Const;
import dataunity.core.base.exception.Exceptions;
import dataunity.core.common.RequestContext;
import dataunity.security.exception.AuthException;
import dataunity.security.manager.DataUnitySecurityManager;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class LoginInterceptor implements HandlerInterceptor {

    private final DataUnitySecurityManager securityManager;

    public LoginInterceptor(DataUnitySecurityManager securityManager) {
        this.securityManager = securityManager;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
        Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        Exception loginException = null;
        String token = request.getHeader(Const.TOKEN);
        if (token != null) {
            try {
                token = securityManager.login(token);
                response.setHeader(Const.TOKEN, token);
                return securityManager.isAuthenticated();
            } catch (Exception e) {
                loginException = e;
            }
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        if (handlerMethod.getMethodAnnotation(SkipLogin.class) != null) {
            return true;
        }
        if (loginException != null) {
            throw loginException;
        }
        Exceptions.tr(AuthException.class, "login.not-login");
        return false;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
        Object handler, Exception ex) throws Exception {
        securityManager.logoutCurrent();
        RequestContext.clean();
    }
}