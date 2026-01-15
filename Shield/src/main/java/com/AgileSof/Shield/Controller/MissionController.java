package com.AgileSof.Shield.Controller;


import com.AgileSof.Shield.Dto.MissionDto;
import com.AgileSof.Shield.Entities.Mission;
import com.AgileSof.Shield.Services.MissionService;
import com.AgileSof.Shield.exception.shieldException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
public class MissionController {
    @Autowired
    private MissionService missionService;

    //Assign mession
    @RequestMapping(value = "/assigMission", method = RequestMethod.POST)
    public ResponseEntity<?> assignMisson(@Valid @RequestBody MissionDto missionDto) {
        missionService.assigMission(missionDto);
        return ResponseEntity.ok().body("");
    }

    //check Status of  Mission
    @RequestMapping(value = "/getStatusOfMission", method = RequestMethod.GET)
    public List<Mission> getStatusOfMission() {
        return this.missionService.getStatusOfMission();
    }

    //Update Mission
    @RequestMapping(value = "/updateMission", method = RequestMethod.PUT)
    private Mission saveOrUpdate(@RequestBody Mission missionStatus) {
        missionService.saveOrUpdate(missionStatus);
        return missionStatus;
    }

    //get mission detail by id
    @RequestMapping(value = "/mission/{missionId}", method = RequestMethod.GET)
    public Optional<Mission> getMissionDetailsById(@PathVariable Long missionId) {
            return missionService.getMissionId(missionId);

    }

// name of completed misiion
   @RequestMapping(value = "/getMissionDetailsByStatus", method = RequestMethod.GET)
    public Optional<Mission> getMissionDetailsByStatus(@PathVariable String missionStatus) {
    return missionService.getMissionDetailsBymissionStatus(missionStatus);
    }

}