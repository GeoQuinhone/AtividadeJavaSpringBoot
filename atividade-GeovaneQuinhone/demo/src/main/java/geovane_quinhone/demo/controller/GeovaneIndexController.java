package geovane_quinhone.demo.controller;

import geovane_quinhone.demo.model.GeovaneProfessor;
import geovane_quinhone.demo.repository.GeovaneProfessorRepository;
import geovane_quinhone.demo.service.GeovaneProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import geovane_quinhone.demo.service.GeovaneAlunoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GeovaneIndexController {

  @Autowired
    private GeovaneProfessorService service;

    @GetMapping("/")
    public String index(Model model) {

        var service = new GeovaneAlunoService();
        var alunos = service.listarAlunos();
        var prof = new GeovaneProfessor();
        prof.setNome("Geovane");
        prof.setTitulo("Professor de Inglês");

        model.addAttribute("totalAlunos", alunos.size());

        double media = alunos.stream()
                .mapToInt(a -> a.getIdade())
                .average()
                .orElse(0);

        model.addAttribute("mediaIdade", (int) media);

        return "index";
    };
}
