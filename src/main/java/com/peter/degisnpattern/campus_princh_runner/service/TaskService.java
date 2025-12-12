package com.peter.degisnpattern.campus_princh_runner.service;

import com.peter.degisnpattern.campus_princh_runner.dto.CommentPayloadDto;
import com.peter.degisnpattern.campus_princh_runner.dto.CreateTaskDto;
import com.peter.degisnpattern.campus_princh_runner.dto.OperationResult;
import com.peter.degisnpattern.campus_princh_runner.entity.Comment;
import com.peter.degisnpattern.campus_princh_runner.entity.Task;
import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.mapper.TaskMapper;
import com.peter.degisnpattern.campus_princh_runner.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {
    private final TaskMapper taskMapper;
    private final UserMapper userMapper;

    TaskService(TaskMapper taskMapper, UserMapper userMapper) {
        this.taskMapper = taskMapper;
        this.userMapper = userMapper;
    }

    public OperationResult<List<Task>> getTaskList(
            Long page,
            Integer pageSize,
            String status,
            String keyword,
            String role,
            Long userId
    ) {
        Long index = pageSize * (page - 1);
        System.out.println("分页参数：\nindex：" + index + "\npageSize：" + pageSize);
        List<Task> tasks = taskMapper.selectAllTasks(index, pageSize, status, keyword, role, userId);
        if (tasks.isEmpty()) {
            return new OperationResult<>(404, false, "任务列表为空", null);
        }
        return new OperationResult<>(200, true, "操作成功", tasks);
    }

    public OperationResult<Task> getTaskDetail(Long id) {
        Task task = taskMapper.selectTaskById(id);
        if (task == null) {
            return new OperationResult<>(404, false, "id为"+id+"的任务不存在", null);
        }
        // 获取任务图片
        List<String> images = taskMapper.selectTaskImages(task.getId());
        task.setImages(images);
        return new OperationResult<>(200, true, "操作成功", task);
    }

    @Transactional
    public OperationResult<Task> createTask(CreateTaskDto createTaskDto, Long requesterId) {
        Task task = new Task();
        task.setRequesterId(requesterId);
        task.setStatus("open");
        task.setTitle(createTaskDto.getTitle());
        task.setDescription(createTaskDto.getDescription());
        task.setReward(createTaskDto.getReward());
        task.setPickupPlace(createTaskDto.getPickupPlace());
        task.setDropoffPlace(createTaskDto.getDropoffPlace());
        task.setDeadline(createTaskDto.getDeadline());

        System.out.println("添加任务：" + task);
        taskMapper.createTask(task);

        Task t = taskMapper.selectTaskById(task.getId());
        if (t == null) {
            return new OperationResult<>(400, false, "创建任务失败", null);
        }

        // 添加任务图片
        List<String> images = createTaskDto.getImages();
        for (final var img : images) {
            taskMapper.createTaskImage(t.getId(), img);
        }

        return new OperationResult<>(200, true, "创建成功", t);
    }

    @Transactional
    public OperationResult<Task> acceptTask(Long taskId, Long runnerId) {
        Long rows = taskMapper.acceptTask(taskId, runnerId);
        if (rows == 0) {
            return new OperationResult<>(400, false, "id为"+taskId+"的任务不存在", null);
        }
        Task t = taskMapper.selectTaskById(taskId);
        return new OperationResult<>(200, true, "操作成功", t);
    }

    @Transactional
    public OperationResult<List<Comment>> getComments(Long taskId) {
        try {
            // 判断指定任务是否存在
            Task t = taskMapper.selectTaskById(taskId);
            if (t == null) {
                return new OperationResult<>(400, false, "指定任务不存在", null);
            }

            List<Comment> comments = taskMapper.selectCommentsByTaskId(taskId);
            return new OperationResult<>(200, true, "获取成功", comments);
        } catch (Exception e) {
            System.out.println("获取评论失败：");
            e.printStackTrace();
            return new OperationResult<>(500, false, "服务器内部错误", null);
        }
    }

    public OperationResult<Comment> createComment(Long taskId, CommentPayloadDto commentPayloadDto) {
        try {
            // 判断指定任务是否存在
            Task t = taskMapper.selectTaskById(taskId);
            if (t == null) {
                return new OperationResult<>(400, false, "指定任务不存在", null);
            }

            // 判断指定用户是否存在
            User u = userMapper.findUserById(commentPayloadDto.getUserId());
            if (u == null) {
                return new OperationResult<>(400, false, "用户" + commentPayloadDto.getUserId() + "不存在", null);
            }

            // 创建评论
            Comment comment = Comment.builder()
                    .taskId(taskId)
                    .userId(commentPayloadDto.getUserId())
                    .userNickname(u.getNickname())
                    .userAvatar(u.getAvatar())
                    .rating(commentPayloadDto.getRating())
                    .content(commentPayloadDto.getContent())
                    .build();
            taskMapper.createComment(comment);
            return new OperationResult<>(200, true, "操作成功", taskMapper.selectCommentById(comment.getId()));
        } catch (Exception e) {
            System.out.println("创建评论失败：");
            e.printStackTrace();
            return new OperationResult<>(500, false, "服务器内部错误", null);
        }
    }

    @Transactional
    public OperationResult<Task> completeTask(Long taskId, Long runnerId) {
        try {
            // 检查对应订单和骑手是否存在
            Task t = taskMapper.selectTaskById(taskId);
            if (t == null) {
                return new OperationResult<>(400, false, "订单不存在", null);
            }

            User runner = userMapper.findUserById(runnerId);
            if (runner == null) {
                return new OperationResult<>(400, false, "骑手用户不存在", null);
            }

            // 完成订单
            taskMapper.completeTask(taskId, runnerId);
            return new OperationResult<>(200, true, "操作成功", taskMapper.selectTaskById(taskId));
        } catch (Exception e) {
            System.out.println("完成订单失败");
            e.printStackTrace();
            return new OperationResult<>(500, false, "服务器内部错误", null);
        }
    }
}
