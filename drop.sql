
    set client_min_messages = WARNING;

    alter table if exists abbonamento_attivita 
       drop constraint if exists FK853iwjge5sco7nac3v8pvs72v;

    alter table if exists abbonamento_attivita 
       drop constraint if exists FK7slwjgyb7wchv5gnm07g9m6v1;

    alter table if exists abbonamento_socio 
       drop constraint if exists fk_abbonamento_socio;

    alter table if exists auto 
       drop constraint if exists fk_auto_veicolo;

    alter table if exists bici 
       drop constraint if exists fk_bici_veicolo;

    alter table if exists moto 
       drop constraint if exists fk_moto_veicolo;

    alter table if exists pagamento_ricevute 
       drop constraint if exists fk_pagamento_abbonamento;

    alter table if exists pagamento_ricevute 
       drop constraint if exists fk_pagamento_attivita;

    alter table if exists socio 
       drop constraint if exists fk_socio_certificato;

    alter table if exists veicolo 
       drop constraint if exists fk_veicolo_categoria;

    alter table if exists veicolo 
       drop constraint if exists fk_veicolo_colore;

    alter table if exists veicolo 
       drop constraint if exists fk_veicolo_alimentazione;

    drop table if exists abbonamento_attivita cascade;

    drop table if exists abbonamento_socio cascade;

    drop table if exists attivita cascade;

    drop table if exists auto cascade;

    drop table if exists bici cascade;

    drop table if exists categoria cascade;

    drop table if exists certificato_medico cascade;

    drop table if exists colore cascade;

    drop table if exists messaggi_sistema cascade;

    drop table if exists moto cascade;

    drop table if exists pagamento_ricevute cascade;

    drop table if exists socio cascade;

    drop table if exists tipo_alimentazione cascade;

    drop table if exists veicolo cascade;
