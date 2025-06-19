package cn.gp.chat.commom.res;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassName UpdateProfileRequest
 * @Description TODO
 * @Author He Guoping
 * @Date 2025/6/18 16:01
 * @Version JDK17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProfileRequest {
    private Long id;
    private String nickname;
    private String avatar;
}
