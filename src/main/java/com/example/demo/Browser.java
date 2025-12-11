package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity(name="browsers")
@Table(name="browsers")
public class Browser {
    @Id
    @Column(name="bid")
    private int bid;
    @Column(name="name")
    private String name;

    public Browser() {}

    public int getBid() {
        return bid;
    }

    public void setBid(int bid) {
        this.bid = bid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
