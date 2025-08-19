package com.bksystem.mailsender.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemSegurado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    private String marca;
    private String modelo;
    private Integer ano;
    private String placa;

    @Transient
    public String getDescricaoItem() {
        return String.format("%s, %s, %d - Placa %s",
                marca, modelo, ano, placa);
    }

}