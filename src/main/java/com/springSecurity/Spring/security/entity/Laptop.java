package com.springSecurity.Spring.security.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "Laptop")
public class Laptop {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private long id;

    @Column(name = "serial_number", unique = true, nullable = false)
    private String serialNumber;

    @Column(name = "asset_number", unique = true)
    private String assetNumber;

    @Column(name = "branch")
    private String branch;

    @Column(name = "location")
    private String location;

    @Column(name = "designation")
    private String designation;

    @Column(name = "deviceOwnerEPF")
    private String deviceOwnerEPF;

    @Column(name = "deviceOwnerName")
    private String deviceOwnerName;

    @Column(name = "deviceType")
    private String deviceType;

    @Column(name = "active_state")
    private boolean activeState;

    @Column(name = "status")
    private String status;

    @Column(name = "userStatus")
    private String userStatus;

    @Column(name = "deviceStatus")
    private String deviceStatus;
}
