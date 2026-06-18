package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.jpa.dto.output.BiciDTO;
import com.betacom.jpa.mapping.BiciMap;
import com.betacom.jpa.models.Bici;
import com.betacom.jpa.repositories.IBiciRepository;
import com.betacom.jpa.services.interfaces.IBiciServices;

import exceptions.AcademyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class BiciImpl implements IBiciServices {

    private final IBiciRepository repB;

    @Override
    public BiciDTO getById(Integer id) throws Exception {
        log.debug("getById bici {}", id);

        Bici b = repB.findById(id)
                .orElseThrow(() -> new AcademyException("bici.ntfnd"));

        return BiciMap.buildBiciDTO(b);
    }

    @Override
    public List<BiciDTO> getByMarcaLikeA() throws Exception {
        log.debug("getByMarcaLikeA bici");

        return repB.getByMarcaLikeA()
                .stream()
                .map(BiciMap::buildBiciDTO)
                .toList();
    }

    @Override
    public List<BiciDTO> list(Integer id, String marca, String modello,
                               Integer colore, Integer categoria, Boolean pieghevole) throws Exception {

        log.debug("list bici: {} / {} / {} / {} / {} / {}", id, marca, modello, colore, categoria, pieghevole);

        List<Bici> lB = repB.selectByFilter(id, marca, modello, colore, categoria, pieghevole);
        return BiciMap.buildBiciDTOList(lB);
    }
}