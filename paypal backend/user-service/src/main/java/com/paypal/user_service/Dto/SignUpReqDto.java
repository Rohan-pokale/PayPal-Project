package com.paypal.user_service.Dto;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SignUpReqDto {
    private String name;

    private String email;

    private String password;
}
