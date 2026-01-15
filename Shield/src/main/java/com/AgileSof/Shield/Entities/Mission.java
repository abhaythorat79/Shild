package com.AgileSof.Shield.Entities;


import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "mission")
public class Mission extends Auditing {


    @Column(name = "mission_name",nullable = false)
    @NotBlank(message = "missionName is mandatory")
    private String missionName;


    @Column(name = "mission_status",nullable = false)
    @NotBlank(message = "missionStatus is mandatory")
    private String missionStatus;

    public String getMissionName() {
        return missionName;
    }

    public void setMissionName(String missionName) {
        this.missionName = missionName;
    }

    public String getMissionStatus() {
        return missionStatus;
    }

    public void setMissionStatus(String missionStatus) {
        this.missionStatus = missionStatus;
    }

    public Mission() {
    }

    public Mission(String missionName, String missionStatus) {
        this.missionName = missionName;
        this.missionStatus = missionStatus;
    }
}
