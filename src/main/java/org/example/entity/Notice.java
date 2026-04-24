package org.example.entity;

import lombok.Data;
import java.time.LocalDateTime;

import lombok.Data;
import java.time.LocalDateTime;
/**
 * 公告实体类
 * 用于存储公告相关信息，包括标题、图片、内容等
 */
@Data
public class Notice {
    /**
     * 公告ID
     * 唯一标识一条公告记录
     */
    private Long id;
    /**
     * 公告标题
     * 用于显示公告的名称或主题
     */
    private String title;
    /**
     * 公告图片
     * 存储公告相关图片的URL或路径
     */
    private String image;
    /**
     * 公告内容
     * 公告的详细文本内容
     */
    private String content;
    /**
     * 公告类型
     * 用于区分不同种类的公告，如系统公告、活动公告等
     */
    private Integer type;
    /**
     * 公告状态
     * 表示公告的当前状态，如发布中、已下线等
     */
    private Integer status;
    /**
     * 创建时间
     * 记录公告创建的具体时间
     */
    private LocalDateTime createTime;
}