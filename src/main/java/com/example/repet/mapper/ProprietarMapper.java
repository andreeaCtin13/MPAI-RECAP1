package com.example.repet.mapper;

import com.example.repet.dto.ProprietarDTO;
import com.example.repet.entity.Proprietar;
import org.springframework.stereotype.Component;

@Component
public class ProprietarMapper {
    public ProprietarDTO toDTO(Proprietar p) {
        return new ProprietarDTO(p.getId(),p.getNume(),p.getVenitAnualBrut(),p.getProprietati());
    }

    public Proprietar toProprietar(ProprietarDTO p) {
        return new Proprietar(p.getId(),p.getNume(),p.getVenitAnualBrut(),p.getProprietati());
    }
}
