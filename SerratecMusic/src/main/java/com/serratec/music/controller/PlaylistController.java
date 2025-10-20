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
import com.serratec.music.entity.Musica;
import com.serratec.music.entity.Playlist;
import com.serratec.music.entity.Usuario;
import com.serratec.music.repository.MusicaRepository;
import com.serratec.music.repository.PlaylistRepository;
import com.serratec.music.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/playlists")
@Tag(name = "Playlists", description = "Endpoints para gerenciamento de playlists")
public class PlaylistController {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MusicaRepository musicaRepository;

    @GetMapping
    @Operation(summary = "Lista todas as playlists")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Playlists listadas com sucesso") })
    public ResponseEntity<List<Playlist>> listar() {
        return ResponseEntity.ok(playlistRepository.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma playlist por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Playlist encontrada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Playlist não encontrada")
    })
    public ResponseEntity<Playlist> buscarPorId(@PathVariable Long id) {
        Optional<Playlist> playlist = playlistRepository.findById(id);
        if (playlist.isPresent()) {
            return ResponseEntity.ok(playlist.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Cria uma nova playlist associada a um usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Playlist criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou usuário não encontrado")
    })
    public ResponseEntity<Playlist> criar(@Valid @RequestBody Playlist playlist) {
        if (playlist.getUsuario() == null || playlist.getUsuario().getId() == null) {
            return ResponseEntity.badRequest().build();
        }

        Optional<Usuario> usuario = usuarioRepository.findById(playlist.getUsuario().getId());
        if (usuario.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        playlist.setUsuario(usuario.get());
        Playlist novaPlaylist = playlistRepository.save(playlist);
        return new ResponseEntity<>(novaPlaylist, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma playlist (nome, descrição e lista de músicas)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Playlist atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Playlist não encontrada"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou música não encontrada")
    })
    public ResponseEntity<Playlist> atualizar(@PathVariable Long id, @Valid @RequestBody Playlist playlist) {
        Optional<Playlist> playlistExistenteOpt = playlistRepository.findById(id);
        if (playlistExistenteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Playlist playlistExistente = playlistExistenteOpt.get();
        playlistExistente.setNome(playlist.getNome());
        playlistExistente.setDescricao(playlist.getDescricao());

        Set<Musica> musicasAtualizadas = new HashSet<>();
        if (playlist.getMusicas() != null) {
            for (Musica musicaInfo : playlist.getMusicas()) {
                Optional<Musica> musicaBD = musicaRepository.findById(musicaInfo.getId());
                if (musicaBD.isPresent()) {
                    musicasAtualizadas.add(musicaBD.get());
                } else {
                    return ResponseEntity.badRequest().build();
                }
            }
        }
        
        playlistExistente.setMusicas(musicasAtualizadas);
        
        if (playlist.getUsuario() != null && playlist.getUsuario().getId() != null) {
             Optional<Usuario> usuario = usuarioRepository.findById(playlist.getUsuario().getId());
             if (usuario.isPresent()) {
                 playlistExistente.setUsuario(usuario.get());
             } else {
                 return ResponseEntity.badRequest().build();
             }
        }

        Playlist playlistSalva = playlistRepository.save(playlistExistente);
        return ResponseEntity.ok(playlistSalva);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta uma playlist")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Playlist deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Playlist não encontrada")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!playlistRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        playlistRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}