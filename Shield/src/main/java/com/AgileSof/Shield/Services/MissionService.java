package com.AgileSof.Shield.Services;

import com.AgileSof.Shield.Dto.MissionDto;
import com.AgileSof.Shield.Entities.Mission;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public interface MissionService {

  public void  assigMission(MissionDto missionDto);

  List<Mission> getStatusOfMission();

  void saveOrUpdate(Mission missionStatus);

  Optional<Mission> getMissionId(Long missionId);

  Optional<Mission> getMissionDetailsBymissionStatus(String missionStatus);
}