package com.betacom.jpa.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.input.MotoReq;
import com.betacom.jpa.dto.input.ValidationGroups;
import com.betacom.jpa.dto.output.ResponseDTO;
import com.betacom.jpa.services.interfaces.IVeicoliServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/veicoli")
@Validated
public class VeicoliController {

private final IVeicoliServices veicoliS;

// ── CREATE ────────────────────────────────────────────────────────────────

@PostMapping("create/auto")
public ResponseEntity<ResponseDTO> createAuto(
        @RequestBody(required = true)
        @Validated(ValidationGroups.Create.class)
        AutoReq req) throws Exception {

    veicoliS.createAuto(req);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("created...")
            .build());
}

@PostMapping("create/moto")
public ResponseEntity<ResponseDTO> createMoto(
        @RequestBody(required = true)
        @Validated(ValidationGroups.Create.class)
        MotoReq req) throws Exception {

    veicoliS.createMoto(req);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("created...")
            .build());
}

@PostMapping("create/bici")
public ResponseEntity<ResponseDTO> createBici(
        @RequestBody(required = true)
        @Validated(ValidationGroups.Create.class)
        BiciReq req) throws Exception {

    veicoliS.createBici(req);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("created...")
            .build());
}

// ── UPDATE ────────────────────────────────────────────────────────────────

@PutMapping("update/auto")
public ResponseEntity<ResponseDTO> updateAuto(
        @RequestBody(required = true)
        @Validated(ValidationGroups.Update.class)
        AutoReq req) throws Exception {

    veicoliS.updateAuto(req);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("updated...")
            .build());
}

@PutMapping("update/moto")
public ResponseEntity<ResponseDTO> updateMoto(
        @RequestBody(required = true)
        @Validated(ValidationGroups.Update.class)
        MotoReq req) throws Exception {

    veicoliS.updateMoto(req);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("updated...")
            .build());
}

@PutMapping("update/bici")
public ResponseEntity<ResponseDTO> updateBici(
        @RequestBody(required = true)
        @Validated(ValidationGroups.Update.class)
        BiciReq req) throws Exception {

    veicoliS.updateBici(req);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("updated...")
            .build());
}

// ── DELETE ────────────────────────────────────────────────────────────────

@DeleteMapping("delete/auto")
public ResponseEntity<ResponseDTO> deleteAuto(
        @RequestParam(required = true) Integer id) throws Exception {

    veicoliS.deleteAuto(id);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("deleted...")
            .build());
}

@DeleteMapping("delete/moto")
public ResponseEntity<ResponseDTO> deleteMoto(
        @RequestParam(required = true) Integer id) throws Exception {

    veicoliS.deleteMoto(id);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("deleted...")
            .build());
}

@DeleteMapping("delete/bici")
public ResponseEntity<ResponseDTO> deleteBici(
        @RequestParam(required = true) Integer id) throws Exception {

    veicoliS.deleteBici(id);

    return ResponseEntity.ok(ResponseDTO.builder()
            .msg("deleted...")
            .build());
}

// ── READ ──────────────────────────────────────────────────────────────────

@GetMapping("getById")
public ResponseEntity<Object> getById(
        @RequestParam(required = true) Integer id) throws Exception {

    return ResponseEntity.ok(veicoliS.getById(id));
}

@GetMapping("list")
public ResponseEntity<Object> list() throws Exception {

    return ResponseEntity.ok(veicoliS.list());
}

@GetMapping("findByFilter")
public ResponseEntity<Object> findByFilter(
        @RequestParam(required = false) Integer idVeicolo,
        @RequestParam(required = false) String tipoVeicolo,
        @RequestParam(required = false) String marca,
        @RequestParam(required = false) String modello,
        @RequestParam(required = false) Integer colore,
        @RequestParam(required = false) Integer categoria,
        @RequestParam(required = false) Integer alimentazione) throws Exception {

    return ResponseEntity.ok(
            veicoliS.findByFilter(
                    idVeicolo,
                    tipoVeicolo,
                    marca,
                    modello,
                    colore,
                    categoria,
                    alimentazione));
}

@GetMapping("getByMarcaLikeA")
public ResponseEntity<Object> getByMarcaLikeA() throws Exception {

    return ResponseEntity.ok(veicoliS.getByMarcaLikeA());
}

}
