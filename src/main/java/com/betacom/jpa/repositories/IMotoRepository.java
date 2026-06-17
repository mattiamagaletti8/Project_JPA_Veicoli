package com.betacom.jpa.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.betacom.jpa.models.Moto;
import com.betacom.jpa.models.Veicoli;

public interface IMotoRepository extends JpaRepository<Moto, Integer>{
	 @Query(name="moto.selectByFilter")
	    List<Moto> selectByFilter(
	            @Param("id_moto") Integer idMoto,
	            @Param("targa") String targa,
	            @Param("marca") String marca,
	            @Param("modello") String modello,
	            @Param("colore") Integer colore,
	            @Param("categoria") Integer categoria
	    );

	    @Query(name="moto.getByTarga")
	    Optional getByTarga(
	            @Param("targa") String targa
	    );

	    @Query(name="moto.getByTargaLikeA")
	    List<Moto> getByTargaLikeA();
	    
	    Optional<Moto> findByVeicolo(Veicoli v);

}