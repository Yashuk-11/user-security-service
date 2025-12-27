package com.User_service.Service;

import com.User_service.Dto.UserDto;
import com.User_service.Model.User;
import com.User_service.Repository.UserRepo;
import com.User_service.config.passwordEncoderConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public void saveUserData(UserDto userDto) {
        try{
            String encodedPassword=passwordEncoderConfig.passwordEncoder().encode(userDto.getPassword());
            log.info("Encoded password is {}",encodedPassword);
            ObjectMapper mapper=new ObjectMapper();
            userDto.setPassword(encodedPassword);
            User user=mapper.convertValue(userDto, User.class);
//            User user=new User();
//            user.setPassword(encodedPassword);
//            user.setUserName(userDto.getUserName());
//            user.setRole(userDto.getRole());
            userRepo.save(user);
            //            userDto.setPassword(pa);
        }catch (Exception e){
            log.error("Error while saving user info {}",e.getMessage());
            throw new RuntimeException();
        }
    }
}
