package com.Library.Management.response;

import com.Library.Management.DTO.UserDTO;

public class LoginResponse {
    private String message;
    private UserDTO userDTO;

    public LoginResponse(String message, UserDTO userDTO) {
        this.message = message;
        this.userDTO = userDTO;
    }

    // Getters and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(UserDTO userDTO) {
        this.userDTO = userDTO;
    }
}
