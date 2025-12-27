package com.taskmanager.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanager.backend.dto.CommentRequest;
import com.taskmanager.backend.entity.Comment;
import com.taskmanager.backend.entity.Task;
import com.taskmanager.backend.entity.User;
import com.taskmanager.backend.repository.CommentRepository;
import com.taskmanager.backend.repository.TaskRepository;
import com.taskmanager.backend.repository.UserRepository;

@Service
public class CommentService {

	private final CommentRepository commentRepository;
	private final TaskRepository taskRepository;
	private final UserRepository userRepository;
	public CommentService(CommentRepository commentRepository, TaskRepository taskRepository,
			UserRepository userRepository) {
		super();
		this.commentRepository = commentRepository;
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}
	
	
	public Comment addComment(Long taskId,String email,CommentRequest request) {
		Task task=taskRepository.findById(taskId)
				.orElseThrow(()-> new RuntimeException("Task not found"));
		User user =userRepository.findByEmail(email)
				.orElseThrow(()-> new RuntimeException("User not found"));
		
		Comment comment=new Comment();
		comment.setContent(request.getContent());
		comment.setTask(task);
		comment.setTask(task);
		comment.setUser(user);
		return commentRepository.save(comment);
		
	}
	public List<Comment> getComments(Long taskId){
		return commentRepository.findByTaskId(taskId);
	}
	
}
