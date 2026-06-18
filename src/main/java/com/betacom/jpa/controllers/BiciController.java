package com.betacom.jpa.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.betacom.jpa.services.interfaces.IBiciServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/bici")
public class BiciController {

    private final IBiciServices biciS;

    @GetMapping("getById")
    public ResponseEntity<Object> getById(@RequestParam(required = true) Integer id) throws Exception {
        return ResponseEntity.ok(biciS.getById(id));
    }

    @GetMapping("getByMarcaLikeA")
    public ResponseEntity<Object> getByMarcaLikeA() throws Exception {
        return ResponseEntity.ok(biciS.getByMarcaLikeA());
    }

    @GetMapping("list")
    public ResponseEntity<Object> list(
            @RequestParam(required = false) Integer idBici,
            @RequestParam(required = false) String marca,
            @RequestParam(required = false) String modello,
            @RequestParam(required = false) Integer colore,
            @RequestParam(required = false) Integer categoria,
            @RequestParam(required = false) Boolean pieghevole
    ) throws Exception {
        return ResponseEntity.ok(biciS.list(idBici, marca, modello, colore, categoria, pieghevole));
    }
}