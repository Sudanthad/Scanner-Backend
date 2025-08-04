package com.springSecurity.Spring.security.service.utill;

import com.springSecurity.Spring.security.config.MapsTrackConfig;
import com.springSecurity.Spring.security.dto.*;

import com.springSecurity.Spring.security.entity.Laptop;
import com.springSecurity.Spring.security.repo.LaptopRepo;
import com.springSecurity.Spring.security.service.LaptopService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

@Service
public class LaptopImpl implements LaptopService {
    @Autowired
    private LaptopRepo laptopRepo;

    @Autowired
    private MapsTrackConfig mapsTrackConfig;
    @Autowired
    private ModelMapper modelMapper;


    @Override
    public PaginatedLaptopDTO getAlllaptops(boolean activeState, int page, int size) {
        Page<Laptop> laptops = laptopRepo.findAllByActiveStateEquals(activeState, PageRequest.of(page, size));
        if (laptops.getSize() < 1) {
            throw new RuntimeException("No Data Found");
        }
        PaginatedLaptopDTO paginatedLaptopDTO = new PaginatedLaptopDTO(
                mapsTrackConfig.listDtoToPageLaptop(laptops),
                laptopRepo.countAllByActiveStateEquals(activeState)

        );
        return paginatedLaptopDTO;
    }

    @Override
    public String createLaptop(LaptopDTO laptopDTO) {
        Laptop laptop = modelMapper.map(laptopDTO, Laptop.class);
        if (!laptopRepo.existsById(laptop.getId())) {
            laptopRepo.save(laptop);
            return laptop + "Item Save Successfully";
        } else {
            throw new RuntimeException("Alread added");
        }
    }

    @Transactional
    @Override
    public String updateLaptop(UpdateLaptopDto updateLaptopDto) {
        // First find the existing entity
        Laptop existingLaptop = laptopRepo.findById(updateLaptopDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Laptop not found with ID: " + updateLaptopDto.getId()));

        // Update only the non-null fields from DTO to existing entity
        modelMapper.map(updateLaptopDto, existingLaptop);

        // Save the updated entity
        laptopRepo.save(existingLaptop);

        return existingLaptop.getId() + " Update Success";
    }
}





