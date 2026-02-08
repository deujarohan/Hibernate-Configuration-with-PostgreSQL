package com.rohan;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cars")// to change table name
public class Car {
    @Id
    @Column(name = "car_id") // to change column name
    private int cId;
    @Column(name = "car_Name")
    private String cName;
    @Column(name = "car_Milage")
    private int cMilage;

    public int getcId() {
        return cId;
    }

    public void setcId(int cId) {
        this.cId = cId;
    }

    public String getcName() {
        return cName;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }
    public int getcMilage() {
        return cMilage;
    }

    public void setcMilage(int cMilage) {
        this.cMilage = cMilage;
    }

    public String toString(){
        return "id : "+cId+"\nname : "+cName+"\nmilage : "+cMilage;
    }
}
