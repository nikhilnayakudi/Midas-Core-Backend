package com.jpmc.midascore.entity;

import com.jpmc.midascore.incentive.IncentiveClient;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity

public class TransactionRecord {
    @Id
    @GeneratedValue
    private long id;

     @ManyToOne
    private UserRecord sender;

     @ManyToOne
     private UserRecord receipent;

     private float amount;
     private LocalDateTime datetime;

    public TransactionRecord() {
    }

    public TransactionRecord(long id, UserRecord sender, UserRecord receipent, float amount, LocalDateTime datetime) {
        this.id = id;
        this.sender = sender;
        this.receipent = receipent;
        this.amount = amount;
        this.datetime = datetime;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public UserRecord getSender() {
        return sender;
    }

    public void setSender(UserRecord sender) {
        this.sender = sender;
    }

    public UserRecord getReceipent() {
        return receipent;
    }

    public void setReceipent(UserRecord receipent) {
        this.receipent = receipent;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public LocalDateTime getDatetime() {
        return datetime;
    }

    public void setDatetime(LocalDateTime datetime) {
        this.datetime = datetime;
    }
}
