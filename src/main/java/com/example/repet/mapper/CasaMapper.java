package com.example.repet.mapper;

import com.example.repet.dto.CasaDTO;
import com.example.repet.entity.Casa;
import com.example.repet.entity.Proprietar;
import com.example.repet.repository.ProprietarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CasaMapper {
    private final ProprietarRepository proprietarRepository;

    public CasaDTO toDTO(Casa c) {
        return new CasaDTO(c.getId(),c.getSuprafata(),c.getAnFinalizare(),c.getAdresa(),c.getTipCasa(),c.getProprietar().getId());
    }

    public Casa toCasa(CasaDTO dto) {
        Proprietar proprietar = proprietarRepository.findById(dto.getProprietarId())
            .orElseThrow();

        return new Casa(dto.getId(),dto.getSuprafata(),dto.getAnFinalizare(),dto.getAdresa(),dto.getTipCasa(),proprietar);
    }
}
