package com.taskmanager.backend.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanager.backend.dto.CommentRequest;
import com.taskmanager.backend.entity.Comment;
import com.taskmanager.backend.service.CommentService;

@RestController
@RequestMapping("/api/tasks/{taskId}/comments")
public class CommentController {
private final CommentService commentService;

public CommentController(CommentService commentService) {
	super();
	this.commentService = commentService;
}

@PostMapping
public Comment addComment(@PathVariable Long taskId,@RequestBody CommentRequest request,
		Authentication authentication) {
	String email=authentication.getName();
	return commentService.addComment(taskId, email, request);
	
}
@GetMapping
public List<Comment> getComments(@PathVariable long taskId){
	return commentService.getComments(taskId);
}
}
