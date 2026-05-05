package geovane_quinhone.demo.service;

import geovane_quinhone.demo.model.GeovaneProfessor;
import geovane_quinhone.demo.repository.GeovaneProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeovaneProfessorService {

    @Autowired
    private GeovaneProfessorRepository repository;

    public GeovaneProfessor salvar(GeovaneProfessor entity) {
        return repository.save(entity);
    }

    public List<GeovaneProfessor> listar () {
        return repository.findAll();
    }

    public GeovaneProfessor buscarPorId(Long id) {
        return  repository.findById(id).orElse(null);
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }
}
