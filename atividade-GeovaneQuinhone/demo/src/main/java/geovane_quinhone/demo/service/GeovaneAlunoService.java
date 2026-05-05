package geovane_quinhone.demo.service;

import geovane_quinhone.demo.dao.GeovaneAlunoDao;
import geovane_quinhone.demo.model.GeovaneAluno;

import java.util.ArrayList;
import java.util.List;

public class GeovaneAlunoService {

    public boolean salvar (GeovaneAluno aluno) {
        var geovaneAlunoDao = new GeovaneAlunoDao();

        return aluno.getRa() == null
                ? geovaneAlunoDao.salvar(aluno)
                : geovaneAlunoDao.atualizar(aluno);
    }

    public GeovaneAluno buscarPorId (long id) {
        var geovaneAlunoDao = new GeovaneAlunoDao();

        return(GeovaneAluno) geovaneAlunoDao.buscarPorId(id);
    }

    public List<GeovaneAluno> listarAlunos() {
        List<GeovaneAluno> alunos = new ArrayList<>();
        var alunoDao = new GeovaneAlunoDao();
        alunoDao.listar().forEach(o -> alunos.add((GeovaneAluno) o));
        return alunos;
    }

    public boolean remover(Long ra) {
        var dao = new GeovaneAlunoDao();
        return dao.deletar(ra);
    }
}
