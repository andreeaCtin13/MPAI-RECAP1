package com.example.repet.service;

import com.example.repet.dto.CasaDTO;
import com.example.repet.dto.ProprietarDTO;
import com.example.repet.mapper.ProprietarMapper;
import com.example.repet.repository.ProprietarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProprietarService {
    private final ProprietarMapper proprietarMapper;
    private final ProprietarRepository proprietarRepository;

    public void addProprietar(ProprietarDTO dto) {
        proprietarRepository.save(proprietarMapper.toProprietar(dto));
    }

    public List<ProprietarDTO> getAll(){
        return proprietarRepository.findAll().stream().map(x->proprietarMapper.toDTO(x)).toList();
    }

    public boolean verifyExists(Long proprietarId) {
        return proprietarRepository.existsById(proprietarId);
    }
}
