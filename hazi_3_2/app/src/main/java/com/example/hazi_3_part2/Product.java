package com.example.hazi_3_part2;

public class Product {
    private  String code;
    private String name;
    private Double price;

    public Product(String code, String name, Double price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
}
