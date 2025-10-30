package com.samsung.fakestore.dto;

import lombok.Data;

@Data
public class UserDto {
    private Integer id;
    private String email;
    private String username;
    private String password;
    private Name name;

    @Data
    public static class Name {
        private String firstname;
        private String lastname;
    }
}
