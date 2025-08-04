package com.springSecurity.Spring.security.controller;

import com.springSecurity.Spring.security.dto.*;
import com.springSecurity.Spring.security.entity.Laptop;
import com.springSecurity.Spring.security.service.LaptopService;
import com.springSecurity.Spring.security.utill.StandResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("laptop")
public class LaptopController {
@Autowired
private LaptopService laptopService;

    @PostMapping("/create_laptop")
    private ResponseEntity<StandResponse>createInOut(@RequestBody LaptopDTO laptopDTO){
        String message=laptopService.createLaptop(laptopDTO);
        return new ResponseEntity<StandResponse>(new StandResponse(200,"Success",message),HttpStatus.CREATED);
    }


    @GetMapping(
            path = "/get-all-laptops",
            params = {"activeState","page","size"}
    )
    private ResponseEntity<StandResponse>getAllItemByPaginated(
            @RequestParam(value = "activeState")boolean activeState,
            @RequestParam(value = "page")int page,
            @RequestParam(value = "size")int size
    ){
        PaginatedLaptopDTO paginatedLaptopDTO=laptopService.getAlllaptops(activeState,page,size);
        return new ResponseEntity<StandResponse>(new StandResponse(200,"success",paginatedLaptopDTO),
                HttpStatus.ACCEPTED);
    }
    @PutMapping("/update_laptop")
    private ResponseEntity<StandResponse>updateLaptop(@RequestBody UpdateLaptopDto updateLaptopDto){
        String message=laptopService.updateLaptop(updateLaptopDto);
        return new ResponseEntity<StandResponse>(new StandResponse(200,"Success",message),HttpStatus.OK);

    }
}
