package dataunity.core.entity;

import lombok.*;

import java.util.Date;

/**
 * @Description TODO
 * @Author wupeng
 * @Date 2025/4/21 14:06
 **/
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExternalSystemTokenDo {
    private String token;
    private Long systemId;
    private String system;
    private String ip;
    private String apiName;
    private Integer rateLimit;
    private Date expireTime;
}
