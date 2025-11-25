package com.example.usermanagement.Controller;

import com.example.usermanagement.Api.ApiResponse;
import com.example.usermanagement.Model.User;
import com.example.usermanagement.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("get")
    public ResponseEntity<?> get() {
        return !userService.get().isEmpty() ? ResponseEntity.status(200).body(userService.get())
                : ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PostMapping("add")
    public ResponseEntity<?> post(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        userService.add(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added"));
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> put(@PathVariable Integer id,@RequestBody @Valid User user) {
        return userService.update(id,user) ? ResponseEntity.status(200).body(new ApiResponse("User updated"))
                : ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        return userService.delete(id) ? ResponseEntity.status(200).body(new ApiResponse("User deleted"))
                : ResponseEntity.status(400).body(new ApiResponse("User not found"));

    }

    @GetMapping("get-username-password/{username}/{password}")
    public ResponseEntity<?> getUserByUsernameAndPassword(@PathVariable String username, @PathVariable String password) {
        return (userService.getUserByUsernameAndPassword(username,password) != null) ? ResponseEntity.status(200).body(userService.getUserByUsernameAndPassword(username,password))
                : ResponseEntity.status(400).body(new ApiResponse("User not found of username "+username + " or password "+ password));
    }

    @GetMapping("get-email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email) {
        return (userService.getUserByEmail(email) != null) ? ResponseEntity.status(200).body(userService.getUserByEmail(email))
                : ResponseEntity.status(400).body(new ApiResponse("User not found with email of "+email));
    }

    @GetMapping("get-role/{role}")
    public ResponseEntity<?> getUsersOfRole(@PathVariable String role) {
        return !userService.getUsersOfRole(role).isEmpty() ? ResponseEntity.status(200).body(userService.getUsersOfRole(role))
                : ResponseEntity.status(400).body(new ApiResponse("Users not found of role "+role));
    }

    @GetMapping("get-age/{age}")
    public ResponseEntity<?> getUsersOfAgeAndAbove(@PathVariable Integer age) {
        return !userService.getUsersOfAgeAndAbove(age).isEmpty() ? ResponseEntity.status(200).body(userService.getUsersOfAgeAndAbove(age))
                : ResponseEntity.status(400).body(new ApiResponse("Users not found of age "+ age + " and above"));
    }
}
