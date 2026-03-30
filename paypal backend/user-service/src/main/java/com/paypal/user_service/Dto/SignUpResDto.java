package com.paypal.user_service.Dto;

import com.paypal.user_service.Entity.Role;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SignUpResDto {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private String msg;

}
