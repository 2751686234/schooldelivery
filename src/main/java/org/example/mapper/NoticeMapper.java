package org.example.mapper;

import org.example.entity.Notice;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface NoticeMapper {

    @Select("select * from notice order by id desc")
    List<Notice> list();

    @Insert("insert into notice(title,image,content,type,status) " +
            "values(#{title},#{image},#{content},#{type},#{status})")
    int insert(Notice notice);

    @Update("update notice set title=#{title},image=#{image},content=#{content}," +
            "type=#{type},status=#{status} where id=#{id}")
    int update(Notice notice);

    @Delete("delete from notice where id=#{id}")
    int delete(Long id);
}