package kz.kbtu.webdev.backend.service;

import kz.kbtu.webdev.backend.dto.LoginRequestDto;
import kz.kbtu.webdev.backend.dto.LoginResponseDto;
import kz.kbtu.webdev.backend.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;


    public LoginResponseDto authenticate(LoginRequestDto dto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getLogin(), dto.getPassword()));
        User user = (User) userService.loadUserByUsername(dto.getLogin());
        String token = jwtService.generateToken(user);
        return new LoginResponseDto(token, user.getFullName());
    }
}
