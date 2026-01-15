package com.AgileSof.Shield.Dao;

import com.AgileSof.Shield.Entities.Avenger;
import com.AgileSof.Shield.Entities.Mission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface AvengerRepository extends JpaRepository <Avenger, Long> {

    Optional<Avenger> findByAvengerName(String avengerName);
}
