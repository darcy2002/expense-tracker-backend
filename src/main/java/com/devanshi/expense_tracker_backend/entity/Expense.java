package com.devanshi.expense_tracker_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import javax.print.DocFlavor.STRING;

@Entity
@Table(name= "expenses")
public class Expense {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;

@Column (nullable=false)
private String title;

@Column (nullable = false)
private Double amount;

@Column (nullable = false)
private String category;

@Column (nullable = false)
private LocalDate date;

public Expense(String title,Double amount,String category,LocalDate date){
this.title = title;
this.amount= amount;
this.category= category;
this.date = date;
}

public Long getId() {
    return id;
}

public String getTitle() {
    return title;
}

public Double getAmount() {
    return amount;
}

public String getCategory() {
    return category;
}

public LocalDate getDate() {
    return date;
}

public void setTitle(String title) {
    this.title = title;
}

public void setAmount(Double amount) {
    this.amount = amount;
}

public void setCategory(String category) {
    this.category = category;
}

public void setDate(LocalDate date) {
    this.date = date;
}

}
