package dataunity.server.base.dto;

import dataunity.core.base.consts.AttachmentType;
import lombok.Data;

import java.io.File;

@Data
public class JobFile {

    private File file;

    private AttachmentType type;

}
