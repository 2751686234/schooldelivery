package org.example.mapper;

import org.example.entity.Notice;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * NoticeMapper接口
 * 这是一个MyBatis的Mapper接口，用于处理Notice(通知)相关的数据库操作
 * 使用@Mapper注解标记为MyBatis的映射接口
 */
@Mapper
public interface NoticeMapper {

    /**
     * 查询所有通知列表
     * 按照id降序排列，最新的通知排在前面
     * @return 返回Notice对象的列表
     */
    @Select("select * from notice order by id desc")
    List<Notice> list();

    /**
     * 插入一条新的通知记录
     * @param notice 包含通知信息的Notice对象
     * @return 返回受影响的行数
     */
    @Insert("insert into notice(title,image,content,type,status) " +
            "values(#{title},#{image},#{content},#{type},#{status})")
    int insert(Notice notice);

    /**
     * 更新通知信息
     * 根据id更新通知的标题、图片、内容、类型和状态
     * @param notice 包含更新后通知信息的Notice对象
     * @return 返回受影响的行数
     */
    @Update("update notice set title=#{title},image=#{image},content=#{content}," +
            "type=#{type},status=#{status} where id=#{id}")
    int update(Notice notice);

    /**
     * 删除通知
     * 根据id删除指定的通知记录
     * @param id 要删除的通知的id
     * @return 返回受影响的行数
     */
    @Delete("delete from notice where id=#{id}")
    int delete(Long id);
}