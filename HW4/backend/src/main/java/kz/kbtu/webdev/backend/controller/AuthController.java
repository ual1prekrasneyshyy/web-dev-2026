package kz.kbtu.webdev.backend.controller;

import kz.kbtu.webdev.backend.dto.LoginRequestDto;
import kz.kbtu.webdev.backend.dto.LoginResponseDto;
import kz.kbtu.webdev.backend.service.AuthService;
import kz.kbtu.webdev.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RequestMapping("/auth")
@RestController
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto requestDto) {
        System.out.println("Authentication...");
        LoginResponseDto responseDto = authService.authenticate(requestDto);

        if(Objects.nonNull(responseDto)) {
            return ResponseEntity.ok(responseDto);
        }

        return new ResponseEntity<>("Authentication failed", HttpStatus.BAD_REQUEST);
    }
}
