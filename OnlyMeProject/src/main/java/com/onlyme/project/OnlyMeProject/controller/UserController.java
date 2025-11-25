package com.onlyme.project.OnlyMeProject.controller;

import com.onlyme.project.OnlyMeProject.dto.SignupRequest;
import com.onlyme.project.OnlyMeProject.dto.SignupResponse;
import com.onlyme.project.OnlyMeProject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup (@RequestBody SignupRequest request){

        SignupResponse signup = userService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(signup);
    }
}
