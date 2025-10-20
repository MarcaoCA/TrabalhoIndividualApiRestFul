package com.serratec.music.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "usuario")
@Schema(description = "Representa os usuários")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	@Schema(description = "Representa o número de identificação do usuario no banco de dados")
	private Long id;

	@NotBlank(message = "O nome é obrigatório")
	@Column(name = "nome_usuario")
	@Schema(description = "Representa o nome do usuário")
	private String nome;

	@NotBlank(message = "O e-mail é obrigatório")
	@Column(name = "email_usuario")
	@Schema(description = "Representa o email do usuário")
	@Email
	private String email;

	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
	@Schema(description = "Perfil associado ao usuário")
	private Perfil perfil;

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
	private List<Playlist> playlist = new ArrayList<Playlist>();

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Perfil getPerfil() {
		return perfil;
	}

	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}

	public List<Playlist> getPlaylist() {
		return playlist;
	}

	public void setPlaylist(List<Playlist> playlist) {
		this.playlist = playlist;
	}

}
