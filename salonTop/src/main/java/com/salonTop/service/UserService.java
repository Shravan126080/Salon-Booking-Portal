package com.salonTop.service;


import com.google.zxing.WriterException;
import com.salonTop.entity.DTO.OTPRequest;
import com.salonTop.entity.DTO.UserRequest;
import com.salonTop.entity.User;


import java.io.IOException;
import java.util.List;

public interface UserService {
    User create(UserRequest req);
    User update(Long id, UserRequest req);
    void delete(Long id);
    User getById(Long id);
    List<User> listAll();

    // Two Two_Factor
    String enableTwoFactorAuthentication(String username) throws WriterException, IOException;
    Boolean verify2FA(OTPRequest otpRequest);
}
