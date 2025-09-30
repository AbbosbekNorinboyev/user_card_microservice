package uz.pdp.user_service.mapper;

import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Component;
import uz.pdp.user_service.dto.UserCreateDTO;
import uz.pdp.user_service.entity.Users;

@Component
@RequiredArgsConstructor
public class UserMapper {

    public Users toEntity(UserCreateDTO userCreateDTO) {
        return Users.builder()
                .id(userCreateDTO.getId())
                .firstname(userCreateDTO.getFirstName())
                .lastname(userCreateDTO.getLastName())
                .age(userCreateDTO.getAge())
                .build();
    }

    public UserCreateDTO toDto(Users user) {
        return UserCreateDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstname())
                .lastName(user.getLastname())
                .age(user.getAge())
                .build();
    }
}
