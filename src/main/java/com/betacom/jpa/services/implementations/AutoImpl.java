package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.jpa.dto.output.AutoDTO;
import com.betacom.jpa.mapping.AutoMap;
import com.betacom.jpa.models.Auto;
import com.betacom.jpa.repositories.IAutoRepository;
import com.betacom.jpa.services.interfaces.IAutoServices;

import exceptions.AcademyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class AutoImpl implements IAutoServices {

    private final IAutoRepository rep;

    @Override
    public AutoDTO getById(Integer id) throws Exception {
        log.debug("getById {}", id);

        Auto a = rep.findById(id)
                .orElseThrow(() -> new AcademyException("auto.ntfnd"));

        return AutoMap.buildAutoDTO(a);
    }

    @Override
    public AutoDTO getByTarga(String targa) throws Exception {
        log.debug("getByTarga {}", targa);

        Auto a = rep.findByTarga(targa)
                .orElseThrow(() -> new AcademyException("auto.ntfnd"));

        return AutoMap.buildAutoDTO(a);
    }

    @Override
    public List<AutoDTO> getByTargaLikeA() throws Exception {
        log.debug("getByTargaLikeA");
        List<Auto> lA = rep.getByTargaLikeA();
        return AutoMap.buildAutoDTOList(lA);
    }

    @Override
    public List<AutoDTO> list(Integer idAuto,
                              String targa,
                              String marca,
                              String modello,
                              Integer colore,
                              Integer categoria) throws Exception {

        log.debug("list : {} / {} / {} / {} / {} / {}",
                idAuto, targa, marca, modello, colore, categoria);

        List<Auto> lA = rep.selectByFilter(idAuto, targa, marca, modello, colore, categoria);

        return AutoMap.buildAutoDTOList(lA);
    }

    @Override
    public List<AutoDTO> findByFilter(
            Integer idAuto,
            String targa,
            String marca,
            String modello,
            Integer colore,
            Integer categoria) throws Exception {

        return rep.selectByFilter(idAuto, targa, marca, modello, colore, categoria)
                .stream()
                .map(AutoMap::buildAutoDTO)
                .toList();
    }
}