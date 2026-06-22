package com.betacom.jpa.bici;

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
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.jpa.dto.output.BiciDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BiciTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void getByIdBiciTest() throws Exception {
		log.debug("getByIdBiciTest");

		MvcResult result = mockMvc.perform(get("/rest/bici/getById")
				.param("id", "1"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		BiciDTO dto = objectMapper.readValue(json, BiciDTO.class);
		log.debug("bici getById: {}", dto.toString());
	}

	@Test
	@Order(2)
	public void getByIdBiciTestError() throws Exception {
		log.debug("getByIdBiciTestError - id inesistente");

		mockMvc.perform(get("/rest/bici/getById")
				.param("id", "9999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(3)
	public void getByMarcaLikeABiciTest() throws Exception {
		log.debug("getByMarcaLikeABiciTest");

		MvcResult result = mockMvc.perform(get("/rest/bici/getByMarcaLikeA"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<BiciDTO> lista = objectMapper.readValue(json, new TypeReference<List<BiciDTO>>() {});
		lista.forEach(b -> log.debug(b.toString()));
	}

	@Test
	@Order(4)
	public void listAllBiciTest() throws Exception {
		log.debug("listAllBiciTest");

		MvcResult result = mockMvc.perform(get("/rest/bici/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<BiciDTO> lista = objectMapper.readValue(json, new TypeReference<List<BiciDTO>>() {});

		assertFalse(lista.isEmpty());
		lista.forEach(b -> log.debug(b.toString()));
	}

	@Test
	@Order(5)
	public void findByFilterBiciPieghevoleTest() throws Exception {
		log.debug("findByFilterBiciPieghevoleTest");

		MvcResult result = mockMvc.perform(get("/rest/bici/list")
				.param("pieghevole", "false"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<BiciDTO> lista = objectMapper.readValue(json, new TypeReference<List<BiciDTO>>() {});
		lista.forEach(b -> log.debug(b.toString()));
	}
	
	@TestConfiguration
	class TestConfig {

	    @Bean
	    public ObjectMapper objectMapper() {
	        return new ObjectMapper();
	    }
	}        
	}
        
        
