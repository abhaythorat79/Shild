package com.AgileSof.Shield.Dao;

import com.AgileSof.Shield.Entities.Mission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MissionRepository extends JpaRepository<Mission, Long> {


     Optional<Mission> findById(Long missionId);


     Optional<Mission> findByMissionStatus(String missionStatus);



}
