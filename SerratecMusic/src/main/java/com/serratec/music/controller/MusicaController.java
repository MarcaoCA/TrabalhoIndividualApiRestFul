package com.serratec.music.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.serratec.music.entity.Artista;
import com.serratec.music.entity.Musica;
import com.serratec.music.repository.ArtistaRepository;
import com.serratec.music.repository.MusicaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/musicas")
@Tag(name = "Músicas", description = "Endpoints para gerenciamento de músicas")
public class MusicaController {

    @Autowired
    private MusicaRepository musicaRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

    @GetMapping
    @Operation(summary = "Lista todas as músicas")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Músicas listadas com sucesso") })
    public ResponseEntity<List<Musica>> listar() {
        return ResponseEntity.ok(musicaRepository.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma música por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Música encontrada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Música não encontrada")
    })
    public ResponseEntity<Musica> buscarPorId(@PathVariable Long id) {
        Optional<Musica> musica = musicaRepository.findById(id);
        if (musica.isPresent()) {
            return ResponseEntity.ok(musica.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Cria uma nova música")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Música criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou artista não encontrado")
    })
    public ResponseEntity<Musica> criar(@Valid @RequestBody Musica musica) {
        Set<Artista> artistas = new HashSet<>();
        if (musica.getArtistas() != null) {
            for (Artista artistaInfo : musica.getArtistas()) {
                Optional<Artista> artistaBD = artistaRepository.findById(artistaInfo.getId());
                if (artistaBD.isPresent()) {
                    artistas.add(artistaBD.get());
                } else {
                    return ResponseEntity.badRequest().build();
                }
            }
        }
        musica.setArtistas(artistas);
        Musica novaMusica = musicaRepository.save(musica);
        return new ResponseEntity<>(novaMusica, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma música existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Música atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Música não encontrada"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou artista não encontrado")
    })
    public ResponseEntity<Musica> atualizar(@PathVariable Long id, @Valid @RequestBody Musica musica) {
        if (!musicaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        Set<Artista> artistas = new HashSet<>();
        if (musica.getArtistas() != null) {
            for (Artista artistaInfo : musica.getArtistas()) {
                Optional<Artista> artistaBD = artistaRepository.findById(artistaInfo.getId());
                if (artistaBD.isPresent()) {
                    artistas.add(artistaBD.get());
                } else {
                    return ResponseEntity.badRequest().build();
                }
            }
        }
        
        musica.setId(id);
        musica.setArtistas(artistas);
        Musica musicaAtualizada = musicaRepository.save(musica);
        return ResponseEntity.ok(musicaAtualizada);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta uma música")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Música deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Música não encontrada")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!musicaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        musicaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}