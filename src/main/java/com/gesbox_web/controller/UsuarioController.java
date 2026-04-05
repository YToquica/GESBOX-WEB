/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gesbox_web.controller;

import com.gesbox_web.model.Usuario;
import com.gesbox_web.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repositorio; 

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", repositorio.findAll());
        model.addAttribute("usuario", new Usuario());
        return "index";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        repositorio.save(usuario);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) { // Usamos Long aqui tambien
        Usuario u = repositorio.findById(id).orElse(null);
        model.addAttribute("usuario", u);
        model.addAttribute("usuarios", repositorio.findAll());
        return "index";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        repositorio.deleteById(id);
        return "redirect:/";
    }
}
