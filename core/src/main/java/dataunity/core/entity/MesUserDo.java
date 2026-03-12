package dataunity.core.entity;

import lombok.*;

import java.util.Date;

/**
 * @Description TODO
 * @Author wupeng
 * @Date 2025/4/21 14:02
 **/
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MesUserDo {
    private Long id;
    /**
     * 登录名
     */
    private String loginName;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 密码
     */
    private String password;

    /**
     * 电话号码
     */
    private String phoneNo;

    /**
     * 工号
     */
    private String workNo;

    /**
     * 电子邮件地址
     */
    private String email;

    /**
     * 加密的盐
     */
    private String salt;

    /**
     * 用户状态
     */
    private String status;

    /**
     * 卡号
     */
    private String cardNumber;

    /**
     * 班次
     */
    private String className;

    /**
     * 班组
     */
    private String classTeam;
    /**
     * 岗位
     */
    private String post;
    /**
     * 创建者id
     */
    private Long createUserId;
    /**
     * 创建者
     */
    private String createUser;
    /**
     * 创建时间
     */
    private Date gmtCreate;
}
