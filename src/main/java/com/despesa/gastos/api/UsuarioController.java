package com.despesa.gastos.api;

import com.despesa.gastos.domain.Usuario;
import com.despesa.gastos.domain.execeptions.BadRequestExeception;
import com.despesa.gastos.dto.ResponseSuccessDto;
import com.despesa.gastos.dto.UsuarioRequestDto;
import com.despesa.gastos.dto.UsuarioResponseDto;

import com.despesa.gastos.repository.UsuarioRepository;
import com.despesa.gastos.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioRepository repository;

    private final UsuarioService usuarioService;



    @PostMapping()
    public ResponseEntity<UsuarioResponseDto> criarUsuario(@RequestBody @Valid UsuarioRequestDto usuario) {
        try {
            var user = new Usuario(usuario);

            repository.save(user);


          URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(user.getId()).toUri();

          return ResponseEntity.created(location).body(new UsuarioResponseDto(user));


        }catch (BadRequestExeception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        List<Usuario> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<Usuario> buscarPorId(@PathVariable UUID id) {
//        Optional<Usuario> usuario = usuarioService.buscarPorId(id);
//        return usuario.map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario> buscarPorEmail(@PathVariable String email) {
        Optional<Usuario> usuario = usuarioService.buscarPorEmail(email);
        return usuario.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Usuario> atualizar(@PathVariable UUID id, @Valid @RequestBody Usuario usuario) {
//        Optional<Usuario> usuarioExistente = usuarioService.buscarPorId(id);
//        if (usuarioExistente.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        usuario.setId(id);
//        Usuario usuarioAtualizado = usuarioService.salvar(usuario);
//        return ResponseEntity.ok(usuarioAtualizado);
//    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
//        Optional<Usuario> usuario = usuarioService.buscarPorId(id);
//        if (usuario.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        usuarioService.deletar(id);
//        return ResponseEntity.noContent().build();
//    }
}
