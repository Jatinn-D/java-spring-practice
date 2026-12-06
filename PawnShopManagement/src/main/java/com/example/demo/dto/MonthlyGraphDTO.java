package com.example.demo.dto;

public class MonthlyGraphDTO {

    private String month;
    private Double value;

    public MonthlyGraphDTO(String month, Double value) {
        this.month = month;
        this.value = value;
    }

    public String getMonth() {
        return month;
    }

    public Double getValue() {
        return value;
    }
}
