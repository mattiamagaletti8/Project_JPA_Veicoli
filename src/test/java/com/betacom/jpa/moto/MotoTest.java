package com.betacom.jpa.moto;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.fasterxml.jackson.core.type.TypeReference;

import com.betacom.jpa.dto.output.MotoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MotoTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void getByIdMotoTest() throws Exception {
		log.debug("getByIdMotoTest");

		MvcResult result = mockMvc.perform(get("/rest/moto/getById")
				.param("id", "1"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		MotoDTO dto = objectMapper.readValue(json, MotoDTO.class);
		log.debug("moto getById: {}", dto.toString());
	}

	@Test
	@Order(2)
	public void getByIdMotoTestError() throws Exception {
		log.debug("getByIdMotoTestError - id inesistente");

		mockMvc.perform(get("/rest/moto/getById")
				.param("id", "9999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(3)
	public void getByTargaLikeAMotoTest() throws Exception {
		log.debug("getByTargaLikeAMotoTest");

		MvcResult result = mockMvc.perform(get("/rest/moto/getByTargaLikeA"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<MotoDTO> lista = objectMapper.readValue(json, new TypeReference<List<MotoDTO>>() {});
		lista.forEach(m -> log.debug(m.toString()));
	}

	@Test
	@Order(4)
	public void listAllMotoTest() throws Exception {
		log.debug("listAllMotoTest");

		MvcResult result = mockMvc.perform(get("/rest/moto/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<MotoDTO> lista = objectMapper.readValue(json, new TypeReference<List<MotoDTO>>() {});

		assertFalse(lista.isEmpty());
		lista.forEach(m -> log.debug(m.toString()));
	}

	@Test
	@Order(5)
	public void findByFilterMotoTest() throws Exception {
		log.debug("findByFilterMotoTest");

		MvcResult result = mockMvc.perform(get("/rest/moto/list")
				.param("marca", "Honda"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<MotoDTO> lista = objectMapper.readValue(json, new TypeReference<List<MotoDTO>>() {});
		lista.forEach(m -> log.debug(m.toString()));
	}
	
	
	@TestConfiguration
	class TestConfig {

	    @Bean
	    public ObjectMapper objectMapper() {
	        return new ObjectMapper();
	    }
	}
}