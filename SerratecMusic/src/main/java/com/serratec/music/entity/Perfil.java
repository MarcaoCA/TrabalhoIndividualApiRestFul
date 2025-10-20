package com.serratec.music.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "perfil")
public class Perfil {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_perfil")
	@Schema(description = "Representa o número de identificação do usuário")
	private Long id;

	@NotBlank(message = "O telefone é obrigatório")
	@Column(name = "telefone_perfil")
	@Schema(description = "Representa o telefone do perfil")
	@Size(min = 10, max = 15)
	private String telefone;

	@NotNull(message = "A data de nascimento é obrigatória")
	@Column(name = "data_de_nascimento_perfil")
	@Schema(description = "Data de nascimento do perfil")
	private LocalDate dataNascimento;

	@OneToOne
	@JoinColumn(name = "id_usuario")
	@Schema(description = "Usuario relacionado ao perfil")
	private Usuario usuario;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

}
