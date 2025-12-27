package com.taskmanager.backend.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanager.backend.dto.ProjectRequest;
import com.taskmanager.backend.entity.Project;
import com.taskmanager.backend.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
	private final ProjectService projectService;

	public ProjectController(ProjectService projectService) {
		super();
		this.projectService = projectService;
	}
	@PostMapping
	public Project createProject(@RequestBody ProjectRequest request,Authentication authentication) {
		String email=authentication.getName();//jwt se aya
		return projectService.createProject(request, email);
		
	}

}
