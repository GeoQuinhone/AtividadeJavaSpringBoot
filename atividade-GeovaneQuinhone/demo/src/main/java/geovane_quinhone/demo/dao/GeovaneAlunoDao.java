package geovane_quinhone.demo.dao;

import geovane_quinhone.demo.model.GeovaneAluno;

import java.util.ArrayList;
import java.util.List;

public class GeovaneAlunoDao extends Dao implements DaoInterface {

    @Override
    public boolean salvar(Object entity) {
        try {
            var aluno = (GeovaneAluno) entity;

            String sqlInsert = "INSERT INTO aluno (nome, cpf, idade, endereco) VALUES (?,?,?,?)";

            var ps = getConnection().prepareStatement(sqlInsert);
            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getCpf());
            ps.setInt(3, aluno.getIdade());
            ps.setString(4, aluno.getEndereco());
            ps.execute();

            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean atualizar(Object entity) {
        try {
            var aluno = (GeovaneAluno) entity;

            String sqlUpdate = "UPDATE aluno SET nome=?, cpf=?, idade=?, endereco=? WHERE ra=?";

            var ps = getConnection().prepareStatement(sqlUpdate);
            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getCpf());
            ps.setInt(3, aluno.getIdade());
            ps.setString(4, aluno.getEndereco());
            ps.setLong(5, aluno.getRa());
            ps.execute();

            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public List<Object> listar() {
        List<GeovaneAluno> alunos = new ArrayList<>();

        try {
            var rs = getConnection()
                    .prepareStatement("SELECT * FROM aluno")
                    .executeQuery();

            while (rs.next()) {
                var aluno = new GeovaneAluno(
                        rs.getLong("ra"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getInt("idade"),
                        rs.getString("endereco")
                );
                alunos.add(aluno);
            }

            rs.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return new ArrayList<>(alunos);
    }

    @Override
    public Object buscarPorId(Long id) {
        var aluno = new GeovaneAluno();

        try {
            String sql = "SELECT * FROM aluno WHERE ra=?";
            var ps = getConnection().prepareStatement(sql);
            ps.setLong(1, id);

            var rs = ps.executeQuery();

            if (rs.next()) {
                aluno.setRa(rs.getLong("ra"));
                aluno.setNome(rs.getString("nome"));
                aluno.setCpf(rs.getString("cpf"));
                aluno.setIdade(rs.getInt("idade"));
                aluno.setEndereco(rs.getString("endereco"));
            }

            rs.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return aluno;
    }

    @Override
    public boolean deletar(Long id) {
        try {
            String sqlDelete = "DELETE FROM aluno WHERE ra=?";

            var ps = getConnection().prepareStatement(sqlDelete);
            ps.setLong(1, id);
            ps.execute();

            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}