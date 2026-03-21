package br.com.uniesp.gestao.service;

import br.com.uniesp.gestao.model.Aluno;
import br.com.uniesp.gestao.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest 
class AlunoServiceTest {

    @Autowired 
    private AlunoService service;

    @Autowired 
    private AlunoRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void deveCadastrarAlunoComSucesso() {
        Aluno aluno = new Aluno("João", "12345678901");
        
        Aluno salvo = service.cadastrar(aluno); 

        assertNotNull(salvo.getId());
        assertEquals("João", salvo.getNome());
        assertEquals(1, service.listarAlunos().size());
    }

    @Test
    void deveDeletarTodosOsAlunos() {
        service.cadastrar(new Aluno("Maria", "10987654321"));
        
        service.deletarTudo(); 

        assertEquals(0, service.listarAlunos().size());
    }
}