package com.springSecurity.Spring.security.utill;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StandResponse {
    private int code;
    private String message;
    private Object data;
}
