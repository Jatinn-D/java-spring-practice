package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.Bill;

public interface BillRepository extends JpaRepository<Bill, Long>, JpaSpecificationExecutor<Bill> {

	// Logic for when Threshold INCREASES (e.g., 50k -> 70k)
	// Mark bills that were previously too expensive as 'S'
	@Transactional
	@Modifying
	@Query("UPDATE Bill b SET b.hsmCategory = 'S' " + "WHERE b.pledgeAmount < :newThreshold "
			+ "AND (b.hsmCategory = '' OR b.hsmCategory IS NULL)")
	void applyLabelBelowThreshold(@Param("newThreshold") Double newThreshold);

	// Logic for when Threshold DECREASES (e.g., 50k -> 40k)
	// Clear 'S' from bills that are now above the new lower threshold
	@Transactional
	@Modifying
	@Query("UPDATE Bill b SET b.hsmCategory = '' " + "WHERE b.pledgeAmount >= :newThreshold "
			+ "AND b.hsmCategory = 'S'")
	void clearLabelAboveThreshold(@Param("newThreshold") Double newThreshold);
	
	@Transactional
	@Modifying
	@Query("UPDATE Bill b SET b.hsmCategory = 'S' WHERE b.pledgeAmount < :threshold")
	void forceSyncSmall(@Param("threshold") Double threshold);

	@Transactional
	@Modifying
	@Query("UPDATE Bill b SET b.hsmCategory = '' WHERE b.pledgeAmount >= :threshold OR b.hsmCategory IS NULL")
	void forceSyncNormal(@Param("threshold") Double threshold);
	// New: Find other bills for the same person using Aadhar
	List<Bill> findByAadharNumberAndIdNot(String aadharNumber, Long currentBillId);
	
}