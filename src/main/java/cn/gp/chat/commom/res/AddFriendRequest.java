package cn.gp.chat.commom.res;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassName AddFriendRequest
 * @Description TODO
 * @Author He Guoping
 * @Date 2025/6/18 16:55
 * @Version JDK17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddFriendRequest {
    private Long requesterId; // 请求者id
    private Long receiverId;
    private String requestMessage;
}
