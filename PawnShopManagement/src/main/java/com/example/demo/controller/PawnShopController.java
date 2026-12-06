package com.example.demo.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.PawnShopEntity;
import com.example.demo.service.PawnShopService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bills")
public class PawnShopController {

    @Autowired
    private PawnShopService service;
    
    // CREATE BILL
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PawnShopEntity createBill(
        @RequestPart("bill") String billJson,
        @RequestPart(value = "customerPhoto", required = false) MultipartFile customerPhoto,
        @RequestPart(value = "jewelPhoto", required = false) MultipartFile jewelPhoto
    ) throws IOException {

        return service.createBill(billJson, customerPhoto, jewelPhoto);
    }


    // GET ALL BILLS
    @GetMapping
    public List<PawnShopEntity> getAllBills() {
        return service.getAllBills();
    }

    // UPDATE BILL
    @PutMapping("/{id}")
    public PawnShopEntity updateBill(
            @PathVariable Long id,
            @Valid @RequestBody PawnShopEntity bill) {
        return service.updateBill(id, bill);
    }

    // DELETE BILL
    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id) {
        service.deleteBill(id);
    }

    // PLEDGE RELEASE
    @PutMapping("/{id}/release")
    public PawnShopEntity releasePledge(@PathVariable Long id) {
        return service.releasePledge(id);
    }
    
    @GetMapping("/search/by-name")
    public List<PawnShopEntity> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping("/search/by-date")
    public List<PawnShopEntity> searchByDate(@RequestParam String date) {
        return service.searchByDate(LocalDate.parse(date));
    }
    
    @GetMapping("/search/by-amount")
    public List<PawnShopEntity> searchByAmount(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        return service.searchByAmount(min, max);
    }
    
    @GetMapping("/{id}")
    public PawnShopEntity getById(@PathVariable Long id) {
        return service.getBillById(id);
    }

}
