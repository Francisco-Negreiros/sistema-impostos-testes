package br.com.valter.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import domain.PessoaJuridica;

public class PessoaJuridicaTest {

    @Nested
    class QuandoNumeroDeFuncionariosForMaiorQue10 {

        private PessoaJuridica pj;

        @BeforeEach
        void setUp() {
            pj = new PessoaJuridica("Empresa X", 400000.00, 25);
        }

        @Test
        void deveCalcularImpostoComAliquotaReduzida() {
            double imposto = pj.calcularImposto();
            assertEquals(56000.00, imposto, 0.01);
        }
    }

    @Nested
    class QuandoNumeroDeFuncionariosForAte10 {

        @Test
        void deveCalcularImpostoComCincoFuncionarios() {
            PessoaJuridica pj = new PessoaJuridica(
                "Empresa Pequena",
                200000.00,
                5
            );

            double imposto = pj.calcularImposto();
            assertEquals(32000.00, imposto, 0.01);
        }

        @Test
        void deveCalcularImpostoComExatamenteDezFuncionarios() {
            PessoaJuridica pj = new PessoaJuridica(
                "Empresa X",
                350000.00,
                10
            );

            double imposto = pj.calcularImposto();
            assertEquals(56000.00, imposto, 0.01);
        }

        @Test
        void deveCalcularImpostoComZeroFuncionarios() {
            PessoaJuridica pj = new PessoaJuridica(
                "Empresa Zero",
                300000.00,
                0
            );

            double imposto = pj.calcularImposto();
            assertEquals(48000.00, imposto, 0.01);
        }
    }
}
