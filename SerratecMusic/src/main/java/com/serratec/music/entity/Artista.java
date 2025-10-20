package com.serratec.music.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "artista")
public class Artista {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_artista")
	@Schema(description = "Representa número de identificação do artista")
	private Long id;

	@NotBlank(message = "Este campo é obrigatório")
	@Column(name = "nome_artista")
	@Schema(description = "Nome do artista")
	private String nome;

	@NotBlank(message = "Este campo é obrigatório")
	@Column(name = "nacionalidade_usuario")
	@Schema(description = "Nacionalidade do artista")
	private String nacionalidade;

	@ManyToMany(mappedBy = "artistas")
	@Schema(description = "Lista de músicas associadas ao artista")
	private Set<Musica> musicas = new HashSet<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public Set<Musica> getMusicas() {
		return musicas;
	}

	public void setMusicas(Set<Musica> musicas) {
		this.musicas = musicas;
	}

}
