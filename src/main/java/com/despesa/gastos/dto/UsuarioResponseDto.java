package com.despesa.gastos.dto;

import com.despesa.gastos.domain.Usuario;

public record UsuarioResponseDto(String nome, String email) {


    public UsuarioResponseDto(Usuario usuario) {
        this(usuario.getNome(), usuario.getEmail());
    }

}
