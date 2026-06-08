package com.example.repet.loader;


import com.example.repet.dto.ProprietarDTO;
import com.example.repet.service.ProprietarService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final ObjectMapper objectMapper;
    private final ProprietarService proprietarService;

    @Override
    public void run(String... args) throws Exception {
        Resource resource = new ClassPathResource("data/proprietari.txt");

        List<ProprietarDTO> entities = objectMapper.readValue(resource.getInputStream(), new TypeReference<List<ProprietarDTO>>() {});

        for (ProprietarDTO dto:entities) {
            proprietarService.addProprietar(dto);
        }
    }
}
