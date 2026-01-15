package com.AgileSof.Shield.Entities;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "avengerMission",uniqueConstraints = @UniqueConstraint(columnNames = {"avenger_id", "mission_id"}))
public class AvengerMission extends Auditing {

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, targetEntity = AvengerMission.class)
    @JoinTable(name = "avengerMission", joinColumns = @JoinColumn(name = "avenger_id"), inverseJoinColumns = @JoinColumn(name = "mission_id"))
    private List<AvengerMission> avengerMissions;

    public List<AvengerMission> getAvengerMissions() {
        return avengerMissions;
    }

    public void setAvengerMissions(List<AvengerMission> avengerMissions) {
        this.avengerMissions = avengerMissions;
    }

    public AvengerMission() {
    }

    public AvengerMission(List<AvengerMission> avengerMissions) {
        this.avengerMissions = avengerMissions;
    }

    @Override
    public String toString() {
        return "AvengerMission{" +
                "avengerMissions=" + avengerMissions +
                '}';
    }
}
