package com.example.repet.dto;

import com.example.repet.entity.Proprietar;
import com.example.repet.entity.TipCasa;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CasaDTO {
    private Long id;
    private Float suprafata;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date anFinalizare;
    private String adresa;
    private TipCasa tipCasa;
    private Long proprietarId;
}
