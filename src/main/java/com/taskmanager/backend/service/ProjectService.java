package com.taskmanager.backend.service;

import org.springframework.stereotype.Service;

import com.taskmanager.backend.dto.ProjectRequest;
import com.taskmanager.backend.entity.Project;
import com.taskmanager.backend.entity.User;
import com.taskmanager.backend.repository.ProjectRepository;
import com.taskmanager.backend.repository.UserRepository;
@Service
public class ProjectService {
	private final ProjectRepository projectRepository;
	private final UserRepository userRepository;
	public ProjectService(ProjectRepository projectRepository, UserRepository userRepository) {
		
		this.projectRepository = projectRepository;
		this.userRepository = userRepository;
	}
	public Project createProject(ProjectRequest request,String email) {
		User user=userRepository.findByEmail(email)
				.orElseThrow(()->new RuntimeException("user not found"));
		
		Project project=new Project();
		project.setName(request.getName());
		project.setDescription(request.getDescription());
		project.setCreatedBy(user);
		return projectRepository.save(project);
				
	}
	
	

}
