package cn.gp.chat.commom.res;

import lombok.Data;

/**
 * @ClassName LoginRequest
 * @Description 登录请求参数
 * @Author He Guoping
 * @Date 2025/6/19 9:39
 * @Version JDK17
 */
@Data
public class LoginRequest {
    private String username;
    private String password;
}
