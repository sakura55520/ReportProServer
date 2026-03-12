package dataunity.server.service;

import dataunity.server.base.dto.SystemInfo;
import dataunity.server.base.params.SetupParams;

import jakarta.mail.MessagingException;

import java.io.UnsupportedEncodingException;

public interface SysService {

    SystemInfo getSysInfo();

    boolean setup(SetupParams userRegisterParam)
        throws MessagingException, UnsupportedEncodingException;
}
