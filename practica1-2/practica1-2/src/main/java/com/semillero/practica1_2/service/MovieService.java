package com.semillero.practica1_2.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import com.semillero.practica1_2.dto.MovieDTO;
import com.semillero.practica1_2.entity.MovieLog;
import com.semillero.practica1_2.entity.MovieResult;
import com.semillero.practica1_2.repository.MovieLogRepository;
import com.semillero.practica1_2.repository.MovieResultRepository;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/tmdb")
public class MovieService {

	MovieLogRepository mLr;
	MovieResultRepository mRr;
	
	public MovieService(MovieLogRepository mLr, MovieResultRepository mRr) {
		this.mLr = mLr;
		this.mRr = mRr;
	}
	
	private static final String TMDB_URL_BASE = "https://api.themoviedb.org/3";
	
	@Value("${tmdb.api-key}")
	private String apiKey;
	
	ObjectMapper objectMapper = new ObjectMapper();
	RestClient restClient = RestClient.create(TMDB_URL_BASE);
	
	@GetMapping("/find/movie")
	public ResponseEntity<?> findMovie(@RequestParam("title") String title) {
		
		String encodedTitle = "";
		try {
			encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8.toString());
		} catch (Exception e) {
			encodedTitle = title;
		}

		String respuesta = restClient.get()
					.uri("/search/movie?query={title}&api_key={apiKey}", title, apiKey)
					.retrieve()
					.onStatus(status -> status.isError(), (request, response) -> {})
					.body(String.class);
		
		JsonNode respuestaJson = null;
		Boolean error = false;
		ResponseEntity<?> respuestaError = null;
		
		try {
			respuestaJson = objectMapper.readTree(respuesta);
		} catch (Exception e) {
			error = true;
			respuestaError = ResponseEntity
					.status(HttpStatus.BAD_GATEWAY)
					.body("La respuesta del servicio externo no tiene un formato JSON válido.");
		}
		
		JsonNode results = null;
		if (!error) {
			results = respuestaJson.get("results");
			
			if (results == null || results.isNull()) {
				error = true;
				JsonNode errorMessage = respuestaJson.get("status_message");
				
				if (errorMessage == null || errorMessage.isNull()) {
					respuestaError = ResponseEntity
							.status(HttpStatus.BAD_GATEWAY)
							.body("La API no devolvió resultados.");
				} else {
					respuestaError = ResponseEntity
							.status(HttpStatus.BAD_REQUEST)
							.body(errorMessage.asString());
				}
			}
		}
		
		MovieLog log = new MovieLog();
		log.setFechaConsulta(LocalDateTime.now());
		log.setUrlConsultada(TMDB_URL_BASE + "/search/movie?query=" + encodedTitle);
		
		if (respuestaJson != null) {
			log.setRespuestaJson(objectMapper.writeValueAsString(respuestaJson));
		} else {
			log.setRespuestaJson(respuesta);
		}
		mLr.save(log);
		
		if (error) {
			return respuestaError;
		}
		
		List<MovieDTO> dtos = new ArrayList<>();
		
		for(JsonNode r : results) {
			MovieDTO dto = new MovieDTO();
			MovieResult movieResult = new MovieResult();
			
			dto.setId(r.get("id").asInt());
			dto.setTitulo(r.get("title").asString());
			
			JsonNode releaseDateNode = r.get("release_date");
			if (releaseDateNode != null && !releaseDateNode.isNull() && !releaseDateNode.asString().isBlank()) {
				dto.setFechaEstreno(LocalDate.parse(releaseDateNode.asString()));
			} else {
				dto.setFechaEstreno(null);
			}
			
			dto.setPopularidad(r.get("popularity").asDouble());
			dto.setIdiomaOriginal(r.get("original_language").asString());
			dto.setPoster(r.get("poster_path").asString());
			
			dtos.add(dto);
			
			movieResult.setMovieLog(log);
			movieResult.setTitulo(dto.getTitulo());
			movieResult.setIdPelicula(dto.getId());
			movieResult.setFechaEstreno(dto.getFechaEstreno());
			movieResult.setPopularidad(dto.getPopularidad());
			movieResult.setIdioma(dto.getIdiomaOriginal());
			movieResult.setPoster(dto.getPoster());
			
			mRr.save(movieResult);
		}
		
		return ResponseEntity.ok(dtos);
	}
}