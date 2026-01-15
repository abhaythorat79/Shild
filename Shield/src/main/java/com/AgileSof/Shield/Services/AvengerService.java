package com.AgileSof.Shield.Services;

import com.AgileSof.Shield.Dto.AvengerDto;
import com.AgileSof.Shield.Entities.Avenger;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public interface AvengerService {
   public void addAvenger(AvengerDto avengerDto);


   Optional<Avenger> getAvengerDetailsByName(String avengerName);
}
