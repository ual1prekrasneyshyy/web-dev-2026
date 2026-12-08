package kz.kbtu.webdev.backend.service;

import kz.kbtu.webdev.backend.dto.CreateUserDto;
import kz.kbtu.webdev.backend.dto.UserProfileDto;
import kz.kbtu.webdev.backend.entity.User;
import kz.kbtu.webdev.backend.mapper.UserMapper;
import kz.kbtu.webdev.backend.repository.RoleRepository;
import kz.kbtu.webdev.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> checkUserPresence = userRepository.findByUsername(username);

        if(checkUserPresence.isEmpty()) {
            throw new UsernameNotFoundException("User not found!");
        }

        return checkUserPresence.get();
    }

    public String createUser(CreateUserDto dto) throws Exception {
        if(userRepository.existsByUsername(dto.getLogin())) {
            return "User with with login: " + dto.getLogin() + " already exists!";
        }

        if(Objects.nonNull(dto.getFullName())) {
            for (String namePart : dto.getFullName().split("\\s+")) {
                if (dto.getPassword().toLowerCase().contains(namePart.toLowerCase())) {
                    return "Password must not contain a part of your name";
                }
            }
        }

        if (dto.getPassword().toLowerCase().contains(dto.getLogin())) {
            return "Password must not contain a login";
        }

        if(dto.getPassword().length() < 6) {
            return "Password is weak";
        }

        if(!dto.getPassword().equals(dto.getConfirmPassword())) {
            return "Password not confirmed!";
        }

        if(dto.getBirthDate().isAfter(LocalDate.now())) {
            return "Birth date can not be in a future";
        }

        User u = new User();
        u.setUsername(dto.getLogin());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setFullName(dto.getFullName());
        u.setBirthDate(dto.getBirthDate());
        u.addRole(roleRepository.findByName("ROLE_USER").orElseThrow(() -> new Exception("Role user does not exists")));
        userRepository.save(u);
        return "OK";
    }

    public UserProfileDto getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication instanceof AnonymousAuthenticationToken){
            return null;
        }

        User user = (User) authentication.getPrincipal();
        return userMapper.toDto(user);
    }
}
