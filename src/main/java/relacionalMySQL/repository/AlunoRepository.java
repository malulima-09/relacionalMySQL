package relacionalMySQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import relacionalMySQL.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
