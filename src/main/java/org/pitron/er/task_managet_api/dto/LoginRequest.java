package org.pitron.er.task_managet_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// add nessary annotations and imports

public class LoginRequest {

    @Email
    private String email;

    @NotBlank
    private String password;

    // Getters and setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
