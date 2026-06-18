package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.input.MotoReq;
import com.betacom.jpa.dto.input.VeicoliReq;
import com.betacom.jpa.dto.output.VeicoliDTO;

public interface IVeicoliServices {

    
    void createAuto(AutoReq req) throws Exception;

    void updateAuto(AutoReq req) throws Exception;

    void deleteAuto(Integer id) throws Exception;
    
    void createMoto(MotoReq req) throws Exception;

    void updateMoto(MotoReq req) throws Exception;

    void deleteMoto(Integer id) throws Exception;
    
    void createBici(BiciReq req) throws Exception;

    void updateBici(BiciReq req) throws Exception;

    void deleteBici(Integer id) throws Exception;

   
    List<VeicoliDTO> list() throws Exception;

    VeicoliDTO getById(Integer id) throws Exception;

    List<VeicoliDTO> findByFilter(
            Integer idVeicolo,
            String tipoVeicolo,
            String marca,
            String modello,
            Integer colore,
            Integer categoria,
            Integer alimentazione
    ) throws Exception;

    List<VeicoliDTO> getByMarcaLikeA() throws Exception;
}