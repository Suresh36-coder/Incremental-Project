package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fine")
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fineId;

    private Long amount;

    private Boolean paid;

    @OneToOne
    @JoinColumn(name = "borrow_id")
    private Borrow borrow;

    public Fine() {
    }

    public Fine(Long fineId, Long amount, Boolean paid, Borrow borrow) {
        this.fineId = fineId;
        this.amount = amount;
        this.paid = paid;
        this.borrow = borrow;
    }

    public Long getFineId() {
        return fineId;
    }

    public void setFineId(Long fineId) {
        this.fineId = fineId;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public Boolean getPaid() {
        return paid;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
    }

    public Borrow getBorrow() {
        return borrow;
    }

    public void setBorrow(Borrow borrow) {
        this.borrow = borrow;
    }
}
