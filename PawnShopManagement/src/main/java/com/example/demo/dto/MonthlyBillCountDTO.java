package com.example.demo.dto;

public class MonthlyBillCountDTO {

    private String month;
    private Long count;

    // 🔴 THIS CONSTRUCTOR IS REQUIRED FOR JPQL
    public MonthlyBillCountDTO(String month, Long count) {
        this.month = month;
        this.count = count;
    }

    // default constructor (good practice)
    public MonthlyBillCountDTO() {}

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }
}
