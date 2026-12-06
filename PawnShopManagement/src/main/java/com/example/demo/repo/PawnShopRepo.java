package com.example.demo.repo;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.PawnShopEntity;

public interface PawnShopRepo extends JpaRepository<PawnShopEntity, Long> {
	
	List<PawnShopEntity> findByCustomerNameContainingIgnoreCase(String name);
	
	List<PawnShopEntity> findByBillDate(LocalDate billDate);
	
	List<PawnShopEntity> findByPledgeAmountBetween(BigDecimal min, BigDecimal max);

	List<PawnShopEntity> findAllByOrderByBillNumberDesc();

		@Query("""
		    SELECT COALESCE(SUM(b.pledgeAmount), 0) FROM PawnShopEntity b
		    WHERE b.billDate = CURRENT_DATE
		""")
		BigDecimal sumTodayPledge();
		
		@Query("""
			    SELECT COALESCE(SUM(b.pledgeAmount), 0) FROM PawnShopEntity b
			    WHERE EXTRACT(MONTH FROM b.billDate) = EXTRACT(MONTH FROM CURRENT_DATE)
			      AND EXTRACT(YEAR FROM b.billDate) = EXTRACT(YEAR FROM CURRENT_DATE)
			""")
			BigDecimal sumMonthPledge();

			@Query("""
			    SELECT COALESCE(SUM(b.pledgeAmount), 0) FROM PawnShopEntity b
			    WHERE EXTRACT(YEAR FROM b.billDate) = EXTRACT(YEAR FROM CURRENT_DATE)
			""")
			BigDecimal sumYearPledge();

		@Query("""
		    SELECT COALESCE(SUM(b.pledgeAmount), 0) FROM PawnShopEntity b
		    WHERE b.isReleased = true AND b.pledgeReleaseDate = CURRENT_DATE
		""")
		BigDecimal sumTodayReleased();
		
		@Query("""
			    SELECT COALESCE(SUM(b.pledgeAmount), 0) FROM PawnShopEntity b
			    WHERE b.isReleased = true
			      AND EXTRACT(MONTH FROM b.pledgeReleaseDate) = EXTRACT(MONTH FROM CURRENT_DATE)
			      AND EXTRACT(YEAR FROM b.pledgeReleaseDate) = EXTRACT(YEAR FROM CURRENT_DATE)
			""")
			BigDecimal sumMonthReleased();

			@Query("""
			    SELECT COALESCE(SUM(b.pledgeAmount), 0) FROM PawnShopEntity b
			    WHERE b.isReleased = true
			      AND EXTRACT(YEAR FROM b.pledgeReleaseDate) = EXTRACT(YEAR FROM CURRENT_DATE)
			""")
			BigDecimal sumYearReleased();
			
			@Query("""
				    SELECT COUNT(b) FROM PawnShopEntity b 
				    WHERE b.billDate = CURRENT_DATE
				""")
				long countTodayBills();
		
		@Query("""
			    SELECT COUNT(b) FROM PawnShopEntity b
			    WHERE EXTRACT(MONTH FROM b.billDate) = EXTRACT(MONTH FROM CURRENT_DATE)
			      AND EXTRACT(YEAR FROM b.billDate) = EXTRACT(YEAR FROM CURRENT_DATE)
			""")
			long countMonthBills();

			@Query("""
			    SELECT COUNT(b) FROM PawnShopEntity b
			    WHERE EXTRACT(YEAR FROM b.billDate) = EXTRACT(YEAR FROM CURRENT_DATE)
			""")
			long countYearBills();
			
			@Query(
				    value = """
				        SELECT 
				            TO_CHAR(bill_date, 'Mon YYYY') AS month,
				            COUNT(*) AS count
				        FROM bills
				        WHERE bill_date >= :fromDate
				        GROUP BY TO_CHAR(bill_date, 'Mon YYYY')
				        ORDER BY MIN(bill_date)
				    """,
				    nativeQuery = true
				)
				List<Object[]> lastSixMonthsBillCountNative(@Param("fromDate") LocalDate fromDate);
				
				@Query(
						  value = """
						    SELECT bill_number
						    FROM bills
						    ORDER BY id DESC
						    LIMIT 1
						  """,
						  nativeQuery = true
						)
						String findLastBillNumber();
				
				
				@Query(
						  value = """
						    SELECT TO_CHAR(bill_date, 'Mon YYYY') AS month,
						           SUM(pledge_amount) AS total
						    FROM bills
						    WHERE bill_date >= :fromDate
						    GROUP BY TO_CHAR(bill_date, 'Mon YYYY')
						    ORDER BY MIN(bill_date)
						  """,
						  nativeQuery = true
						)
						List<Object[]> lastSixMonthsPledge(@Param("fromDate") LocalDate fromDate);
						
				
						@Query(
								  value = """
								    SELECT TO_CHAR(pledge_release_date, 'Mon YYYY') AS month,
								           SUM(pledge_amount) AS total
								    FROM bills
								    WHERE is_released = true
								      AND pledge_release_date >= :fromDate
								    GROUP BY TO_CHAR(pledge_release_date, 'Mon YYYY')
								    ORDER BY MIN(pledge_release_date)
								  """,
								  nativeQuery = true
								)
								List<Object[]> lastSixMonthsReleased(@Param("fromDate") LocalDate fromDate);
								
								@Query("""
										SELECT b FROM PawnShopEntity b
										WHERE LOWER(b.customerName) LIKE LOWER(CONCAT('%', :q, '%'))
										   OR LOWER(b.street) LIKE LOWER(CONCAT('%', :q, '%'))
										   OR LOWER(b.area) LIKE LOWER(CONCAT('%', :q, '%'))
										   OR b.pincode LIKE CONCAT('%', :q, '%')
										""")
										List<PawnShopEntity> globalSearch(@Param("q") String q);

}
