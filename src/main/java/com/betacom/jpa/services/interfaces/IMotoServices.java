package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.output.MotoDTO;

public interface IMotoServices {

    MotoDTO getById(Integer idMoto) throws Exception;

    List<MotoDTO> getByTargaLikeA() throws Exception;

    List<MotoDTO> list(
            Integer idMoto,
            String targa,
            String marca,
            String modello,
            Integer colore,
            Integer categoria
    ) throws Exception;
}