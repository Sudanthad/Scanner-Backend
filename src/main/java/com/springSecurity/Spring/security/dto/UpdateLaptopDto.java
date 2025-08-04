package com.springSecurity.Spring.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UpdateLaptopDto {
    private long id;
    private String serialNumber;
    private String status;
}
