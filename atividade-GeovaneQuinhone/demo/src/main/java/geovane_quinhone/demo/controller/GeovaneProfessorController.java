package geovane_quinhone.demo.controller;

import geovane_quinhone.demo.model.GeovaneProfessor;
import geovane_quinhone.demo.service.GeovaneAlunoService;
import geovane_quinhone.demo.service.GeovaneProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class GeovaneProfessorController {

    @Autowired
    private GeovaneProfessorService service;

    @GetMapping("/professores")
    public String listar(Model model) {
        model.addAttribute("professores", service.listar());
        return "professor/professorList";
    }

    @GetMapping("/professores/new")
    public String novo (Model model) {
        model.addAttribute("professor", new GeovaneProfessor());
        return "professor/professorForm";
    }

    @PostMapping("/professores/salvar")
    public String salvar (@ModelAttribute GeovaneProfessor professor) {
        service.salvar(professor);
        return "redirect:/professores";
    }

    @GetMapping("/professores/alterar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("professor", service.buscarPorId(id));
        return "professor/professorForm";
    }

    @GetMapping("/professores/remover/{id}")
    public String remover(@PathVariable Long id) {
        service.remover(id);
        return "redirect:/professores";
    }
}


