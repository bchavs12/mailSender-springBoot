package com.bksystem.mailsender.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seguradoNome;
    private String seguradoNomeSocial;
    private String descricao;

    private String servico;

    @OneToOne(cascade = CascadeType.ALL)
    private ItemSegurado itemSegurado;

    // dados do declarante
    private String declaranteNome;
    private String declaranteNomeSocial;
    private String declaranteTelefone;
    private String declaranteEmail;


}