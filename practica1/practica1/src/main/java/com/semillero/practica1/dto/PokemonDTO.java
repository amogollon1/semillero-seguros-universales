package com.semillero.practica1.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

//@JsonIgnoreProperties(ignoreUnknown = false)
public class PokemonDTO implements Serializable {

    private static final long serialVersionUID = -3416432010018342628L;
    
    private Long id;
    @JsonAlias("name")
    private String nombre;
    @JsonAlias("height")
    private Double altura;
    @JsonAlias("weight")
    private Double peso;
    private List<String> tipos;
    private String imagen;

    @JsonProperty("types")
    public void unpackTypes(List<TypeEntry> typeEntries) {
        if (typeEntries != null) {
            this.tipos = typeEntries.stream()
                    .map(t -> t.getType().getName())
                    .toList();
        }
    }

    @JsonProperty("sprites")
    public void unpackSprites(Map<String, Object> spritesMap) {
        if (spritesMap != null) {
            this.imagen = (String) spritesMap.get("front_default");
        }
    }

    public static class TypeEntry {
        private TypeDetail type;
        public TypeDetail getType() { return type; }
        public void setType(TypeDetail type) { this.type = type; }
    }

    public static class TypeDetail {
        private String name;
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getAltura() {
		return altura;
	}

	public void setAltura(Double altura) {
		this.altura = altura;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public List<String> getTipos() {
		return tipos;
	}

	public void setTipos(List<String> tipos) {
		this.tipos = tipos;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
}