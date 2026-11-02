package com.example.expense_tracker_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.expense_tracker_backend.entity.Category;
import com.example.expense_tracker_backend.entity.TransactionType;

public class TransactionResponse {

	private Long id;
	private TransactionType type;
	private Category category;
	private BigDecimal bigDecimal;
	private LocalDate date;
	private String note;
	
	public TransactionResponse() {
	}

	public TransactionResponse(Long id, TransactionType type, Category category, BigDecimal bigDecimal, LocalDate date,
			String note) {
		super();
		this.id = id;
		this.type = type;
		this.category = category;
		this.bigDecimal = bigDecimal;
		this.date = date;
		this.note = note;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TransactionType getType() {
		return type;
	}

	public void setType(TransactionType type) {
		this.type = type;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

		public BigDecimal getAmount() {
		return bigDecimal;
	}

	public void setAmount(BigDecimal amount) {
		this.bigDecimal = amount;
	}

	public BigDecimal getBigDecimal() {
		return bigDecimal;
	}

	public void setBigDecimal(BigDecimal bigDecimal) {
		this.bigDecimal = bigDecimal;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
	}


