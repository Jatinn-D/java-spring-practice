package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "bills")
public class PawnShopEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(unique = true, nullable = false)
	private String billNumber;

	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate billDate;

	private String customerName;

	private String customerInitial;
	
	@Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
	private String phoneNumber;
	
	@Pattern(regexp = "^[0-9]{12}$", message = "Aadhar must be 12 digits")
	private String aadharNumber;

	private String doorNo;

	@Column(columnDefinition = "TEXT")
	private String street;

	private String area;

	private String pincode;

	@Column(length = 1)
	private String hsm;

	public String getHsm() {
		return hsm;
	}

	public void setHsm(String hsm) {
		this.hsm = hsm;
	}

	@NotNull(message = "Pledge amount is required")
	@Positive(message = "Pledge amount must be positive")
	private BigDecimal pledgeAmount;

	@Column(columnDefinition = "TEXT")
	private String jewelleryDetails;

	@Positive(message = "Jewel weight must be positive")
	private BigDecimal jewelWeight;

	private Boolean isReleased = false;

	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate pledgeReleaseDate;

	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime createdAt = LocalDateTime.now();
	
	private String customerPhoto;
	
	public String getCustomerPhoto() {
		return customerPhoto;
	}

	public void setCustomerPhoto(String customerPhoto) {
		this.customerPhoto = customerPhoto;
	}

	public String getJewelPhoto() {
		return jewelPhoto;
	}

	public void setJewelPhoto(String jewelPhoto) {
		this.jewelPhoto = jewelPhoto;
	}

	public BigDecimal getPresentValue() {
		return presentValue;
	}

	public void setPresentValue(BigDecimal presentValue) {
		this.presentValue = presentValue;
	}

	private String jewelPhoto;

	@Positive(message = "Present value must be positive")
	private BigDecimal presentValue;


	// ===== GETTERS & SETTERS =====

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBillNumber() {
		return billNumber;
	}

	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}

	public LocalDate getBillDate() {
		return billDate;
	}

	public void setBillDate(LocalDate billDate) {
		this.billDate = billDate;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerInitial() {
		return customerInitial;
	}

	public void setCustomerInitial(String customerInitial) {
		this.customerInitial = customerInitial;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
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

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public BigDecimal getPledgeAmount() {
		return pledgeAmount;
	}

	public void setPledgeAmount(BigDecimal pledgeAmount) {
		this.pledgeAmount = pledgeAmount;
	}

	public String getJewelleryDetails() {
		return jewelleryDetails;
	}

	public void setJewelleryDetails(String jewelleryDetails) {
		this.jewelleryDetails = jewelleryDetails;
	}

	public BigDecimal getJewelWeight() {
		return jewelWeight;
	}

	public void setJewelWeight(BigDecimal jewelWeight) {
		this.jewelWeight = jewelWeight;
	}

	public Boolean getIsReleased() {
		return isReleased;
	}

	public void setIsReleased(Boolean isReleased) {
		this.isReleased = isReleased;
	}

	public LocalDate getPledgeReleaseDate() {
		return pledgeReleaseDate;
	}

	public void setPledgeReleaseDate(LocalDate pledgeReleaseDate) {
		this.pledgeReleaseDate = pledgeReleaseDate;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
