package com.AgileSof.Shield.Services;

import com.AgileSof.Shield.Dao.AvengerRepository;
import com.AgileSof.Shield.Dao.MissionRepository;
import com.AgileSof.Shield.Dto.MissionDto;
import com.AgileSof.Shield.Entities.Avenger;
import com.AgileSof.Shield.Entities.Mission;
import com.AgileSof.Shield.exception.shieldException;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.bytebuddy.pool.TypePool;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import javax.validation.constraints.NotNull;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class MissionServiceImpl implements MissionService {
    @Autowired
    private MissionRepository missionRepository;

/*    @Autowired
    private ModelMapper modelMapper;*/



    @Override
    public  void  assigMission(MissionDto missionDto) {
        Mission mission = new Mission();
        mission.setMissionName(missionDto.getMissionName());
        mission.setMissionStatus(missionDto.getMissionStatus());
        missionRepository.save(mission);
    }



    @Override
    public List<Mission> getStatusOfMission() {
        if(getStatusOfMission().isEmpty()){
        List<Mission>list=this.missionRepository.findAll();
            return list;
        }
        else {
            throw new shieldException(HttpStatus.NOT_FOUND ,"Check Enter Data");
        }
    }



    @Override
    public void saveOrUpdate(Mission missionStatus) {
        missionRepository.save(missionStatus);
    }

    @Override
    public Optional<Mission> getMissionId(Long missionId) {
        Optional<Mission> mission = missionRepository.findById(missionId);
        if (mission.isPresent()) {
            return mission;
        } else {
            throw new shieldException(HttpStatus.NOT_FOUND, "You Enter the Invalid id");
        }
    }


    @Override
    public Optional<Mission> getMissionDetailsBymissionStatus(String missionStatus) {
    Optional<Mission> mission = missionRepository.findByMissionStatus(missionStatus);
         return mission;
    }
}