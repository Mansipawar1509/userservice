package com.example.demo.service;
import com.example.demo.dto.UserResponse;
	import org.springframework.stereotype.Service;

	import java.util.HashMap;
	import java.util.Map;

	@Service
	public class UserService {

	    private final Map<Long, UserResponse> users = new HashMap<>();

	    public UserService() {

	        users.put(
	                1L,
	                new UserResponse(
	                        1L,
	                        "mansi",
	                        "mansi@12.com"
	                )
	        );

	        users.put(
	                2L,
	                new UserResponse(
	                        2L,
	                        "Rahul",
	                        "Rahul@12.com"
	                )
	        );
	    }

	    public UserResponse getUserById(Long id) {

	        return users.get(id);
	    }
	}