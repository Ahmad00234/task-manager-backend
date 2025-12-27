package com.taskmanager.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanager.backend.dto.TaskRequest;
import com.taskmanager.backend.entity.Project;
import com.taskmanager.backend.entity.Task;
import com.taskmanager.backend.entity.TaskStatus;
import com.taskmanager.backend.entity.User;
import com.taskmanager.backend.repository.ProjectRepository;
import com.taskmanager.backend.repository.TaskRepository;
import com.taskmanager.backend.repository.UserRepository;

@Service
public class TaskService {

	private final TaskRepository taskRepository;
	private final UserRepository userRepository;
	private final ProjectRepository projectRepository;
	public TaskService(TaskRepository taskRepository, UserRepository userRepository,
			ProjectRepository projectRepository) {
		super();
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
		this.projectRepository = projectRepository;
	}
	
	
	public Task createTask(TaskRequest request) {
		Project project=projectRepository.findById(request.getProjectId())
				.orElseThrow(()->new RuntimeException("Project Not Found"));
		User user=userRepository.findById(request.getAssignedUserId())
				.orElseThrow(()->new RuntimeException("User not found"));
		
		Task task=new Task();
		task.setTitle(request.getTitle());
		task.setDescription(request.getDescription());
		task.setPriority(request.getPriority());
		task.setStatus(TaskStatus.TODO);
		task.setProject(project);
		task.setAssignedTo(user);
		return taskRepository.save(task);
		
	}
	public Task updateStatus(Long taskId,TaskStatus status) {
		Task task=taskRepository.findById(taskId)
				.orElseThrow(()->new RuntimeException("Task not found"));
		task.setStatus(status);
		return taskRepository.save(task);
	}
	public List<Task> getTaskByProject(Long projectId){
		return taskRepository.findByProjectId(projectId);
		
	}
	public List<Task>getTaskByUser(String email){
		return taskRepository.findByAssignedToEmail(email);
	}
	
	
	
}
