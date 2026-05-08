package org.example.mapper;

import org.example.entity.Notice;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * NoticeMapper接口
 */
@Mapper
public interface NoticeMapper {

    // 查询所有通知列表
    @Select("select * from notice order by id desc")
    List<Notice> list();

    // 按类型和状态查询
    @Select("select * from notice where type=#{type} and status=1 order by id desc")
    List<Notice> listByType(@Param("type") Integer type);

    // 插入一条新的通知记录
    @Insert("insert into notice(title,image,content,type,status) " +
            "values(#{title},#{image},#{content},#{type},#{status})")
    int insert(Notice notice);

    // 更新通知信息
    @Update("update notice set title=#{title},image=#{image},content=#{content}," +
            "type=#{type},status=#{status} where id=#{id}")
    int update(Notice notice);

    // 删除通知
    @Delete("delete from notice where id=#{id}")
    int delete(Long id);
}