package com.betacom.jpa.services.implementations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.output.BiciDTO;
import com.betacom.jpa.mapping.BiciMap;
import com.betacom.jpa.models.Bici;
import com.betacom.jpa.models.Categoria;
import com.betacom.jpa.models.Colore;
import com.betacom.jpa.models.Veicoli;
import com.betacom.jpa.repositories.IBiciRepository;
import com.betacom.jpa.repositories.ICategoriaRepository;
import com.betacom.jpa.repositories.IColoreRepository;
import com.betacom.jpa.repositories.IVeicoliRepository;
import com.betacom.jpa.services.interfaces.IBiciServices;

import exceptions.AcademyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class BiciImpl implements IBiciServices {

    private final IBiciRepository repB;
    private final IVeicoliRepository repV;
    private final IColoreRepository repCol;
    private final ICategoriaRepository repCat;

    @Transactional
    @Override
    public void create(BiciReq req) throws Exception {
        log.debug("create bici {}", req);

        if (req.getAnnoProduzione() > LocalDate.now().getYear())
            throw new AcademyException("veicolo.anno.futuro");

        Colore colore = repCol.findById(req.getIdColore())
                .orElseThrow(() -> new AcademyException("colore.ntfnd"));
        Categoria categoria = repCat.findById(req.getIdCategoria())
                .orElseThrow(() -> new AcademyException("categoria.ntfnd"));

        if (req.getNumeroMarce() < 1 || req.getNumeroMarce() > 33)
            throw new AcademyException("bici.marce.invalid");

        Veicoli v = new Veicoli();
        v.setTipoVeicolo("BICI");
        v.setNumeroRuote(2);
        v.setModello(req.getModello());
        v.setMarca(req.getMarca());
        v.setAnnoProduzione(req.getAnnoProduzione());
        v.setColore(colore);
        v.setCategoria(categoria);
        v.setTipoAlimentazione(null);

        Bici b = new Bici();
        b.setTipoFreno(req.getTipoFreno());
        b.setTipoSospensione(req.getTipoSospensione());
        b.setNumeroMarce(req.getNumeroMarce());
        b.setPieghevole(req.getPieghevole());
        b.setVeicolo(v);

        repV.save(v);
        repB.save(b);
    }

    @Transactional
    @Override
    public void update(BiciReq req) throws Exception {
        log.debug("update bici {}", req);

        Bici b = repB.findById(req.getIdBici())
                .orElseThrow(() -> new AcademyException("bici.ntfnd"));

        Optional.ofNullable(req.getTipoFreno()).ifPresent(b::setTipoFreno);
        Optional.ofNullable(req.getTipoSospensione()).ifPresent(b::setTipoSospensione);
        Optional.ofNullable(req.getPieghevole()).ifPresent(b::setPieghevole);

        if (req.getNumeroMarce() != null) {
            if (req.getNumeroMarce() < 1 || req.getNumeroMarce() > 33)
                throw new AcademyException("bici.marce.invalid");
            b.setNumeroMarce(req.getNumeroMarce());
        }

        Veicoli v = b.getVeicolo();

        Optional.ofNullable(req.getModello()).ifPresent(v::setModello);
        Optional.ofNullable(req.getMarca()).ifPresent(v::setMarca);

        if (req.getAnnoProduzione() != null) {
            if (req.getAnnoProduzione() > LocalDate.now().getYear())
                throw new AcademyException("veicolo.anno.futuro");
            v.setAnnoProduzione(req.getAnnoProduzione());
        }

        if (req.getIdColore() != null) {
            Colore colore = repCol.findById(req.getIdColore())
                    .orElseThrow(() -> new AcademyException("colore.ntfnd"));
            v.setColore(colore);
        }

        if (req.getIdCategoria() != null) {
            Categoria categoria = repCat.findById(req.getIdCategoria())
                    .orElseThrow(() -> new AcademyException("categoria.ntfnd"));
            v.setCategoria(categoria);
        }
    }

    @Transactional
    @Override
    public void delete(Integer id) throws Exception {
        log.debug("delete bici {}", id);

        Bici b = repB.findById(id)
                .orElseThrow(() -> new AcademyException("bici.ntfnd"));

        Veicoli v = b.getVeicolo();
        repB.delete(b);
        repV.delete(v);
    }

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