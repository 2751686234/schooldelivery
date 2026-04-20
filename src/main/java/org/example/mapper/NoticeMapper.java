package org.example.mapper;
import org.example.entity.Notice;
import org.apache.ibatis.annotations.Select;
import java.util.List;
public interface NoticeMapper {
    @Select("select * from notice order by create_time desc")
    List<Notice> list();
}