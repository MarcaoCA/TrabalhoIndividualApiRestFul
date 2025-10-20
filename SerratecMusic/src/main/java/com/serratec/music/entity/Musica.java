package com.serratec.music.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "musica")
public class Musica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_musica")
	@Schema(description = "Representa o número de identificação da música")
	private Long id;

	@NotBlank(message = "Este campo não pode estar em branco")
	@Column(name = "titulo_musica")
	@Schema(description = "Representa os títulos das músicas")
	private String titulo;

	@NotNull(message = "Este campo não pode estar em branco")
	@Column(name = "minutos_musica")
	@Schema(description = "Representa os minutos das musicas")
	private Integer minutos;

	@ManyToMany
	@JoinTable(name = "musica_artista", joinColumns = @JoinColumn(name = "id_musica"), inverseJoinColumns = @JoinColumn(name = "id_artista"))
	@Schema(description = "Artistas que gravaram a música")
	private Set<Artista> artistas = new HashSet<>();

	@Enumerated(EnumType.STRING)
	@Column(name = "genero_musical")
	@Schema(description = "Gênero musical da música")
	private GeneroMusical genero;

	@ManyToMany(mappedBy = "musicas")
	@Schema(description = "Playlists que contêm esta música")
	private Set<Playlist> playlists = new HashSet<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getMinutos() {
		return minutos;
	}

	public void setMinutos(Integer minutos) {
		this.minutos = minutos;
	}

	public Set<Artista> getArtistas() {
		return artistas;
	}

	public void setArtistas(Set<Artista> artistas) {
		this.artistas = artistas;
	}

	public GeneroMusical getGenero() {
		return genero;
	}

	public void setGenero(GeneroMusical genero) {
		this.genero = genero;
	}

	public Set<Playlist> getPlaylists() {
		return playlists;
	}

	public void setPlaylists(Set<Playlist> playlists) {
		this.playlists = playlists;
	}

}
