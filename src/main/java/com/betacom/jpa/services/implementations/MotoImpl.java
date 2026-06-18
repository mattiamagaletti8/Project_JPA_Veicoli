package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.jpa.dto.output.MotoDTO;
import com.betacom.jpa.mapping.MotoMap;
import com.betacom.jpa.models.Moto;
import com.betacom.jpa.repositories.IMotoRepository;
import com.betacom.jpa.services.interfaces.IMotoServices;

import exceptions.AcademyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class MotoImpl implements IMotoServices {

    private final IMotoRepository repM;

    @Override
    public MotoDTO getById(Integer id) throws Exception {
        log.debug("getById moto {}", id);

        Moto m = repM.findById(id)
                .orElseThrow(() -> new AcademyException("moto.ntfnd"));

        return MotoMap.buildMotoDTO(m);
    }

    @Override
    public List<MotoDTO> getByTargaLikeA() throws Exception {
        log.debug("getByTargaLikeA moto");

        return repM.getByTargaLikeA()
                .stream()
                .map(MotoMap::buildMotoDTO)
                .toList();
    }

    @Override
    public List<MotoDTO> list(Integer id, String targa, String marca, String modello,
                               Integer colore, Integer categoria) throws Exception {

        log.debug("list moto: {} / {} / {} / {} / {} / {}", id, targa, marca, modello, colore, categoria);

        List<Moto> lM = repM.selectByFilter(id, targa, marca, modello, colore, categoria);
        return MotoMap.buildMotoDTOList(lM);
    }
}