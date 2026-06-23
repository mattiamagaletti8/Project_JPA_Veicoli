package com.betacom.jpa;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.betacom.jpa.veicoli.VeicoliTest;
import com.betacom.jpa.auto.AutoTest;
import com.betacom.jpa.moto.MotoTest;
import com.betacom.jpa.bici.BiciTest;

@Suite
@SelectClasses({
    VeicoliTest.class,
    AutoTest.class,
    MotoTest.class,
    BiciTest.class
})
public class SuiteClass {

}