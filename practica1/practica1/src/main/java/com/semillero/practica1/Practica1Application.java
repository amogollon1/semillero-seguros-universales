package com.semillero.practica1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.semillero.practica1.repository.PokemonRepository;
import com.semillero.practica1.repository.iTunesRepository;

@SpringBootApplication
public class Practica1Application {

    public static void main(String[] args) {
        SpringApplication.run(Practica1Application.class, args);
    }

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }
   
   @Bean
   public PokemonRepository pokemonRepository(RestClient.Builder restClientBuilder) {
       RestClient client = restClientBuilder.baseUrl("https://pokeapi.co/").build();
       RestClientAdapter adapter = RestClientAdapter.create(client);
       HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
       return factory.createClient(com.semillero.practica1.repository.PokemonRepository.class);
   }
   
   @Bean
   public iTunesRepository iTunesRepository(RestClient.Builder restClientBuilder) {
       RestClient client = restClientBuilder.baseUrl("https://itunes.apple.com/").build();
       RestClientAdapter adapter = RestClientAdapter.create(client);
       HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
       return factory.createClient(com.semillero.practica1.repository.iTunesRepository.class);
   }
}