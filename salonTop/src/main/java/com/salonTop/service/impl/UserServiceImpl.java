package com.salonTop.service.impl;



import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.salonTop.entity.DTO.OTPRequest;
import com.salonTop.entity.DTO.UserRequest;
import com.salonTop.entity.Role;
import com.salonTop.entity.User;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.RoleRepository;
import com.salonTop.repository.UserRepository;
import com.salonTop.service.UserService;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private static final String ISSUER = "";
    private final GoogleAuthenticator googleAuthenticator=new GoogleAuthenticator();

    @Override
    public User create(UserRequest req) {
        Role role = null;
        if (req.getRoleId() != null) {
            role = roleRepository.findById(req.getRoleId())
                    .orElseThrow(() -> new NotFoundException("Role not found with id: " + req.getRoleId()));
        }
        User u = User.builder()
                .name(req.getName())
                .username(req.getUsername())
                .password(req.getPassword())
                .email(req.getEmail())
                .phone(req.getPhone())
                .roles(role == null ? new HashSet<>() : Set.of(role))
                .build();
        return userRepository.save(u);
    }

    @Override
    public User update(Long id, UserRequest req) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        existing.setName(req.getName());
        existing.setUsername(req.getUsername());
        if (req.getPassword() != null) existing.setPassword(req.getPassword());
        existing.setEmail(req.getEmail());
        existing.setPhone(req.getPhone());
        if (req.getRoleId() != null) {
            Role r = roleRepository.findById(req.getRoleId())
                    .orElseThrow(() -> new NotFoundException("Role not found with id: " + req.getRoleId()));
            existing.setRoles(Set.of(r)); // assign the new role

        } else {
            existing.setRoles(Set.of(null)); // assign the new role

        }
        return userRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    @Override
    public List<User> listAll() {
        return userRepository.findAll();
    }

    @Override
    public String enableTwoFactorAuthentication(String username) throws WriterException, IOException {

        Optional<User> user = userRepository.getMyUserByUsername(username);
        if (user.isEmpty()) {
            return "User Not Found";
        }

        if (user.get().getSecretKey() != null) {
            return "User  Enabled ";
        }

        String generatedKey = generateKey();

        String qrCodeUrl = "otpauth://totp/" + ISSUER + ":" + user.get().getUsername()
                + "?secret=" + generatedKey + "&issuer=" + ISSUER;

        // ✅ QR Code Generation inline
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(qrCodeUrl, BarcodeFormat.QR_CODE, 300, 300);
        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
        ImageIO.write(MatrixToImageWriter.toBufferedImage(bitMatrix), "PNG", pngOutputStream);
        String base64QR = "data:image/png;base64," + Base64.getEncoder().encodeToString(pngOutputStream.toByteArray());

        // ✅ Set user fields (using user.get())
        user.get().setSecretKey(generatedKey);
        user.get().setUpdatedAt(LocalDateTime.now());
        user.get().setIsMultiFactor(true);
        user.get().setQrCodeImage(base64QR);

        userRepository.save(user.get());

        return base64QR; // Return Base64 QR image
    }

    @Override
    public Boolean verify2FA(OTPRequest otpRequest) {
        Optional<User> userOpt = userRepository.getMyUserByUsername(otpRequest.getUsername());
        String secret = userOpt.get().getSecretKey();
        return googleAuthenticator.authorize(secret , otpRequest.getOtp());
    }

    // 🔹 Generate Secret Key (keep private)
    private String generateKey() {
        GoogleAuthenticatorKey key = new GoogleAuthenticator().createCredentials();
        return key.getKey();
    }

}

