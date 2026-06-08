package com.example.repet.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name="programari")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Casa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Float suprafata;

    @JsonProperty("anFinalizare")
    @JsonFormat(pattern = "dd/MM/yyyy")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date anFinalizare;

    private String adresa;

    @Enumerated(EnumType.STRING)
    private TipCasa tipCasa;

    @ManyToOne
    @JoinColumn(name = "proprietar_id")
    private Proprietar proprietar;
}
