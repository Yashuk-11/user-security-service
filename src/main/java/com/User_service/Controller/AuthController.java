package com.User_service.Controller;

import com.User_service.Dto.UserDto;
import com.User_service.Service.CustomUserDetailsService;
import com.User_service.Service.UserService;
import com.User_service.Utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.webauthn.api.AuthenticatorResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    @Autowired
    private UserService userService;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, CustomUserDetailsService userDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/createUser")
    public ResponseEntity<String> createUserInfo(@RequestBody UserDto userDto){
        try{
            userService.saveUserData(userDto);
            return ResponseEntity.ok().body("User data saved successfully");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Unexpected error occurred while user data");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login (@RequestBody UserDto user){
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword())
            );
        UserDetails userInfo=userDetailsService.loadUserByUsername(user.getUserName());
        String token=jwtUtil.generateToken(userInfo);
        return ResponseEntity.ok(token);

    }

}
