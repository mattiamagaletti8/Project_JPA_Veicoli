package com.betacom.jpa.services.implementations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.input.MotoReq;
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
    private final IAutoRepository repA;
    private final IMotoRepository repM;
    private final IBiciRepository repB;
    private final IColoreRepository repCol;
    private final ICategoriaRepository repCat;
    private final ITipoAlimentazioneRepository repAlim;

    //  CREATE 

    @Transactional
    @Override
    public void createAuto(AutoReq req) throws Exception {
    log.debug("createAuto {}", req);

    Colore colore = repCol.findById(req.getIdColore())
            .orElseThrow(() -> new AcademyException("colore.ntfnd"));

    Categoria categoria = repCat.findById(req.getIdCategoria())
            .orElseThrow(() -> new AcademyException("categoria.ntfnd"));

    tipoAlimentazione alim = repAlim.findById(req.getIdTipoAlimentazione())
            .orElseThrow(() -> new AcademyException("alimentazione.ntfnd"));

    Veicoli v = new Veicoli();
    v.setTipoVeicolo("AUTO");
    v.setNumeroRuote(4);
    v.setModello(req.getModello());
    v.setMarca(req.getMarca());
    v.setAnnoProduzione(req.getAnnoProduzione());
    v.setColore(colore);
    v.setCategoria(categoria);
    v.setTipoAlimentazione(alim);
    repV.save(v);

    Auto a = new Auto();
    a.setTarga(req.getTarga().toUpperCase());
    a.setCilindrata(req.getCilindrata());
    a.setNumeroPorte(req.getNumeroPorte());
    a.setVeicolo(v);

    repA.save(a);

    }

    @Transactional
    @Override
    public void createMoto(MotoReq req) throws Exception { 
    log.debug("createMoto {}", req);

    
    Colore colore = repCol.findById(req.getIdColore())
            .orElseThrow(() -> new AcademyException("colore.ntfnd"));

    Categoria categoria = repCat.findById(req.getIdCategoria())
            .orElseThrow(() -> new AcademyException("categoria.ntfnd"));

    tipoAlimentazione alim = repAlim.findById(req.getIdTipoAlimentazione())
            .orElseThrow(() -> new AcademyException("alimentazione.ntfnd"));

    Veicoli v = new Veicoli();
    v.setTipoVeicolo("MOTO");
    v.setNumeroRuote(2);
    v.setModello(req.getModello());
    v.setMarca(req.getMarca());
    v.setAnnoProduzione(req.getAnnoProduzione());
    v.setColore(colore);
    v.setCategoria(categoria);
    v.setTipoAlimentazione(alim);
    repV.save(v);

    Moto m = new Moto();
    m.setTarga(req.getTarga().toUpperCase());
    m.setCilindrata(req.getCilindrata());
    m.setVeicolo(v);

    repM.save(m);
    

    }


    @Transactional
    @Override
    public void createBici(BiciReq req) throws Exception {
    log.debug("createBici {}", req);

    Colore colore = repCol.findById(req.getIdColore())
            .orElseThrow(() -> new AcademyException("colore.ntfnd"));

    Categoria categoria = repCat.findById(req.getIdCategoria())
            .orElseThrow(() -> new AcademyException("categoria.ntfnd"));

    Veicoli v = new Veicoli();
    v.setTipoVeicolo("BICI");
    v.setNumeroRuote(2);
    v.setModello(req.getModello());
    v.setMarca(req.getMarca());
    v.setAnnoProduzione(req.getAnnoProduzione());
    v.setColore(colore);
    v.setCategoria(categoria);
    v.setTipoAlimentazione(null);
    repV.save(v);

    Bici b = new Bici();
    b.setTipoFreno(req.getTipoFreno());
    b.setTipoSospensione(req.getTipoSospensione());
    b.setNumeroMarce(req.getNumeroMarce());
    b.setPieghevole(req.getPieghevole());
    b.setVeicolo(v);

    repB.save(b);

    }

    // UPDATE 

    @Transactional
    @Override
    public void updateAuto(AutoReq req) throws Exception {
        log.debug("updateAuto {}", req);

        

        Auto a = repA.findById(req.getIdAuto())
                .orElseThrow(() -> new AcademyException("auto.ntfnd"));

      
        if (req.getTarga() != null) {
            if (repA.existsByTarga(req.getTarga()))
                throw new AcademyException("auto.targa.exist");
            a.setTarga(req.getTarga().toUpperCase());
        }
        

        Optional.ofNullable(req.getCilindrata()).ifPresent(a::setCilindrata);
        Optional.ofNullable(req.getNumeroPorte()).ifPresent(a::setNumeroPorte);

        aggiornaVeicoloComune(req.getModello(), req.getMarca(), req.getAnnoProduzione(),
                req.getIdColore(), req.getIdCategoria(), req.getIdTipoAlimentazione(),
                a.getVeicolo());
    }

    @Transactional
    @Override
    public void updateMoto(MotoReq req) throws Exception {
        log.debug("updateMoto {}", req);

        if (req.getIdMoto() == null)
            throw new AcademyException("moto.no.id");

        Moto m = repM.findById(req.getIdMoto())
                .orElseThrow(() -> new AcademyException("moto.ntfnd"));

       
        if (req.getTarga() != null) {
            if (repM.getByTarga(req.getTarga()).isPresent())
                throw new AcademyException("moto.targa.exist");
            m.setTarga(req.getTarga().toUpperCase());
        }
            
        if (req.getCilindrata() != null && req.getCilindrata() < 1)
            throw new AcademyException("moto.cilindrata.invalid");

        Optional.ofNullable(req.getCilindrata()).ifPresent(m::setCilindrata);

        aggiornaVeicoloComune(req.getModello(), req.getMarca(), req.getAnnoProduzione(),
                req.getIdColore(), req.getIdCategoria(), req.getIdTipoAlimentazione(),
                m.getVeicolo());
    }

    @Transactional
    @Override
    public void updateBici(BiciReq req) throws Exception {
        log.debug("updateBici {}", req);

        if (req.getIdBici() == null)
            throw new AcademyException("bici.no.id");

       
        
        Bici b = repB.findById(req.getIdBici())
                .orElseThrow(() -> new AcademyException("bici.ntfnd"));

        Optional.ofNullable(req.getTipoFreno()).ifPresent(b::setTipoFreno);
        Optional.ofNullable(req.getTipoSospensione()).ifPresent(b::setTipoSospensione);
        Optional.ofNullable(req.getPieghevole()).ifPresent(b::setPieghevole);

        Optional.ofNullable(req.getNumeroMarce())
        .ifPresent(b::setNumeroMarce);

        aggiornaVeicoloComune(req.getModello(), req.getMarca(), req.getAnnoProduzione(),
                req.getIdColore(), req.getIdCategoria(), null,
                b.getVeicolo());
    }

    private void aggiornaVeicoloComune(String modello, String marca, Integer annoProduzione,
            Integer idColore, Integer idCategoria, Integer idTipoAlimentazione,
            Veicoli v) throws Exception {

        Optional.ofNullable(modello).ifPresent(v::setModello);
        Optional.ofNullable(marca).ifPresent(v::setMarca);

        
        if (annoProduzione != null) {
            if (annoProduzione > LocalDate.now().getYear())
                throw new AcademyException("veicolo.anno.invalid");
            v.setAnnoProduzione(annoProduzione);
        }
        

        if (idColore != null) {
            Colore colore = repCol.findById(idColore)
                    .orElseThrow(() -> new AcademyException("colore.ntfnd"));
            v.setColore(colore);
        }

        if (idCategoria != null) {
            Categoria categoria = repCat.findById(idCategoria)
                    .orElseThrow(() -> new AcademyException("categoria.ntfnd"));
            v.setCategoria(categoria);
        }

        if (idTipoAlimentazione != null) {
            tipoAlimentazione alim = repAlim.findById(idTipoAlimentazione)
                    .orElseThrow(() -> new AcademyException("alimentazione.ntfnd"));
            v.setTipoAlimentazione(alim);
        }
    }

    //  DELETE 

    @Transactional
    @Override
    public void deleteAuto(Integer id) throws Exception {
        log.debug("deleteAuto id={}", id);
        Auto a = repA.findById(id)
                .orElseThrow(() -> new AcademyException("auto.ntfnd"));
        Veicoli v = a.getVeicolo();
        repA.delete(a);
        repV.delete(v);
    }

    @Transactional
    @Override
    public void deleteMoto(Integer id) throws Exception {
        log.debug("deleteMoto id={}", id);
        Moto m = repM.findById(id)
                .orElseThrow(() -> new AcademyException("moto.ntfnd"));
        Veicoli v = m.getVeicolo();
        repM.delete(m);
        repV.delete(v);
    }

    @Transactional
    @Override
    public void deleteBici(Integer id) throws Exception {
        log.debug("deleteBici id={}", id);
        Bici b = repB.findById(id)
                .orElseThrow(() -> new AcademyException("bici.ntfnd"));
        Veicoli v = b.getVeicolo();
        repB.delete(b);
        repV.delete(v);
    }

    //  READ 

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

        log.debug("findByFilter {}", idVeicolo);
        return repV.selectByFilter(idVeicolo, tipoVeicolo, marca, modello, colore, categoria, alimentazione)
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