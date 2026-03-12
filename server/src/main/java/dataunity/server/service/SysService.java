package dataunity.server.service;

import dataunity.server.base.dto.SystemInfo;
import dataunity.server.base.params.SetupParams;

import java.io.UnsupportedEncodingException;
import javax.mail.MessagingException;

public interface SysService {

    SystemInfo getSysInfo();

    boolean setup(SetupParams userRegisterParam)
        throws MessagingException, UnsupportedEncodingException;
}
