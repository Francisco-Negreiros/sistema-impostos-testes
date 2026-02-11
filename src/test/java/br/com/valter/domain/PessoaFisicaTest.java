package br.com.valter.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import domain.PessoaFisica;

public class PessoaFisicaTest {
	
	@Nested
	class QuandoRendaForAlta {

	    private PessoaFisica pf;

	    @BeforeEach
	    void setUp() {
	        pf = new PessoaFisica("Alex", 50000.0, 2000.0);
	    }

	    @Test
	    void deveCalcularImpostoQuandoHouverGastosDeSaude() {
	        double imposto = pf.calcularImposto();
	        assertEquals(11500.0, imposto, 0.01);
	    }
	}
	
	@Nested
	class QuandoRendaForBaixa {

	    private PessoaFisica pf;

	    @BeforeEach
	    void setUp() {
	        pf = new PessoaFisica("Maria", 18000.0, 0.0);
	    }

	    @Test
	    void deveCalcularImpostoSemGastosDeSaude() {
	        double imposto = pf.calcularImposto();
	        assertEquals(2700.0, imposto, 0.01);
	    }
	}
	
	@Nested
	class QuandoGastosDeSaudeForemMuitoAltos {

	    private PessoaFisica pf;

	    @BeforeEach
	    void setUp() {
	        pf = new PessoaFisica("Carlos", 20000.0, 20000.0);
	    }

	    @Test
	    void impostoNaoDeveSerNegativo() {
	        double imposto = pf.calcularImposto();
	        assertEquals(0.0, imposto, 0.01);
	    }
	}
	
	@Nested
	class ValidacoesDeEntrada {
		@Test
	    void naoDevePermitirRendaNegativa() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new PessoaFisica("Alex", -1000.0, 200.0);
	        });
	    }

	    @Test
	    void naoDevePermitirGastosDeSaudeNegativos() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new PessoaFisica("Alex", 30000.0, -500.0);
	        });
	    }

	    @Test
	    void deveLancarExcecaoComMensagemQuandoNomeForInvalido() {
	        IllegalArgumentException exception = assertThrows(
	            IllegalArgumentException.class,
	            () -> new PessoaFisica(
	                "   ",
	                50000.00,
	                2000.00
	            )
	        );

	        assertEquals("Nome inválido", exception.getMessage());
	    }
	}
}
