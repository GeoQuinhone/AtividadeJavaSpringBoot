package geovane_quinhone.demo.repository;

import geovane_quinhone.demo.model.GeovaneProfessor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeovaneProfessorRepository extends JpaRepository<GeovaneProfessor, Long> {
}
