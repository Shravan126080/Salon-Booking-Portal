package com.salonTop.entity.DTO;

import lombok.Data;

@Data
public class OTPRequest {
    private String username;
    private int otp;
}
