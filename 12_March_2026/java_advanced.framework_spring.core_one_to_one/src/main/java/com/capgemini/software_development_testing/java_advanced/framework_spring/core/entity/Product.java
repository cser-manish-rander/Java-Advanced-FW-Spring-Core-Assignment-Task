package com.capgemini.software_development_testing.java_advanced.framework_spring.core.entity;


import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product implements Serializable {

    private Integer id;
    private String brand;
    private String name;
    private Double price;

}