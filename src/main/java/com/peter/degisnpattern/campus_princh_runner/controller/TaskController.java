package com.peter.degisnpattern.campus_princh_runner.controller;

import com.peter.degisnpattern.campus_princh_runner.dto.*;
import com.peter.degisnpattern.campus_princh_runner.entity.Comment;
import com.peter.degisnpattern.campus_princh_runner.entity.Task;
import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.service.TaskService;
import com.peter.degisnpattern.campus_princh_runner.utils.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;
    private final JwtUtil jwtUtil;

    TaskController(TaskService taskService, JwtUtil jwtUtil) {
        this.taskService = taskService;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping
    RequestResponse<ResponseGetTaskListDto> getTaskList(
            @RequestParam("page") Long page,
            @RequestParam("pageSize") Integer pageSize,
            @RequestParam(required = false) String status,
            @RequestParam("keyword") String keyword,
            @RequestParam(required = false) String role,
            @RequestParam("userId") Long userId
    ) {
        System.out.println("获取任务列表，参数：\nPage：" + page + "\nPageSize：" + pageSize + "\nStatus：" + status + "\nKeyword：" + keyword + "\nrole：" + role + "\nuserId：" + userId);
        OperationResult<List<Task>> res = taskService.getTaskList(page, pageSize, status, keyword, role, userId);
        if (!res.isSuccess()) {
            System.out.println("获取任务失败，" + res.getMessage());
            return RequestResponse.error("获取任务失败，" + res.getMessage());
        }
        System.out.println("操作成功");
        var data = res.getData();
        return RequestResponse.success("操作成功", new ResponseGetTaskListDto((long) data.size(), data));
    }

    @GetMapping("/{id}")
    RequestResponse<Task> getTaskDetail(@PathVariable Long id) {
        System.out.println("获取任务详细");
        OperationResult<Task> res = taskService.getTaskDetail(id);
        if (!res.isSuccess()) {
            System.out.println("获取任务详细失败，" + res.getMessage());
            return RequestResponse.error("获取任务详细失败，" + res.getMessage());
        }
        System.out.println("操作成功");
        return RequestResponse.success("操作成功", res.getData());
    }

    @PostMapping
    RequestResponse<Task> createTask(
            @RequestBody CreateTaskDto createTaskDto,
            @RequestHeader("Authorization") String authHeader
    ) {
        System.out.println("收到添加任务请求，" + createTaskDto.getTitle());
        String[] authPair = authHeader.split(" ");
        User user = jwtUtil.parseToken(authPair[1], "data", User.class);
        OperationResult<Task> res = taskService.createTask(createTaskDto, user.getId());
        if (!res.isSuccess()) {
            System.out.println("操作失败，" + res.getMessage());
            return RequestResponse.error("操作失败，" + res.getMessage());
        }
        System.out.println("操作成功");
        return RequestResponse.success("操作成功", res.getData());
    }

    @PostMapping("/{taskId}/accept")
    RequestResponse<Task> acceptTask(@PathVariable Long taskId, @RequestBody AcceptTaskDto acceptTaskDto) {
        OperationResult<Task> res = taskService.acceptTask(taskId, acceptTaskDto.getRunnerId());
        if (!res.isSuccess()) {
            return RequestResponse.error("操作失败，" + res.getMessage());
        }
        return RequestResponse.success("操作成功", res.getData());
    }

    @GetMapping("/{taskId}/comments")
    RequestResponse<List<Comment>> getTaskComments(@PathVariable Long taskId) {
        OperationResult<List<Comment>> res = taskService.getComments(taskId);
        if (!res.isSuccess()) {
            return RequestResponse.error("获取评论失败：" + res.getMessage());
        }
        return RequestResponse.success("获取成功", res.getData());
    }

    @PostMapping("/{taskId}/comments")
    RequestResponse<Comment> createComment(@PathVariable Long taskId, @RequestBody CommentPayloadDto commentPayloadDto) {
        OperationResult<Comment> res = taskService.createComment(taskId, commentPayloadDto);
        if (!res.isSuccess()) {
            return RequestResponse.error("创建评论失败：" + res.getMessage());
        }
        return RequestResponse.success("评论成功", res.getData());
    }

    @PostMapping("/{taskId}/complete")
    RequestResponse<Task> completeTask(
            @PathVariable Long taskId,
            @RequestBody CompleteTaskDto completeTaskDto
    ) {
        System.out.println("完成订单请求：" + "\ntaskId: " + taskId + "\nrunnerId: " + completeTaskDto.getRunnerId());
        OperationResult<Task> res = taskService.completeTask(taskId, completeTaskDto.getRunnerId());
        if (!res.isSuccess()) {
            System.out.println("完成订单失败：" + res.getMessage());
            return RequestResponse.error(res.getMessage());
        }
        return RequestResponse.success("操作成功", res.getData());
    }
}
