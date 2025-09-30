package uz.pdp.user_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.user_service.config.CardClient;
import uz.pdp.user_service.dto.ApiResponse;
import uz.pdp.user_service.dto.UserCreateDTO;
import uz.pdp.user_service.entity.Users;
import uz.pdp.user_service.mapper.UserMapper;
import uz.pdp.user_service.repository.UsersRepository;
import uz.pdp.user_service.service.UserService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UsersRepository usersRepository;
    private final CardClient cardClient;

    @Override
    public ApiResponse<UserCreateDTO> createUser(UserCreateDTO userCreateDTO) {
        Users user = userMapper.toEntity(userCreateDTO);
        usersRepository.save(user);
        return ApiResponse.<UserCreateDTO>builder()
                .code(200)
                .message("Ok")
                .success(true)
                .data(this.userMapper.toDto(user))
                .build();
    }

    @Override
    public ApiResponse<UserCreateDTO> getUser(Integer id) {
        Users user = usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
        return ApiResponse.<UserCreateDTO>builder()
                .code(200)
                .message("Ok")
                .success(true)
                .data(this.userMapper.toDto(user))
                .build();
    }


    @Override
    public ApiResponse<List<UserCreateDTO>> getAllUser() {
        List<Users> users = usersRepository.findAll();
        if (users.isEmpty()) {
            return ApiResponse.<List<UserCreateDTO>>builder()
                    .code(-1)
                    .message("Not found users")
                    .success(false)
                    .build();
        }
        return ApiResponse.<List<UserCreateDTO>>builder()
                .code(200)
                .message("Ok")
                .success(true)
                .data(users.stream().map(userMapper::toDto).toList())
                .build();
    }

    @Override
    public ApiResponse<UserCreateDTO> updateUser(UserCreateDTO userCreateDTO) {
        Users existingUser = usersRepository.findById(userCreateDTO.getId())
                .orElseThrow(() -> new RuntimeException("User not found: " + userCreateDTO.getId()));
        existingUser.setAge(userCreateDTO.getAge());
        existingUser.setFirstname(userCreateDTO.getFirstName());
        existingUser.setLastname(userCreateDTO.getLastName());
        Users savedUser = usersRepository.save(existingUser);
        return ApiResponse.<UserCreateDTO>builder()
                .code(200)
                .message("User successfully updated")
                .success(true)
                .data(userMapper.toDto(savedUser))
                .build();
    }

    @Override
    public ApiResponse<UserCreateDTO> deleteUser(Integer id) {
        try {
            cardClient.deleteCardByUserId(id);
            Users user = usersRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found: " + id));
            usersRepository.delete(user);
            return ApiResponse.<UserCreateDTO>builder()
                    .code(200)
                    .message("User successfully deleted")
                    .success(true)
                    .data(userMapper.toDto(user))
                    .build();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Integer> ids() {
        return usersRepository.ids();
    }
}
