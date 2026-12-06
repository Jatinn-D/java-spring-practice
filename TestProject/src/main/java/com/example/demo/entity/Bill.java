package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.BatchSize;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "bills")
public class Bill {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Type and Basic Info
	private String goldSilverType;
	private String customerInitial;
	private String customerName;

	@Pattern(regexp = "^$|^[0-9]{10}$", message = "Alternative mobile must be 10 digits")
	private String altMobileNo;
	private String emailId;
	private String relationType; // S/o, D/o, W/o
	private String relativeName;

	// Address Fields
	private String doorNo;
	private String area;
	private String address;

	@Column(name = "bill_no")
	private String billNo;

	@JsonProperty("isReleased")
	private Boolean isReleased = false;
	private LocalDateTime releaseDate;

	private String hsmCategory = "";

	@Pattern(regexp = "^$|^[0-9]{10}$", message = "Phone number must be exactly 10 digits")
	private String mobileNo;

	@Pattern(regexp = "^[0-9]{12}$", message = "Aadhar must be exactly 12 digits")
	private String aadharNumber;

	@Pattern(regexp = "^[1-9][0-9]{5}$", message = "Pincode must be 6 digits and cannot start with 0")
	private String pincode;

	// Correct: Use @Positive for Double/Numeric types
	@Positive(message = "Pledge amount must be positive")
	private Double pledgeAmount;

	@Positive(message = "Present value must be positive")
	private Double presentValue;

	@PositiveOrZero(message = "Total net weight must be positive")
	private Double totalNetWeight;

	// Photos
	private String customerPhotoPath;
	private String idFrontPath;
	private String idBackPath;

	private LocalDateTime createdAt;

	@BatchSize(size = 20)
	@OneToMany(mappedBy = "bill", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Article> articles = new ArrayList<>();

	@JsonProperty("isRenewed")
	private Boolean isRenewed = false; // Default to false

	// Inside your Bill class
	@Transient // This ensures it doesn't try to save this to its own table column
	private Long originalBillId;
	
	private Double remainingPledgeAmount; // Initialized to pledgeAmount on first save
	private Integer monthsAdjusted = 0;// Total months of interest already paid

	@OneToMany(mappedBy = "bill", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("paymentDate DESC")
	private List<PaymentLog> paymentLogs = new ArrayList<>();

	public Double getRemainingPledgeAmount() {
		return remainingPledgeAmount;
	}

	public void setRemainingPledgeAmount(Double remainingPledgeAmount) {
		this.remainingPledgeAmount = remainingPledgeAmount;
	}

	public List<PaymentLog> getPaymentLogs() {
		return paymentLogs;
	}

	public void setPaymentLogs(List<PaymentLog> paymentLogs) {
		this.paymentLogs = paymentLogs;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Integer getMonthsAdjusted() {
		return monthsAdjusted;
	}

	public void setMonthsAdjusted(Integer monthsAdjusted) {
		this.monthsAdjusted = monthsAdjusted;
	}

	// Helper method for the Service to use
	public void addLog(String message) {
	    PaymentLog log = new PaymentLog(message, LocalDateTime.now(), this);
	    this.paymentLogs.add(log);
	}
	
	public Long getOriginalBillId() {
		return originalBillId;
	}

	public void setOriginalBillId(Long originalBillId) {
		this.originalBillId = originalBillId;
	}

	public Boolean getIsRenewed() {
		return isRenewed;
	}

	public void setIsRenewed(Boolean isRenewed) {
		this.isRenewed = isRenewed != null ? isRenewed : false;
	}

	@PrePersist
	protected void onCreate() {
		this.createdAt = LocalDateTime.now();
		if (this.remainingPledgeAmount == null) {
	        this.remainingPledgeAmount = this.pledgeAmount;
	    }
	}

	public String getHsmCategory() {
		return hsmCategory;
	}

	public void setHsmCategory(String hsmCategory) {
		this.hsmCategory = hsmCategory;
	}

	// Standard Getters and Setters...
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getGoldSilverType() {
		return goldSilverType;
	}

	public void setGoldSilverType(String goldSilverType) {
		this.goldSilverType = goldSilverType;
	}

	public String getCustomerInitial() {
		return customerInitial;
	}

	public void setCustomerInitial(String customerInitial) {
		this.customerInitial = customerInitial;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAltMobileNo() {
		return altMobileNo;
	}

	public void setAltMobileNo(String altMobileNo) {
		this.altMobileNo = altMobileNo;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getRelationType() {
		return relationType;
	}

	public void setRelationType(String relationType) {
		this.relationType = relationType;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public Boolean getIsReleased() {
		return isReleased;
	}

	public void setIsReleased(Boolean isReleased) {
		this.isReleased = isReleased != null ? isReleased : false;
	}

	public LocalDateTime getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(LocalDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getRelativeName() {
		return relativeName;
	}

	public void setRelativeName(String relativeName) {
		this.relativeName = relativeName;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getDoorNo() {
		return doorNo;
	}

	public void setDoorNo(String doorNo) {
		this.doorNo = doorNo;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getCustomerPhotoPath() {
		return customerPhotoPath;
	}

	public void setCustomerPhotoPath(String customerPhotoPath) {
		this.customerPhotoPath = customerPhotoPath;
	}

	public String getIdFrontPath() {
		return idFrontPath;
	}

	public void setIdFrontPath(String idFrontPath) {
		this.idFrontPath = idFrontPath;
	}

	public String getIdBackPath() {
		return idBackPath;
	}

	public void setIdBackPath(String idBackPath) {
		this.idBackPath = idBackPath;
	}

	public Double getPledgeAmount() {
		return pledgeAmount;
	}

	public void setPledgeAmount(Double pledgeAmount) {
		this.pledgeAmount = pledgeAmount;
	}

	public Double getPresentValue() {
		return presentValue;
	}

	public void setPresentValue(Double presentValue) {
		this.presentValue = presentValue;
	}

	public Double getTotalNetWeight() {
		return totalNetWeight;
	}

	public void setTotalNetWeight(Double totalNetWeight) {
		this.totalNetWeight = totalNetWeight;
	}

	public List<Article> getArticles() {
		return articles;
	}

	public void setArticles(List<Article> articles) {
		this.articles = articles;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}