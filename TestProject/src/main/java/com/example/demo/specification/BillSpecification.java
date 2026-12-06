package com.example.demo.specification;

import com.example.demo.entity.Bill;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BillSpecification {

	// --- YOUR EXISTING METHODS ---
	public static Specification<Bill> hasTextInColumn(String column, String text) {
		return (root, query, cb) -> {
			if (text == null || text.isEmpty())
				return null;
			return cb.like(cb.lower(root.get(column).as(String.class)), "%" + text.toLowerCase() + "%");
		};
	}

	public static Specification<Bill> isReleased(Boolean released) {
		return (root, query, cb) -> {
			if (released == null)
				return null;
			return cb.equal(root.get("isReleased"), released);
		};
	}

	// --- NEW METHOD FOR GLOBAL SEARCH & FILTERS ---
	public static Specification<Bill> advancedSearch(String query, List<String> columns, Double minAmount,
			Double maxAmount, String status, String pledgeStartDate, String pledgeEndDate, String releaseStartDate,
			String releaseEndDate) {

		return (root, cq, cb) -> {
			List<Predicate> predicates = new ArrayList<>();

			// 1. Text Search (Global or Specific Columns)
			if (query != null && !query.trim().isEmpty()) {
				String pattern = "%" + query.toLowerCase() + "%";
				List<Predicate> searchPredicates = new ArrayList<>();

				if (columns != null && !columns.isEmpty()) {
					for (String col : columns) {
						searchPredicates.add(cb.like(cb.lower(root.get(col).as(String.class)), pattern));
					}
				} else {
					// Global Search
					searchPredicates.add(cb.like(cb.lower(root.get("billNo").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("customerName").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("customerInitial").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("mobileNo").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("altMobileNo").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("aadharNumber").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("emailId").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("relativeName").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("doorNo").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("address").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("area").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("pincode").as(String.class)), pattern));
					searchPredicates.add(cb.like(cb.lower(root.get("hsmCategory").as(String.class)), pattern));
				}
				predicates.add(cb.or(searchPredicates.toArray(new Predicate[0])));
			}

			// 2. Amount Filters
			if (minAmount != null)
				predicates.add(cb.greaterThanOrEqualTo(root.get("pledgeAmount"), minAmount));
			if (maxAmount != null)
				predicates.add(cb.lessThanOrEqualTo(root.get("pledgeAmount"), maxAmount));

			// 3. Status Filters
			if (status != null && !status.trim().isEmpty()) {
				if (status.equalsIgnoreCase("ACTIVE")) {
					// Must not be released AND must not be renewed (handles nulls safely)
					predicates.add(cb.or(cb.isNull(root.get("isReleased")), cb.isFalse(root.get("isReleased"))));
					predicates.add(cb.or(cb.isNull(root.get("isRenewed")), cb.isFalse(root.get("isRenewed"))));
				} else if (status.equalsIgnoreCase("RELEASED")) {
					predicates.add(cb.isTrue(root.get("isReleased")));
				} else if (status.equalsIgnoreCase("RENEWED")) {
					predicates.add(cb.isTrue(root.get("isRenewed")));
				}
			}

			// 4. Pledge Date (createdAt) Filters
			if (pledgeStartDate != null && !pledgeStartDate.trim().isEmpty()) {
				LocalDateTime start = LocalDate.parse(pledgeStartDate).atStartOfDay();
				predicates.add(cb.greaterThanOrEqualTo(root.get("createdAt"), start));
			}
			if (pledgeEndDate != null && !pledgeEndDate.trim().isEmpty()) {
				LocalDateTime end = LocalDate.parse(pledgeEndDate).atTime(23, 59, 59);
				predicates.add(cb.lessThanOrEqualTo(root.get("createdAt"), end));
			}

			// 5. Release Date Filters
			if (releaseStartDate != null && !releaseStartDate.trim().isEmpty()) {
				LocalDateTime start = LocalDate.parse(releaseStartDate).atStartOfDay();
				predicates.add(cb.greaterThanOrEqualTo(root.get("releaseDate"), start));
			}
			if (releaseEndDate != null && !releaseEndDate.trim().isEmpty()) {
				LocalDateTime end = LocalDate.parse(releaseEndDate).atTime(23, 59, 59);
				predicates.add(cb.lessThanOrEqualTo(root.get("releaseDate"), end));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}
}