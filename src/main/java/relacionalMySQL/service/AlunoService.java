package relacionalMySQL.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import relacionalMySQL.entity.Aluno;
import relacionalMySQL.repository.AlunoRepository;

@Service
public class AlunoService {
	final private AlunoRepository alunoRepository;

	public AlunoService(AlunoRepository alunoRepository) {
		this.alunoRepository = alunoRepository;
	}

	public List<Aluno> buscarTodosAluno() {
		return alunoRepository.findAll();
	}

	public Aluno buscarAlunoPorId(Long id) {
		Optional<Aluno> turma = alunoRepository.findById(id);
		return turma.orElse(null);
	}

	public Aluno salvarAluno(Aluno atAluno) {
		return alunoRepository.save(atAluno);
	}

	public Aluno alterarAluno(Long id, Aluno alterarA) {
		Optional<Aluno> existeAluno = alunoRepository.findById(id);
		if (existeAluno.isPresent()) {
			Aluno aluno = existeAluno.get();
			BeanUtils.copyProperties(alterarA, aluno, "id");
			return alunoRepository.save(aluno);
		}
		return null;
	}

	public Boolean apagarAluno(Long id) {
		Optional<Aluno> exeAluno = alunoRepository.findById(id);
		if (exeAluno.isPresent()) {
			alunoRepository.deleteById(id);
			return true;
		}
		return false;
	}
}