package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest; // Added for explicit pagination
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort; // Added for explicit sorting
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Bill;
import com.example.demo.repo.BillRepository;
import com.example.demo.service.BillService;
import com.example.demo.service.S3Service;
import com.example.demo.specification.BillSpecification;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "http://localhost:5173")
public class BillController {

	@Autowired
	private S3Service s3Service;

	@Autowired
	private BillRepository billRepository;

	@Autowired
	private BillService billService;

	// 1. Get a Signed URL for any type of photo
	// subFolder will be 'customer', 'identity', or 'articles'
	@GetMapping("/presign-upload")
	public String getUploadUrl(@RequestParam String fileName, @RequestParam String tempBillId,
			@RequestParam String subFolder) {

		// Organizes files in Supabase: bills/temp_12345/articles/ring.jpg
		String uniqueKey = "bills/" + tempBillId + "/" + subFolder + "/" + System.currentTimeMillis() + "_" + fileName;
		return s3Service.generateUploadUrl(uniqueKey);
	}

	// 2. Save the Full Bill with all Articles
	@PostMapping("/save")
	public ResponseEntity<Bill> saveBill(@Valid @RequestBody Bill bill, @RequestParam Double currentThreshold) {
		// We removed the manual hsmCategory and Article logic from here
		// because it is now correctly handled inside billService.saveBill

		Bill savedBill = billService.saveBill(bill, currentThreshold);
		return ResponseEntity.ok(savedBill);
	}

	// Add this below your existing /save endpoint
	@PutMapping("/{id}")
	public ResponseEntity<Bill> updateBill(@PathVariable Long id, @Valid @RequestBody Bill bill,
			@RequestParam Double currentThreshold) {

		// 1. Explicitly set the ID from the URL to ensure it updates the existing row
		bill.setId(id);

		// 2. Pass it to the service (which now contains your new HSM logic)
		Bill updatedBill = billService.saveBill(bill, currentThreshold);

		return ResponseEntity.ok(updatedBill);
	}

	// 3. Get all bills for the Gallery
	@GetMapping("/all")
	public List<Bill> getAllBills() {
		return billRepository.findAll();
	}

	// 4. Get View URL for a specific photo path
	@GetMapping("/view")
	public String getReadUrl(@RequestParam String key) {
		return s3Service.generateReadUrl(key);
	}

	// 5.
	@PostMapping("/update-threshold")
	public String updateThreshold(@RequestParam Double oldVal, @RequestParam Double newVal) {
		billService.syncThresholdLogic(oldVal, newVal);
		return "Database synchronized successfully with new threshold: " + newVal;
	}

	// Add these to BillController.java
	// 6.
	@GetMapping("/search")
	public Page<Bill> search(@RequestParam(required = false) String query,
			@RequestParam(required = false) List<String> columns, @RequestParam(required = false) Double minAmount,
			@RequestParam(required = false) Double maxAmount, @RequestParam(required = false) String status,
			@RequestParam(required = false) String pledgeStartDate,
			@RequestParam(required = false) String pledgeEndDate,
			@RequestParam(required = false) String releaseStartDate,
			@RequestParam(required = false) String releaseEndDate, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "20") int size, @RequestParam(defaultValue = "createdAt,desc") String sort) {

		String[] sortParams = sort.split(",");
		Sort.Direction direction = sortParams.length > 1 && sortParams[1].equalsIgnoreCase("asc") ? Sort.Direction.ASC
				: Sort.Direction.DESC;

		Pageable explicitPageable = PageRequest.of(page, size, Sort.by(direction, sortParams[0]));

		// Pass all parameters to the new advancedSearch method
		Specification<Bill> spec = BillSpecification.advancedSearch(query, columns, minAmount, maxAmount, status,
				pledgeStartDate, pledgeEndDate, releaseStartDate, releaseEndDate);

		return billService.searchBills(spec, explicitPageable);
	}

	// 7. Release Pledge Action
	@PostMapping("/{id}/release")
	public Bill release(@PathVariable Long id) {
		return billService.releasePledge(id);
	}

	// 8. Get Related Bills for Details Page
	@GetMapping("/related")
	public List<Bill> getRelated(@RequestParam String aadhar, @RequestParam Long excludeId) {
		return billService.getRelatedBills(aadhar, excludeId);
	}

	// 9. Get Single Bill for Detail View
	@GetMapping("/{id}")
	public Bill getBillById(@PathVariable Long id) {
		return billRepository.findById(id).orElseThrow();
	}

	// Inside BillController.java

	@PostMapping("/{id}/pay-interest")
	public ResponseEntity<?> payInterest(@PathVariable Long id, @RequestParam Integer months) {
		try {
			Bill updatedBill = billService.payInterest(id, months);
			return ResponseEntity.ok(updatedBill);
		} catch (RuntimeException e) {
			// This sends your custom error message (e.g., "Only 5 months remain") to React
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@PostMapping("/{id}/pay-principal")
	public ResponseEntity<?> payPrincipal(@PathVariable Long id, @RequestParam Double amount) {
		try {
			Bill updatedBill = billService.payPrincipal(id, amount);
			return ResponseEntity.ok(updatedBill);
		} catch (RuntimeException e) {
			// This sends your "Amount exceeds remaining principal" error to React
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

}
