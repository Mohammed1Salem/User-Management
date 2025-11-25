package com.example.usermanagement.Service;

import com.example.usermanagement.Model.User;
import com.example.usermanagement.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> get(){
        return userRepository.findAll();
    }

    public void add(User user){
        userRepository.save(user);
    }

    public boolean update(Integer id,User user){
        User oldUser = userRepository.getUserById(id);
        if (oldUser == null) return false;

        oldUser.setAge(user.getAge());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setName(user.getName());
        oldUser.setPassword(user.getPassword());
        oldUser.setUsername(user.getUsername());

        userRepository.save(oldUser);
        return true;
    }

    public boolean delete(Integer id){
        User oldUser = userRepository.getUserById(id);
        if (oldUser == null) return false;

        userRepository.save(oldUser);
        return true;
    }

    public User getUserByUsernameAndPassword(String username,String password){
        return userRepository.getUserByUsernameAndPassword(username,password);
    }

    public User getUserByEmail(String email){
        return userRepository.getUserByEmail(email);
    }

    public List<User> getUsersOfRole(String role){
        return userRepository.getUsersByRole(role);
    }

    public List<User> getUsersOfAgeAndAbove(Integer age){
        return userRepository.getUsersOfAgeAndAbove(age);
    }
}
