package com.springSecurity.Spring.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PaginatedLaptopDTO {
    List<LaptopDTO> list;
    private long dataCount;
}
