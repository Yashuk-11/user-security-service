package com.User_service.Controller;

import com.User_service.Dto.UserDto;
import com.User_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createUser")
    public ResponseEntity<String> createUserInfo(@RequestBody UserDto userDto){
        try{
            userService.saveUserData(userDto);
            return ResponseEntity.ok().body("User data saved successfully");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Unexpected error occurred while user data");
        }
    }
}
