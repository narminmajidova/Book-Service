package com.libraryapp.libraryapp.client;

import com.libraryapp.libraryapp.config.FeignConfig;
import com.libraryapp.libraryapp.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;


@FeignClient(name = "User-Service", url = "http://localhost:8081", configuration = FeignConfig.class)
public interface UserClient {

    @GetMapping("/users/find/{id}")      // ← /api/users/{id} → /users/find/{id}
    UserDto getUserById(@PathVariable Long id);

    @GetMapping("/users/find/{id}/can-borrow")   // ← bunu da düzəlt (sonra implement edəcəyik)
    Boolean canBorrow(@PathVariable Long id);
}