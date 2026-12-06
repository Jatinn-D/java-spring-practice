package com.example.demo.dto;

import java.math.BigDecimal;

public class DashboardSummaryDTO {

    private long todayBills;
    private long monthBills;
    private long yearBills;

    private BigDecimal todayPledgeAmount;
    private BigDecimal monthPledgeAmount;
    private BigDecimal yearPledgeAmount;

    private BigDecimal todayReleasedAmount;
    private BigDecimal monthReleasedAmount;
    public long getTodayBills() {
		return todayBills;
	}
	public void setTodayBills(long todayBills) {
		this.todayBills = todayBills;
	}
	public long getMonthBills() {
		return monthBills;
	}
	public void setMonthBills(long monthBills) {
		this.monthBills = monthBills;
	}
	public long getYearBills() {
		return yearBills;
	}
	public void setYearBills(long yearBills) {
		this.yearBills = yearBills;
	}
	public BigDecimal getTodayPledgeAmount() {
		return todayPledgeAmount;
	}
	public void setTodayPledgeAmount(BigDecimal todayPledgeAmount) {
		this.todayPledgeAmount = todayPledgeAmount;
	}
	public BigDecimal getMonthPledgeAmount() {
		return monthPledgeAmount;
	}
	public void setMonthPledgeAmount(BigDecimal monthPledgeAmount) {
		this.monthPledgeAmount = monthPledgeAmount;
	}
	public BigDecimal getYearPledgeAmount() {
		return yearPledgeAmount;
	}
	public void setYearPledgeAmount(BigDecimal yearPledgeAmount) {
		this.yearPledgeAmount = yearPledgeAmount;
	}
	public BigDecimal getTodayReleasedAmount() {
		return todayReleasedAmount;
	}
	public void setTodayReleasedAmount(BigDecimal todayReleasedAmount) {
		this.todayReleasedAmount = todayReleasedAmount;
	}
	public BigDecimal getMonthReleasedAmount() {
		return monthReleasedAmount;
	}
	public void setMonthReleasedAmount(BigDecimal monthReleasedAmount) {
		this.monthReleasedAmount = monthReleasedAmount;
	}
	public BigDecimal getYearReleasedAmount() {
		return yearReleasedAmount;
	}
	public void setYearReleasedAmount(BigDecimal yearReleasedAmount) {
		this.yearReleasedAmount = yearReleasedAmount;
	}
	private BigDecimal yearReleasedAmount;

}
