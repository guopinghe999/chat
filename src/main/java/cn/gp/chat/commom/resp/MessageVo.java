package cn.gp.chat.commom.resp;

import lombok.Data;
import java.util.Date;

@Data
public class MessageVo {
    private Long id;
    private Long senderId;
    private Long receiverId;
    private Integer contentType;  // 1-文本 2-图片
    private String content;
    private String fileUrl;
    private Integer status;  // 0-发送中 1-已发送 2-已送达 3-已读
    private Date createTime;
    private Date updateTime;
} 