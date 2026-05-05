package geovane_quinhone.demo.dao;

import java.util.List;

public interface DaoInterface {

    boolean salvar(Object entity);

    Object buscarPorId(Long id);

    List<Object> listar();

    boolean atualizar(Object entity);

    boolean deletar(Long id);
}
