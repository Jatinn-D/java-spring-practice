package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.temporal.ChronoUnit;

import com.example.demo.entity.Bill;
import com.example.demo.repo.BillRepository;

@Service
public class BillService {

	@Autowired
	private BillRepository billRepository;

	// Define the format at the top of the class
	private static final DateTimeFormatter LOG_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy, hh:mm:ss a");

	@Transactional
	public Bill saveBill(Bill bill, Double currentThreshold) {

		if (bill.getPledgeAmount() == null) {
			bill.setPledgeAmount(0.0);
		}

		// 1. Generate Bill No for new entries
		if (bill.getId() == null) {
			// Get total count and increment
			long nextId = billRepository.count() + 1;
			bill.setIsReleased(false);

			if (bill.getIsRenewed() == null)
				bill.setIsRenewed(false);
			// Format as 4-digit number (e.g., 1 becomes "0001")
			String formattedBillNo = String.format("%04d", nextId);
			bill.setBillNo(formattedBillNo);

			if (bill.getOriginalBillId() != null) {
				billRepository.findById(bill.getOriginalBillId()).ifPresent(oldBill -> {
					oldBill.setIsRenewed(true);
					oldBill.setReleaseDate(LocalDateTime.now());
					billRepository.save(oldBill);
				});
			}
		}

		// 1. Check if the frontend already sent a manual category (H, S, or M)
		if (bill.getHsmCategory() == null || bill.getHsmCategory().trim().isEmpty()) {
			// 2. If it is empty, THEN apply the automatic math logic
			if (bill.getPledgeAmount() < currentThreshold) {
				bill.setHsmCategory("S");
			} else {
				bill.setHsmCategory("");
			}
		}

		// 2. Link articles to the bill
		if (bill.getArticles() != null) {
			bill.getArticles().forEach(article -> article.setBill(bill));
		}

		return billRepository.save(bill);
	}

	// Release logic
	public Bill releasePledge(Long id) {
		Bill bill = billRepository.findById(id).orElseThrow(() -> new RuntimeException("Bill not found"));
		bill.setIsReleased(true);
		bill.setReleaseDate(LocalDateTime.now());
		return billRepository.save(bill);
	}

	// Dynamic Search with Pagination
	public Page<Bill> searchBills(Specification<Bill> spec, Pageable pageable) {
		return billRepository.findAll(spec, pageable);
	}

	// Get other bills for the same person
	public List<Bill> getRelatedBills(String aadhar, Long currentId) {
		return billRepository.findByAadharNumberAndIdNot(aadhar, currentId);
	}

	public void syncThresholdLogic(Double oldThreshold, Double newThreshold) {
		// Force a sync for everything to clean up any NULLs or mismatches
		billRepository.forceSyncNormal(newThreshold);

		// 2. Then apply 'S' to the small ones
		billRepository.forceSyncSmall(newThreshold);
	}

	public Bill createRenewal(Bill newBill, Long oldBillId) {
		// 1. Mark old bill as renewed so it can't be renewed again
		Bill oldBill = billRepository.findById(oldBillId).orElseThrow();
		oldBill.setIsRenewed(true);
		oldBill.setReleaseDate(LocalDateTime.now());
		billRepository.save(oldBill);

		// 2. Save the new bill
		return billRepository.save(newBill);
	}

	@Transactional
	public Bill payInterest(Long billId, Integer monthsToPay) {
		Bill bill = billRepository.findById(billId).orElseThrow();

		// 1. Calculate current elapsed months (your React logic moved to Java)
		long elapsedMonths = ChronoUnit.MONTHS.between(bill.getCreatedAt(), LocalDateTime.now());
		int currentlyShowing = (int) elapsedMonths - bill.getMonthsAdjusted();

		// 2. Validation
		if (monthsToPay > currentlyShowing) {
			throw new RuntimeException("Error: Only " + currentlyShowing + " months remain.");
		}

		// 3. Update
		bill.setMonthsAdjusted(bill.getMonthsAdjusted() + monthsToPay);
		String timeNow = LocalDateTime.now().format(LOG_FORMAT);
		bill.addLog(monthsToPay + " months interest paid on " + timeNow);
		return billRepository.save(bill);
	}

	@Transactional
	public Bill payPrincipal(Long billId, Double amountPaid) {
		Bill bill = billRepository.findById(billId).orElseThrow();

		if (bill.getRemainingPledgeAmount() == null)
			bill.setRemainingPledgeAmount(bill.getPledgeAmount());

		// 1. Validation
		if (amountPaid > bill.getRemainingPledgeAmount()) {
			throw new RuntimeException(
					"Error: Amount exceeds remaining principal of " + bill.getRemainingPledgeAmount());
		}

		// 2. Update balance
		bill.setRemainingPledgeAmount(bill.getRemainingPledgeAmount() - amountPaid);
		String timeNow = LocalDateTime.now().format(LOG_FORMAT);
		bill.addLog("₹" + amountPaid + " cash paid on " + timeNow);

		// 3. Auto-Release Logic
		if (bill.getRemainingPledgeAmount() <= 0) {
			bill.setIsReleased(true);
			bill.setReleaseDate(LocalDateTime.now());
			bill.addLog("Bill automatically released (Principal fully paid)");
		}

		return billRepository.save(bill);
	}

}
