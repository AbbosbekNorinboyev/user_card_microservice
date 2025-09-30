package uz.pdp.user_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.pdp.user_service.dto.ApiResponse;
import uz.pdp.user_service.dto.UserCreateDTO;
import uz.pdp.user_service.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ApiResponse<UserCreateDTO> createUser(@RequestBody UserCreateDTO userCreateDTO) {
        return userService.createUser(userCreateDTO);
    }

    @GetMapping("/{id}")
    public ApiResponse<UserCreateDTO> getUser(@PathVariable Integer id) {
        return userService.getUser(id);
    }

    @GetMapping
    public ApiResponse<List<UserCreateDTO>> getAllUser() {
        return userService.getAllUser();
    }

    @PutMapping
    public ApiResponse<UserCreateDTO> updateUser(@RequestBody UserCreateDTO userCreateDTO) {
        return userService.updateUser(userCreateDTO);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<UserCreateDTO> deleteUser(@PathVariable Integer id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/ids/list")
    public List<Integer> getIds() {
        return userService.ids();
    }
}
