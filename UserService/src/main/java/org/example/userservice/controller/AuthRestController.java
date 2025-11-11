package org.example.userservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.userservice.dto.ResponseBasketDTO;
import org.example.userservice.dto.ResponseClientUserDTO;
import org.example.userservice.dto.UserDTO;
import org.example.userservice.model.User;
import org.example.userservice.service.UserService;
import org.example.userservice.util.UserValidator;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@Tag(name = "Auth", description = "API для регистрации и аутентификации пользователей")
@RequestMapping("/api/users")
public class AuthRestController {

    private final UserService userService;
    private final UserValidator userValidator;
    private final ModelMapper modelMapper;

    @Autowired
    public AuthRestController(UserService userService, UserValidator userValidator, ModelMapper modelMapper) {
        this.userService = userService;
        this.userValidator = userValidator;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получение пользователя по ID")
    public ResponseEntity<UserDTO> getUserById(@PathVariable("id") int id) {
        Optional<User> user = userService.findById(id);
        if (user.isPresent()) {
            UserDTO userDTO = convertFrom(user.get());
            return ResponseEntity.ok(userDTO);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/register")
    @Operation(summary = "Регистрация нового пользователя")
    public ResponseEntity<?> register(@RequestBody @Valid UserDTO userDTO,
                                      BindingResult bindingResult) {
        userValidator.validate(convertFrom(userDTO), bindingResult);

        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        User savedUser = userService.save(convertFrom(userDTO));
        ResponseBasketDTO responseBasketDTO = userService.createBasketForUser(savedUser);
        ResponseClientUserDTO clientDTO = new ResponseClientUserDTO(
                savedUser.getUsername(),
                savedUser.getPassword(),
                responseBasketDTO.getBasketId()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(clientDTO);
    }

    @PostMapping("/login")
    @Operation(summary = "Вход пользователя")
    public ResponseEntity<?> login(@RequestBody @Valid UserDTO userDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        Optional<User> userFromDb = userService.findByUsername(userDTO.getUsername());
        if (!userFromDb.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Пользователь не найден");
        }

        ResponseBasketDTO responseBasketDTO = userService.getBasketForUser(userFromDb.get().getId());
        ResponseClientUserDTO clientDTO = new ResponseClientUserDTO(
                userFromDb.get().getUsername(),
                userFromDb.get().getPassword(),
                responseBasketDTO.getBasketId()
        );

        return ResponseEntity.ok(clientDTO);
    }

    private UserDTO convertFrom(User user) {
        return modelMapper.map(user, UserDTO.class);
    }

    private User convertFrom(UserDTO userDTO) {
        return modelMapper.map(userDTO, User.class);
    }
}
