package geovane_quinhone.demo.controller;

import geovane_quinhone.demo.model.GeovaneAluno;
import geovane_quinhone.demo.service.GeovaneAlunoService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/alunos")

public class GeovaneAlunoController {

    @GetMapping
    public String listarAlunos(Model model) {
        var service = new GeovaneAlunoService();
        var alunos = service.listarAlunos();
        model.addAttribute("alunos", alunos);
        return "aluno/alunoList";
    }

    @GetMapping("/new")
    public String abrirForm(Model model) {
        model.addAttribute("geovaneAluno", new GeovaneAluno());
        return "aluno/alunoForm";
    }

    @PostMapping("/salvar")
    public String Salvar(GeovaneAluno geovaneAluno, Model model) {
        var service = new GeovaneAlunoService();
        service.salvar(geovaneAluno);
        return "redirect:/";
    }

    @GetMapping("/alterar/{ra}")
    public String alterar (@PathVariable long ra, Model model) {
        System.out.println(ra);

        var service = new GeovaneAlunoService();

        var aluno = service.buscarPorId(ra);
        model.addAttribute("geovaneAluno", aluno);

        return "aluno/alunoForm";
    };

    @GetMapping("/remover/{ra}")
    public String remover(@PathVariable Long ra, Model model) {
      var service = new GeovaneAlunoService();
      service.remover(ra);

      return "redirect:/alunos";
    };

    @GetMapping("/")
    public String home() {
        return "redirect:/alunos";
    }
}
