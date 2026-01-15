package com.AgileSof.Shield.Controller;


import com.AgileSof.Shield.Dao.AvengerRepository;
import com.AgileSof.Shield.Dto.AvengerDto;
import com.AgileSof.Shield.Entities.Avenger;
import com.AgileSof.Shield.Services.AvengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.Optional;

@RestController
public class AvengerController{
@Autowired
private AvengerService avengerService;


    //Add Avengers
@RequestMapping(value = "/addAvenger", method = RequestMethod.POST)
    public ResponseEntity<?> addAvenger(@RequestBody AvengerDto avengerDto)
{
    avengerService.addAvenger(avengerDto);
    return ResponseEntity.ok().body("");
}

//Status of avnger
@RequestMapping(value = "/getAvengerDetailsByName/{avengerName}" ,   method = RequestMethod.GET)
    public Optional<Avenger> getAvengerDetailsByName(@PathVariable String avengerName){
    return avengerService.getAvengerDetailsByName(avengerName);
}
}
