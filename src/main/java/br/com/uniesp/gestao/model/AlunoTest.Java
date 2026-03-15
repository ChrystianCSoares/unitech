package br.com.uniesp.gestao.model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AlunoTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void naoDeveAceitarCpfComMenosDe11Digitos() {
        Aluno aluno = new Aluno("Chrystian", "123456789"); // Apenas 9 dígitos
        var violacoes = validator.validate(aluno);
        assertFalse(violacoes.isEmpty(), "Deveria haver erro de validação para CPF curto");
    }

    @Test
    void deveAceitarCpfCom11Digitos() {
        Aluno aluno = new Aluno("Chrystian", "12345678901"); // 11 dígitos
        var violacoes = validator.validate(aluno);
        assertTrue(violacoes.isEmpty(), "Não deveria haver erros para um CPF válido");
    }

    @Test
    void naoDeveAceitarNomeVazio() {
        Aluno aluno = new Aluno("", "12345678901");
        var violacoes = validator.validate(aluno);
        assertFalse(violacoes.isEmpty(), "Deveria haver erro de validação para nome vazio");
    }
}