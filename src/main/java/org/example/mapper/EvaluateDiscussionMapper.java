package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.entity.EvaluateDiscussion;
import java.util.List;

@Mapper
public interface EvaluateDiscussionMapper {

    // 添加讨论
    @Insert("INSERT INTO evaluate_discussion(evaluate_id,user_id,shop_id,content) VALUES(#{evaluateId},#{userId},#{shopId},#{content})")
    int insert(EvaluateDiscussion discussion);

    // 查询某个评价的所有讨论（带用户名）
    @Select("SELECT d.*, u.name AS username FROM evaluate_discussion d " +
            "LEFT JOIN `user` u ON d.user_id = u.id " +
            "WHERE d.evaluate_id=#{evaluateId} ORDER BY d.create_time ASC")
    List<EvaluateDiscussion> listByEvaluateId(@Param("evaluateId") Long evaluateId);

    // 批量查询多个评价的讨论数量
    @Select({"<script>",
            "SELECT evaluate_id, COUNT(*) AS count FROM evaluate_discussion ",
            "WHERE evaluate_id IN <foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> ",
            "GROUP BY evaluate_id",
            "</script>"})
    List<EvaluateDiscussion> countByEvaluateIds(@Param("ids") List<Long> evaluateIds);

    //删除讨论
    @Delete("DELETE FROM evaluate_discussion WHERE id=#{id} AND user_id=#{userId}")
    int deleteDiscussionById(@Param("id") Long id, @Param("userId") Long userId);
}