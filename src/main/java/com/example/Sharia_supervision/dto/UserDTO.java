package com.example.Sharia_supervision.dto;

public class UserDTO {
    private Long userId;
    private String userName;
    private Long status;

    // Constructor
    public UserDTO(Long userId, String userName, Long status) {
        this.userId = userId;
        this.userName = userName;
        this.status = status;
    }

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public Long getStatus() { return status; }
    public void setStatus(Long status) { this.status = status; }
}
