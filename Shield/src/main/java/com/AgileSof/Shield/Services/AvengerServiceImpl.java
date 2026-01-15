package com.AgileSof.Shield.Services;


import com.AgileSof.Shield.Dao.AvengerRepository;
import com.AgileSof.Shield.Dto.AvengerDto;
import com.AgileSof.Shield.Entities.Avenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AvengerServiceImpl implements AvengerService{

@Autowired
    private AvengerRepository avengerRepository;

    //Add AVENGER
@Override
    public void addAvenger(AvengerDto avengerDto) {
        try {
            Avenger avenger = new Avenger();
            avenger.setAvengerName(avengerDto.getAvengerName());
            avenger.setAvengerStatus(avengerDto.getAvengerStatus());
            avengerRepository.save(avenger);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
        public Optional<Avenger> getAvengerDetailsByName(String avengerName) {
        Optional<Avenger> avenger = avengerRepository.findByAvengerName(avengerName);
        return avenger;
    }
}
