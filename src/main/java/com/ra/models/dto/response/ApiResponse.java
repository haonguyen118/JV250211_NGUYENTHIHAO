package com.ra.models.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApiResponse <T>{
    private String message;
    private Boolean success;
    private T data;
    private int httpStatus;
}
