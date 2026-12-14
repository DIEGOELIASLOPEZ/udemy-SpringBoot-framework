package com.elias.dto;

import com.elias.models.User;

public class UserDto {

    private User user;
    private String fullName;

    public UserDto(User user) {
        this.fullName = user.getName() + " " + user.getLastname();
    }


    public String getFullName() {
        return this.fullName;
    }

}
