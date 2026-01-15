package com.AgileSof.Shield.Entities;

import javax.persistence.*;

@Entity
@Table(name = "avenger")
public class Avenger extends Auditing {

    @Column(name = "avenger_name", nullable = false)
    private String avengerName;


    @Column(name = "avenger_status", nullable = false)
    private String avengerStatus;

    public String getAvengerName() {
        return avengerName;
    }

    public void setAvengerName(String avengerName) {
        this.avengerName = avengerName;
    }

    public String getAvengerStatus() {
        return avengerStatus;
    }

    public void setAvengerStatus(String avengerStatus) {
        this.avengerStatus = avengerStatus;
    }

    public Avenger(String avengerName, String avengerStatus) {
        this.avengerName = avengerName;
        this.avengerStatus = avengerStatus;
    }

    public Avenger() {
    }

    @Override
    public String toString() {
        return "Avenger{" +
                "avengerName='" + avengerName + '\'' +
                ", avengerStatus='" + avengerStatus + '\'' +
                '}';
    }
}
