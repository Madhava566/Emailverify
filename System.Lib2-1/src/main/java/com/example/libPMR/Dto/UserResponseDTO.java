package com.example.libPMR.Dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String address;
	public static Object builder() {
		// TODO Auto-generated method stub
		return null;
	}
}
