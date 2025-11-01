package com.yog.eureka.feignclient.springcloudorderservicefeignclient.entity;


import lombok.Data;

@Data
public class Cart {

    private Integer cartId;
    private String cartCode;
    private Double cartCost;
}