package com.example.repet.controller;

import com.example.repet.dto.CasaDTO;
import com.example.repet.dto.ProprietarDTO;
import com.example.repet.entity.Proprietar;
import com.example.repet.mapper.ProprietarMapper;
import com.example.repet.repository.CasaRepository;
import com.example.repet.repository.ProprietarRepository;
import com.example.repet.service.CasaService;
import com.example.repet.service.ProprietarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class Home {
    private final ProprietarService proprietarService;
    private final ProprietarMapper proprietarMapper;

    private final CasaService casaService;

    @GetMapping
    public String getHome(Model model){
        List<Proprietar> proprietari = proprietarService.getAll().stream().map(x->proprietarMapper.toProprietar(x)).toList();
        model.addAttribute("proprietari",proprietari);
        model.addAttribute("casa",new CasaDTO());

        return "/home";
    }

    @PostMapping("/postProprietate")
    public String postProprietate(@ModelAttribute("casa") CasaDTO dto) {
        System.out.println("ajung aici 1");
        casaService.addCasa(dto);

        return "redirect:/";
    }

    @GetMapping("/deleteProprietate/{id}")
    public String deleteProgramare(@PathVariable Long id){
        casaService.deleteCasa(id);
        return "redirect:/";
    }
}
