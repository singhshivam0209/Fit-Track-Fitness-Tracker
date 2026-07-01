package com.fittrack.activity.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Connects directly to the User Service (or via Gateway/Eureka)
@FeignClient(name = "user-service", url = "http://localhost:8081/api/users")
public interface UserFeignClient {

    @GetMapping("/{userId}")
    Object getUserById(@PathVariable("userId") String userId);
}