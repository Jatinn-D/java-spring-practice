package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.DashboardSummaryDTO;
import com.example.demo.dto.MonthlyBillCountDTO;
import com.example.demo.dto.MonthlyGraphDTO;
import com.example.demo.service.PawnShopService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private PawnShopService service;

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary() {
        return service.getDashboardSummary();
    }

    @GetMapping("/last-6-months")
    public List<MonthlyBillCountDTO> lastSixMonths() {
        return service.getLastSixMonthsGraph();
    }
    
    @GetMapping("/graph/bills")
    public List<MonthlyGraphDTO> billsGraph() {
        return service.getBillsGraph();
    }

    @GetMapping("/graph/pledge")
    public List<MonthlyGraphDTO> pledgeGraph() {
        return service.getPledgeGraph();
    }

    @GetMapping("/graph/released")
    public List<MonthlyGraphDTO> releasedGraph() {
        return service.getReleasedGraph();
    }

}
