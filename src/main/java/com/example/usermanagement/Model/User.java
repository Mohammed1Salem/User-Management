package com.example.usermanagement.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "name must be filled")
    @Size(min = 5, message = "name must be more than 4")
    private String name;
    @NotEmpty(message = "user must be filled")
    @Size(min = 5, message = "name must be more than 4")
    @Column(unique = true)
    private String username;
    @NotEmpty(message = "password must be filled")
    private String password;
    @NotEmpty(message = "email must be filled")
    @Email
    @Column(unique = true)
    private String email;
    @NotEmpty(message = "role must be filled")
    @Pattern(regexp = "^(user|admin)$", message = "role must be user or admin")
    private String role;
    @NotNull(message = "age must be filled")
    private Integer age;
}
