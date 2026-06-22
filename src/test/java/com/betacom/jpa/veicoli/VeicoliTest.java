package com.betacom.jpa.veicoli;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.input.MotoReq;
import com.betacom.jpa.dto.output.ResponseDTO;
import com.betacom.jpa.dto.output.VeicoliDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VeicoliTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	// ── CREATE AUTO ───────────────────────────────────────────────────────────

	@Test
	@Order(1)
	public void createAutoTest() throws Exception {
		log.debug("createAutoTest");

		AutoReq req = new AutoReq();
		req.setModello("Golf");
		req.setMarca("Volkswagen");
		req.setAnnoProduzione(2020);
		req.setIdColore(1);
		req.setIdCategoria(1);
		req.setIdTipoAlimentazione(1);
		req.setTarga("AB123CD");
		req.setCilindrata(1600);
		req.setNumeroPorte(4);

		MvcResult result = mockMvc.perform(post("/rest/veicoli/create/auto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc createAuto: {}", dto.getMsg());
	}

	@Test
	@Order(2)
	public void createAutoTestError() throws Exception {
		log.debug("createAutoTestError - targa mancante");

		AutoReq req = new AutoReq();
		req.setModello("Golf");
		req.setMarca("Volkswagen");
		req.setAnnoProduzione(2020);
		req.setIdColore(1);
		req.setIdCategoria(1);
		req.setIdTipoAlimentazione(1);
		// targa assente -> errore di validazione
		req.setCilindrata(1600);
		req.setNumeroPorte(4);

		MvcResult result = mockMvc.perform(post("/rest/veicoli/create/auto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc createAutoError: {}", dto.getMsg());
	}

	// ── CREATE MOTO ───────────────────────────────────────────────────────────

	@Test
	@Order(3)
	public void createMotoTest() throws Exception {
		log.debug("createMotoTest");

		MotoReq req = new MotoReq();
		req.setModello("CBR500R");
		req.setMarca("Honda");
		req.setAnnoProduzione(2021);
		req.setIdColore(2);
		req.setIdCategoria(2);
		req.setIdTipoAlimentazione(1);
		req.setTarga("CD456EF");
		req.setCilindrata(500);

		MvcResult result = mockMvc.perform(post("/rest/veicoli/create/moto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc createMoto: {}", dto.getMsg());
	}

	@Test
	@Order(4)
	public void createMotoTestError() throws Exception {
		log.debug("createMotoTestError - marca mancante");

		MotoReq req = new MotoReq();
		req.setModello("CBR500R");
		// marca assente -> errore di validazione
		req.setAnnoProduzione(2021);
		req.setIdColore(2);
		req.setIdCategoria(2);
		req.setIdTipoAlimentazione(1);
		req.setTarga("CD456EF");
		req.setCilindrata(500);

		MvcResult result = mockMvc.perform(post("/rest/veicoli/create/moto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc createMotoError: {}", dto.getMsg());
	}

	// ── CREATE BICI ───────────────────────────────────────────────────────────

	@Test
	@Order(5)
	public void createBiciTest() throws Exception {
		log.debug("createBiciTest");

		BiciReq req = new BiciReq();
		req.setModello("Turbo 26");
		req.setMarca("Atala");
		req.setAnnoProduzione(2019);
		req.setIdColore(3);
		req.setIdCategoria(3);
		req.setTipoFreno("Disco");
		req.setTipoSospensione("Anteriore");
		req.setNumeroMarce(6);
		req.setPieghevole(false);

		MvcResult result = mockMvc.perform(post("/rest/veicoli/create/bici")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc createBici: {}", dto.getMsg());
	}

	@Test
	@Order(6)
	public void createBiciTestError() throws Exception {
		log.debug("createBiciTestError - tipoFreno mancante");

		BiciReq req = new BiciReq();
		req.setModello("Turbo 26");
		req.setMarca("Atala");
		req.setAnnoProduzione(2019);
		req.setIdColore(3);
		req.setIdCategoria(3);
		// tipoFreno assente -> errore di validazione
		req.setTipoSospensione("Anteriore");
		req.setNumeroMarce(6);
		req.setPieghevole(false);

		MvcResult result = mockMvc.perform(post("/rest/veicoli/create/bici")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc createBiciError: {}", dto.getMsg());
	}

	// ── UPDATE ────────────────────────────────────────────────────────────────

	@Test
	@Order(7)
	public void updateAutoTest() throws Exception {
		log.debug("updateAutoTest");

		AutoReq req = new AutoReq();
		req.setIdAuto(1);
		req.setNumeroPorte(2);

		MvcResult result = mockMvc.perform(put("/rest/veicoli/update/auto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc updateAuto: {}", dto.getMsg());
	}

	@Test
	@Order(8)
	public void updateAutoTestError() throws Exception {
		log.debug("updateAutoTestError - id mancante");

		AutoReq req = new AutoReq();
		// idAuto assente -> errore di validazione
		req.setNumeroPorte(2);

		MvcResult result = mockMvc.perform(put("/rest/veicoli/update/auto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc updateAutoError: {}", dto.getMsg());
	}

	@Test
	@Order(9)
	public void updateMotoTest() throws Exception {
		log.debug("updateMotoTest");

		MotoReq req = new MotoReq();
		req.setIdMoto(1);
		req.setCilindrata(600);

		MvcResult result = mockMvc.perform(put("/rest/veicoli/update/moto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc updateMoto: {}", dto.getMsg());
	}

	@Test
	@Order(10)
	public void updateBiciTest() throws Exception {
		log.debug("updateBiciTest");

		BiciReq req = new BiciReq();
		req.setIdBici(1);
		req.setNumeroMarce(3);

		MvcResult result = mockMvc.perform(put("/rest/veicoli/update/bici")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc updateBici: {}", dto.getMsg());
	}

	// ── READ ──────────────────────────────────────────────────────────────────

	@Test
	@Order(11)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");

		MvcResult result = mockMvc.perform(get("/rest/veicoli/getById")
				.param("id", "1"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		VeicoliDTO dto = objectMapper.readValue(json, VeicoliDTO.class);
		log.debug("veicolo getById: {}", dto.toString());
	}

	@Test
	@Order(12)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError - id inesistente");

		mockMvc.perform(get("/rest/veicoli/getById")
				.param("id", "9999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(13)
	public void listAllVeicoliTest() throws Exception {
		log.debug("listAllVeicoliTest");

		MvcResult result = mockMvc.perform(get("/rest/veicoli/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<VeicoliDTO> lista = objectMapper.readValue(json, new TypeReference<List<VeicoliDTO>>() {});

		assertFalse(lista.isEmpty());
		lista.forEach(v -> log.debug(v.toString()));
	}

	@Test
	@Order(14)
	public void findByFilterTest() throws Exception {
		log.debug("findByFilterTest");

		MvcResult result = mockMvc.perform(get("/rest/veicoli/findByFilter")
				.param("marca", "Volkswagen"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<VeicoliDTO> lista = objectMapper.readValue(json, new TypeReference<List<VeicoliDTO>>() {});
		lista.forEach(v -> log.debug(v.toString()));
	}

	@Test
	@Order(15)
	public void getByMarcaLikeATest() throws Exception {
		log.debug("getByMarcaLikeATest");

		MvcResult result = mockMvc.perform(get("/rest/veicoli/getByMarcaLikeA"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<VeicoliDTO> lista = objectMapper.readValue(json, new TypeReference<List<VeicoliDTO>>() {});
		lista.forEach(v -> log.debug(v.toString()));
	}

	// ── DELETE ────────────────────────────────────────────────────────────────

	@Test
	@Order(16)
	public void deleteAutoTest() throws Exception {
		log.debug("deleteAutoTest");

		// Prima crea un'auto da eliminare
		AutoReq req = new AutoReq();
		req.setModello("Panda");
		req.setMarca("Fiat");
		req.setAnnoProduzione(2018);
		req.setIdColore(1);
		req.setIdCategoria(1);
		req.setIdTipoAlimentazione(1);
		req.setTarga("EF789GH");
		req.setCilindrata(900);
		req.setNumeroPorte(5);

		mockMvc.perform(post("/rest/veicoli/create/auto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());

		// Poi elimina (id 2 = seconda auto creata)
		MvcResult result = mockMvc.perform(delete("/rest/veicoli/delete/auto")
				.param("id", "2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc deleteAuto: {}", dto.getMsg());
	}

	@Test
	@Order(17)
	public void deleteAutoTestError() throws Exception {
		log.debug("deleteAutoTestError - id inesistente");

		MvcResult result = mockMvc.perform(delete("/rest/veicoli/delete/auto")
				.param("id", "9999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc deleteAutoError: {}", dto.getMsg());
	}

	@Test
	@Order(18)
	public void deleteMotoTest() throws Exception {
		log.debug("deleteMotoTest");

		// Prima crea una moto da eliminare
		MotoReq req = new MotoReq();
		req.setModello("MT-07");
		req.setMarca("Yamaha");
		req.setAnnoProduzione(2022);
		req.setIdColore(1);
		req.setIdCategoria(2);
		req.setIdTipoAlimentazione(1);
		req.setTarga("GH012IJ");
		req.setCilindrata(689);

		mockMvc.perform(post("/rest/veicoli/create/moto")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());

		MvcResult result = mockMvc.perform(delete("/rest/veicoli/delete/moto")
				.param("id", "2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc deleteMoto: {}", dto.getMsg());
	}

	@Test
	@Order(19)
	public void deleteBiciTest() throws Exception {
		log.debug("deleteBiciTest");

		// Prima crea una bici da eliminare
		BiciReq req = new BiciReq();
		req.setModello("City 20");
		req.setMarca("Bianchi");
		req.setAnnoProduzione(2020);
		req.setIdColore(2);
		req.setIdCategoria(3);
		req.setTipoFreno("V-Brake");
		req.setTipoSospensione("Rigida");
		req.setNumeroMarce(1);
		req.setPieghevole(true);

		mockMvc.perform(post("/rest/veicoli/create/bici")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());

		MvcResult result = mockMvc.perform(delete("/rest/veicoli/delete/bici")
				.param("id", "2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseDTO dto = objectMapper.readValue(json, ResponseDTO.class);
		log.debug("rc deleteBici: {}", dto.getMsg());
	}
	
	@TestConfiguration
	class TestConfig {

	    @Bean
	    public ObjectMapper objectMapper() {
	        return new ObjectMapper();
	    }
	}
}