package com.despesa.gastos.domain;


import com.despesa.gastos.dto.UsuarioRequestDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "usuario")

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @Email
    @Column(nullable = false, unique = true)
    private String email;


    //Auditoria
    @Column(name = "data_criacao")
    @CreatedDate
    private LocalDateTime dataCriacao;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Despesas> despesas;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Lucro> lucros;


    public Usuario (UsuarioRequestDto usuarioRequestDto){
        this.nome = usuarioRequestDto.nome();
        this.email = usuarioRequestDto.email();
    }



}
