package kz.kbtu.webdev.backend.mapper;


import kz.kbtu.webdev.backend.dto.UserProfileDto;
import kz.kbtu.webdev.backend.entity.Role;
import kz.kbtu.webdev.backend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "username", target = "login")
//    @Mapping(target = "age", ignore = true)
    @Mapping(target = "admin", expression = "java(isAdmin(user))")
    UserProfileDto toDto(User user);

    default boolean isAdmin(User user) {
        for (Role role : user.getRoles()) {
            if(role.getName().equals("ROLE_ADMIN")) {
                return true;
            }
        }

        return false;
    }
}
