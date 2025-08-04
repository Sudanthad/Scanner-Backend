package com.springSecurity.Spring.security.service;

import com.springSecurity.Spring.security.dto.LaptopDTO;
import com.springSecurity.Spring.security.dto.PaginatedLaptopDTO;
import com.springSecurity.Spring.security.dto.UpdateLaptopDto;

public interface LaptopService {

    PaginatedLaptopDTO getAlllaptops(boolean activeState, int page, int size);


    String createLaptop(LaptopDTO laptopDTO);

    String updateLaptop(UpdateLaptopDto updateLaptopDto);
}
