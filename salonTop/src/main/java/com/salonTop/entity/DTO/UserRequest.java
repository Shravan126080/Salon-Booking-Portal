package com.salonTop.entity.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
    private String name;
    private String username;
    private String password;
    private String email;
    private String phone;
    private Long roleId; // pass role id
}
