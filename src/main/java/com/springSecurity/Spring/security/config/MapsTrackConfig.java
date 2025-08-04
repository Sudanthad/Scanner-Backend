package com.springSecurity.Spring.security.config;

import com.springSecurity.Spring.security.dto.LaptopDTO;
import com.springSecurity.Spring.security.entity.Laptop;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MapsTrackConfig {


    List<LaptopDTO>listDtoToPageLaptop(Page<Laptop> laptops);

}
