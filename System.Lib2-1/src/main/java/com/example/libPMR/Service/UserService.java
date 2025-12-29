package com.example.libPMR.Service;




import java.util.List;

import com.example.libPMR.Dto.UserRequestDTO;
import com.example.libPMR.Dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO dto);
    UserResponseDTO getUserById(Long id);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO updateUser(Long id, UserRequestDTO dto);
    void deleteUser(Long id);
}
