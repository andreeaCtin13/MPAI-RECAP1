package com.example.repet.service;

import com.example.repet.dto.CasaDTO;
import com.example.repet.dto.ProprietarDTO;
import com.example.repet.entity.Casa;
import com.example.repet.mapper.CasaMapper;
import com.example.repet.mapper.ProprietarMapper;
import com.example.repet.repository.CasaRepository;
import com.example.repet.repository.ProprietarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CasaService {
    private final CasaMapper casaMapper;
    private final CasaRepository casaRepository;
    private final ProprietarService proprietarService;

    public void addCasa(CasaDTO dto) {
        System.out.println("ajung aici 2");
        System.out.println(dto.toString());
        if (!proprietarService.verifyExists(dto.getProprietarId())){
           return;
        }
        casaRepository.save(casaMapper.toCasa(dto));
    }

    public List<CasaDTO> getAll(){
        return casaRepository.findAll().stream().map(x->casaMapper.toDTO(x)).toList();
    }

    public void deleteCasa(Long id) {
        casaRepository.deleteById(id);
    }


}
