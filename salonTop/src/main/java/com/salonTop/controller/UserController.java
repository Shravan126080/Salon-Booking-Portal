package com.salonTop.controller;





import com.salonTop.entity.DTO.OTPRequest;
import com.salonTop.entity.DTO.UserRequest;
import com.salonTop.entity.User;
import com.salonTop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/AddUser")
    public ResponseEntity<User> create(@RequestBody UserRequest req) {
        return ResponseEntity.ok(userService.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getById(id));
    }

    @GetMapping("/AllUsers")
    public ResponseEntity<List<User>> list() {
        return ResponseEntity.ok(userService.listAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody UserRequest req) {
        return ResponseEntity.ok(userService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/enable")
    public String enable2FA(@RequestBody Map<String,String> body) throws Exception {
        String username = body.get("username");
        return userService.enableTwoFactorAuthentication(username);
    }

    // 🔹 Verify OTP
    @PostMapping("/verify")
    public Boolean verify2FA(@RequestBody OTPRequest otpRequest) {
        return userService.verify2FA(otpRequest);
    }
}

