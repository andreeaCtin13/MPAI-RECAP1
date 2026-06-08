package com.example.repet.dto;

import com.example.repet.entity.Casa;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ProprietarDTO {
    private Long id;
    private String nume;
    private Double venitAnualBrut;
    private List<Casa> proprietati;
}
