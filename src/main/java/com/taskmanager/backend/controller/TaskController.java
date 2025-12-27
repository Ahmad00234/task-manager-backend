package com.taskmanager.backend.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanager.backend.dto.TaskRequest;
import com.taskmanager.backend.dto.TaskStatusUpdateRequest;
import com.taskmanager.backend.entity.Task;
import com.taskmanager.backend.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		super();
		this.taskService = taskService;
	}
	
	@PostMapping
	public Task createTask(@RequestBody TaskRequest request) {
		return taskService.createTask(request);
	}
	@PutMapping("/{taskId}/status")
	public Task updateStatus(@PathVariable Long taskId,@RequestBody TaskStatusUpdateRequest request) {
		return taskService.updateStatus(taskId, request.getStatus());
	}
	@GetMapping("/project/{projectId}")
	public List<Task> getTaskByProject(@PathVariable Long projectId){
		return taskService.getTaskByProject(projectId);
	}
	@GetMapping("/my")
	public List<Task> myTasks(Authentication authentication){
		String email= authentication.getName();
		return taskService.getTaskByUser(email);
	}

}
