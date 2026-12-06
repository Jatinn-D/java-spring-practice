package com.example.demo.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.DashboardSummaryDTO;
import com.example.demo.dto.MonthlyBillCountDTO;
import com.example.demo.dto.MonthlyGraphDTO;
import com.example.demo.entity.PawnShopEntity;
import com.example.demo.repo.PawnShopRepo;
import com.example.demo.util.FileStorageUtil;

import tools.jackson.databind.ObjectMapper;

@Service
public class PawnShopService {

    @Autowired
    private PawnShopRepo repo;
    
    

    // CREATE NEW BILL
    private final ObjectMapper mapper = new ObjectMapper();

    public PawnShopEntity createBill(
            String billJson,
            MultipartFile customerPhoto,
            MultipartFile jewelPhoto
    ) throws IOException {

        // 1️⃣ Convert JSON → Entity
        PawnShopEntity bill = mapper.readValue(billJson, PawnShopEntity.class);

        // 2️⃣ Server-side controlled fields
        bill.setBillNumber(generateBillNumber());
        bill.setBillDate(LocalDate.now());
        bill.setIsReleased(false);

        // 3️⃣ 🔥 THIS IS CRITICAL (your current crash reason)
        if (bill.getPledgeAmount() == null) {
            throw new RuntimeException("Pledge amount missing");
        }

        // 4️⃣ Save images
        if (customerPhoto != null && !customerPhoto.isEmpty()) {
            bill.setCustomerPhoto(
                FileStorageUtil.saveFile(customerPhoto, "customers")
            );
        }

        if (jewelPhoto != null && !jewelPhoto.isEmpty()) {
            bill.setJewelPhoto(
                FileStorageUtil.saveFile(jewelPhoto, "jewels")
            );
        }

        return repo.save(bill);
    }



    // GET ALL BILLS
    public List<PawnShopEntity> getAllBills() {
        return repo.findAllByOrderByBillNumberDesc();
    }

    // UPDATE BILL
    public PawnShopEntity updateBill(Long id, PawnShopEntity updatedBill) {
        PawnShopEntity existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        existing.setCustomerInitial(updatedBill.getCustomerInitial());
        existing.setCustomerName(updatedBill.getCustomerName());
        existing.setPhoneNumber(updatedBill.getPhoneNumber());
        existing.setAadharNumber(updatedBill.getAadharNumber());

        // 🔥 ADDRESS (SPLIT)
        existing.setDoorNo(updatedBill.getDoorNo());
        existing.setStreet(updatedBill.getStreet());
        existing.setArea(updatedBill.getArea());
        existing.setPincode(updatedBill.getPincode());

        existing.setPledgeAmount(updatedBill.getPledgeAmount());
        existing.setJewelleryDetails(updatedBill.getJewelleryDetails());
        existing.setJewelWeight(updatedBill.getJewelWeight());

        // release date only if present
        existing.setPledgeReleaseDate(updatedBill.getPledgeReleaseDate());

        existing.setHsm(updatedBill.getHsm());

        return repo.save(existing);
    }



    // DELETE BILL
    public void deleteBill(Long id) {
        repo.deleteById(id);
    }

    // PLEDGE RELEASE
    public PawnShopEntity releasePledge(Long id) {
        PawnShopEntity bill = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        bill.setIsReleased(true);
        bill.setPledgeReleaseDate(LocalDate.now());

        return repo.save(bill);
    }
    
    public List<PawnShopEntity> searchByName(String name) {
        return repo.findByCustomerNameContainingIgnoreCase(name);
    }
    
    public List<PawnShopEntity> searchByDate(LocalDate date) {
        return repo.findByBillDate(date);
    }
    
    public List<PawnShopEntity> searchByAmount(BigDecimal min, BigDecimal max) {
        return repo.findByPledgeAmountBetween(min, max);
    }
    
    public PawnShopEntity getBillById(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Bill not found"));
    }
    
    public DashboardSummaryDTO getDashboardSummary() {

        DashboardSummaryDTO dto = new DashboardSummaryDTO();

        dto.setTodayBills(repo.countTodayBills());
        dto.setMonthBills(repo.countMonthBills());
        dto.setYearBills(repo.countYearBills());

        dto.setTodayPledgeAmount(repo.sumTodayPledge());
        dto.setMonthPledgeAmount(repo.sumMonthPledge());
        dto.setYearPledgeAmount(repo.sumYearPledge());

        dto.setTodayReleasedAmount(repo.sumTodayReleased());
        dto.setMonthReleasedAmount(repo.sumMonthReleased());
        dto.setYearReleasedAmount(repo.sumYearReleased());

        return dto;
    }

    public List<MonthlyBillCountDTO> getLastSixMonthsGraph() {

        LocalDate fromDate = LocalDate.now().minusMonths(6);

        List<Object[]> rows = repo.lastSixMonthsBillCountNative(fromDate);

        return rows.stream()
                .map(r -> new MonthlyBillCountDTO(
                        (String) r[0],
                        ((Number) r[1]).longValue()
                ))
                .toList();
    }
    
    private String generateBillNumber() {

        String lastBill = repo.findLastBillNumber();

        if (lastBill == null) {
            return "0001";
        }

        int next = Integer.parseInt(lastBill) + 1;

        if (next > 9999) {
            throw new RuntimeException("Bill number limit reached");
        }

        return String.format("%04d", next);
    }
    
    public List<MonthlyGraphDTO> getBillsGraph() {
        LocalDate fromDate = LocalDate.now().minusMonths(6);

        return repo.lastSixMonthsBillCountNative(fromDate)
                .stream()
                .map(r -> new MonthlyGraphDTO(
                        (String) r[0],
                        ((Number) r[1]).doubleValue()
                ))
                .toList();
    }

    public List<MonthlyGraphDTO> getPledgeGraph() {
        LocalDate fromDate = LocalDate.now().minusMonths(6);

        return repo.lastSixMonthsPledge(fromDate)
                .stream()
                .map(r -> new MonthlyGraphDTO(
                        (String) r[0],
                        ((Number) r[1]).doubleValue()
                ))
                .toList();
    }

    public List<MonthlyGraphDTO> getReleasedGraph() {
        LocalDate fromDate = LocalDate.now().minusMonths(6);

        return repo.lastSixMonthsReleased(fromDate)
                .stream()
                .map(r -> new MonthlyGraphDTO(
                        (String) r[0],
                        ((Number) r[1]).doubleValue()
                ))
                .toList();
    }
    


}
