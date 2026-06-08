package com.example.repet.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@Table(name="pacienti")
@NoArgsConstructor
@Setter
@Getter
@ToString
public class Proprietar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nume;

    private Double venitAnualBrut;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "proprietar_id")
    private List<Casa> proprietati;

}
