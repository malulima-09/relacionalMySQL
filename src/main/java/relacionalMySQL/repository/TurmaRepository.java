package relacionalMySQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import relacionalMySQL.entity.Turma;

public interface TurmaRepository extends JpaRepository<Turma, Long> {

}
