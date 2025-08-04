package com.springSecurity.Spring.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LaptopDTO {
    private long id;
    private String serialNumber;
    private String assetNumber;
    private String branch;
    private String location;
    private String designation;
    private String deviceOwnerEPF;
    private String deviceOwnerName;
    private String deviceType;
    private boolean activeState;
    private String status;
    private String userStatus;
    private String deviceStatus;


    }

