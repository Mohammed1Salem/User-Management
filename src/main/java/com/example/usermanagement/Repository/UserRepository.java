package com.example.usermanagement.Repository;

import com.example.usermanagement.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    User getUserById(Integer id);

    @Query("select u from User u where u.username = ?1 and u.password = ?2")
    User getUserByUsernameAndPassword(String username,String password);

    @Query("select u from User u where u.email = ?1")
    User getUserByEmail(String email);

    @Query("select u from User u where u.role = ?1")
    List<User> getUsersByRole(String role);

    @Query("select u from User u where u.age >= ?1")
    List<User> getUsersOfAgeAndAbove(Integer age);
}
