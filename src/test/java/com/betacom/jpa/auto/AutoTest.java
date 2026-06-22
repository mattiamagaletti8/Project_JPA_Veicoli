package com.betacom.jpa.auto;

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

import com.betacom.jpa.dto.output.AutoDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AutoTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void getByIdAutoTest() throws Exception {
		log.debug("getByIdAutoTest");

		MvcResult result = mockMvc.perform(get("/rest/auto/getById")
				.param("id", "1"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		AutoDTO dto = objectMapper.readValue(json, AutoDTO.class);
		log.debug("auto getById: {}", dto.toString());
	}

	@Test
	@Order(2)
	public void getByIdAutoTestError() throws Exception {
		log.debug("getByIdAutoTestError - id inesistente");

		mockMvc.perform(get("/rest/auto/getById")
				.param("id", "9999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(3)
	public void getByTargaTest() throws Exception {
		log.debug("getByTargaTest");

		MvcResult result = mockMvc.perform(get("/rest/auto/getByTarga")
				.param("targa", "AB123CD"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		AutoDTO dto = objectMapper.readValue(json, AutoDTO.class);
		log.debug("auto getByTarga: {}", dto.toString());
	}

	@Test
	@Order(4)
	public void getByTargaLikeATest() throws Exception {
		log.debug("getByTargaLikeATest");

		MvcResult result = mockMvc.perform(get("/rest/auto/getByTargaLikeA"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<AutoDTO> lista = objectMapper.readValue(json, new TypeReference<List<AutoDTO>>() {});
		lista.forEach(a -> log.debug(a.toString()));
	}

	@Test
	@Order(5)
	public void listAllAutoTest() throws Exception {
		log.debug("listAllAutoTest");

		MvcResult result = mockMvc.perform(get("/rest/auto/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<AutoDTO> lista = objectMapper.readValue(json, new TypeReference<List<AutoDTO>>() {});

		assertFalse(lista.isEmpty());
		lista.forEach(a -> log.debug(a.toString()));
	}

	@Test
	@Order(6)
	public void findByFilterAutoTest() throws Exception {
		log.debug("findByFilterAutoTest");

		MvcResult result = mockMvc.perform(get("/rest/auto/findByFilter")
				.param("marca", "Volkswagen"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<AutoDTO> lista = objectMapper.readValue(json, new TypeReference<List<AutoDTO>>() {});
		lista.forEach(a -> log.debug(a.toString()));
	}
	
	
	@TestConfiguration
	class TestConfig {

	    @Bean
	    public ObjectMapper objectMapper() {
	        return new ObjectMapper();
	    }
	}
	}