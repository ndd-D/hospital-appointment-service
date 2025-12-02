package com.ndd.hospitalclient.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private Integer Id;
    private String username;
    private String password;
    private String phoneNumber;
}