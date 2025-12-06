package com.example.votersearch.model;

import jakarta.persistence.*;

@Entity
@Table(name = "voter_details_new")
public class Voter {

    @Id
    private Integer serialno;

    @Column(name = "name")
    private String name;

    private String housename;

    public Voter() {}

    public Voter(Integer serialno, String name, String guardianName, String oldWard, String housename) {
        this.serialno = serialno;
        this.name = name;
        this.housename = housename;
    }

    public Integer getSerialno() { return serialno; }
    public String getName() { return name; }
    public String getHousename() { return housename; }

    public void setSerialno(Integer serialno) { this.serialno = serialno; }
    public void setName(String name) { this.name = name; }
    public void setHousename(String housename) { this.housename = housename; }
}
