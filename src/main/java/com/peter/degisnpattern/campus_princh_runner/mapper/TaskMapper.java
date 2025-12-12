package com.peter.degisnpattern.campus_princh_runner.mapper;

import com.peter.degisnpattern.campus_princh_runner.entity.Comment;
import com.peter.degisnpattern.campus_princh_runner.entity.Task;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TaskMapper {
    List<Task> selectAllTasks(
            Long index,
            Integer pageSize,
            String status,
            String keyword,
            String role,
            Long userId
    );
    Task selectTaskById(Long id);
    void createTask(Task task);
    void createTaskImage(Long taskId, String img);
    Long acceptTask(Long taskId, Long runnerId);
    List<String> selectTaskImages(Long taskId);
    void completeTask(Long taskId, Long runnerId);
    Long createComment(Comment comment);
    List<Comment> selectCommentsByTaskId(Long taskId);
    Comment selectCommentById(Long id);
}
