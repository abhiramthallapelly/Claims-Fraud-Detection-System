package com.hackathon.claimsfraud.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FieldErrorDto {
    private String field;
    private String message;
}
