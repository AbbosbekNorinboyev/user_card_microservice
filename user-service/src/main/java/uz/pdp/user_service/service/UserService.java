package uz.pdp.user_service.service;

import org.springframework.http.ResponseEntity;
import uz.pdp.user_service.dto.ApiResponse;
import uz.pdp.user_service.dto.UserCreateDTO;
import uz.pdp.user_service.entity.Users;

import java.util.List;

public interface UserService {
    ApiResponse<UserCreateDTO> createUser(UserCreateDTO userCreateDTO);

    ApiResponse<UserCreateDTO> getUser(Integer id);
    ApiResponse<List<UserCreateDTO>> getAllUser();

    ApiResponse<UserCreateDTO> updateUser(UserCreateDTO userCreateDTO);
    ApiResponse<UserCreateDTO> deleteUser(Integer id);
    List<Integer> ids();

}
