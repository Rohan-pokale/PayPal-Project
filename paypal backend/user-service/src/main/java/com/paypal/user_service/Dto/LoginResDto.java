package com.paypal.user_service.Dto;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LoginResDto {
    private String token;
    private String role;
}
