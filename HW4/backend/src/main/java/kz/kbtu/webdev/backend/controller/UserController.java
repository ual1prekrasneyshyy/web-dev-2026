package kz.kbtu.webdev.backend.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import kz.kbtu.webdev.backend.dto.CreateUserDto;
import kz.kbtu.webdev.backend.dto.UserProfileDto;
import kz.kbtu.webdev.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<?> profile() {
        UserProfileDto profile = userService.getCurrentUser();

        if(Objects.isNull(profile)) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        return ResponseEntity.ok(profile);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody CreateUserDto dto) {
        try {
            String msg = userService.createUser(dto);
            if (msg.equals("OK")) {
                return new ResponseEntity<>(HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(msg, HttpStatus.BAD_REQUEST);
            }
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
