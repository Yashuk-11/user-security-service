package com.User_service.Repository;

import com.User_service.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,String> {

    @Query(value = "SELECT * FROM user WHERE user_name=?1",nativeQuery = true)
    User findByUserName(String userName);
}
