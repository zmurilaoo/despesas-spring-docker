package com.despesa.gastos.service;


import com.despesa.gastos.domain.Usuario;
import com.despesa.gastos.domain.execeptions.BadRequestExeception;
import com.despesa.gastos.domain.execeptions.ValidationUserExeception;
import com.despesa.gastos.dto.ResponseSuccessDto;
import com.despesa.gastos.dto.UsuarioRequestDto;
import com.despesa.gastos.dto.UsuarioResponseDto;

import com.despesa.gastos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private UsuarioRepository usuarioRepository;
    ;


    public List<Usuario> listarTodos() {
        if (listarTodos().isEmpty() && listarTodos() == null) {
            throw new ValidationUserExeception("Lista vazia!");
        }

        return usuarioRepository.findAll();
    }
//
//    public ResponseSuccessDto buscarPorId(String id) {
//        var idRecebido = UUID.fromString(id);
//
////        var idVerdadeiro = usuarioRepository.findById(idRecebido);
////
////        if(idVerdadeiro.isEmpty()) {
////            throw  new ValidationUserExeception("Id não encontrado!");
////        }
////
////        Usuario idValido = idVerdadeiro.get();
////
////        Usuario usuarioDto = mapper.usuario(idValido.getId());
////
////        ResponseSuccessDto responseSuccessDto = new ResponseSuccessDto("Usuario encontrado! ", usuarioDto);
////
////
////        return responseSuccessDto;
//
//    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public Usuario salvar(Usuario  usuario) {
        return usuarioRepository.save(usuario);
    }

//    public void deletar(UUID id) {
//        usuarioRepository.deleteById(id);
//    }

//    public boolean existePorEmail(String email) {
//        return usuarioRepository.existsByEmail(email);
//    }
}
