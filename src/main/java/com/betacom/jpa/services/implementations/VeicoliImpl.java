package com.betacom.jpa.services.implementations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.input.VeicoliReq;
import com.betacom.jpa.dto.output.VeicoliDTO;
import com.betacom.jpa.mapping.VeicoloMap;
import com.betacom.jpa.models.Auto;
import com.betacom.jpa.models.Bici;
import com.betacom.jpa.models.Categoria;
import com.betacom.jpa.models.Colore;
import com.betacom.jpa.models.Moto;
import com.betacom.jpa.models.Veicoli;
import com.betacom.jpa.models.tipoAlimentazione;
import com.betacom.jpa.repositories.IAutoRepository;
import com.betacom.jpa.repositories.IBiciRepository;
import com.betacom.jpa.repositories.ICategoriaRepository;
import com.betacom.jpa.repositories.IColoreRepository;
import com.betacom.jpa.repositories.IMotoRepository;
import com.betacom.jpa.repositories.ITipoAlimentazioneRepository;
import com.betacom.jpa.repositories.IVeicoliRepository;
import com.betacom.jpa.services.interfaces.IVeicoliServices;

import exceptions.AcademyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class VeicoliImpl implements IVeicoliServices {

    private final IVeicoliRepository repV;
    private final IColoreRepository repCol;
    private final ICategoriaRepository repCat;
    private final ITipoAlimentazioneRepository repAlim;

    private final IAutoRepository repA;
    private final IMotoRepository repM;
    private final IBiciRepository repB;

   

    @Override
    public VeicoliDTO getById(Integer id) throws Exception {

        log.debug("getById veicolo {}", id);

        Veicoli v = repV.findById(id)
                .orElseThrow(() -> new AcademyException("veicolo.ntfnd"));

        return VeicoloMap.buildVeicoloDTO(v);
    }

    @Transactional
    @Override
    public List<VeicoliDTO> findByFilter(
            Integer idVeicolo,
            String tipoVeicolo,
            String marca,
            String modello,
            Integer colore,
            Integer categoria,
            Integer alimentazione) throws Exception {

        log.debug("findByFilter");

        return repV.selectByFilter(
                idVeicolo,
                tipoVeicolo,
                marca,
                modello,
                colore,
                categoria,
                alimentazione)
                .stream()
                .map(VeicoloMap::buildVeicoloDTO)
                .toList();
    }

    @Transactional
    @Override
    public List<VeicoliDTO> getByMarcaLikeA() throws Exception {

        log.debug("getByMarcaLikeA");

        return repV.getByMarcaLikeA()
                .stream()
                .map(VeicoloMap::buildVeicoloDTO)
                .toList();
    }

    @Override
    public List<VeicoliDTO> list() throws Exception {
        log.debug("list veicoli");
        return repV.findAll()
                .stream()
                .map(VeicoloMap::buildVeicoloDTO)
                .toList();
    }
}