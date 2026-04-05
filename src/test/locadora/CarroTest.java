package test.locadora;

import locadora.Veiculo;
import locadora.VeiculoFactory;
import locadora.FrotaEconomicaFactory;
import locadora.FrotaLuxoFactory;
import locadora.ConfiguracaoLocadora;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarroTest {

    @BeforeEach
    void setUp() {
        ConfiguracaoLocadora.getInstance().setTaxaSeguroGlobal(0.10f);
    }

    @Test
    void deveRetornarDiariaCarroEconomico() {
        VeiculoFactory fabrica = FrotaEconomicaFactory.getInstance();
        Veiculo carro = fabrica.criarCarro(100.0f);

        assertEquals(110.0f, carro.calcularDiaria(), 0.01f);
    }

    @Test
    void deveRetornarDiariaCarroLuxo() {
        VeiculoFactory fabrica = FrotaLuxoFactory.getInstance();
        Veiculo carro = fabrica.criarCarro(100.0f);

        assertEquals(165.0f, carro.calcularDiaria(), 0.01f);
    }

    @Test
    void deveRetornarDiariaCarroLuxoComTaxaGlobalAlterada() {
        ConfiguracaoLocadora.getInstance().setTaxaSeguroGlobal(0.20f);

        VeiculoFactory fabrica = FrotaLuxoFactory.getInstance();
        Veiculo carro = fabrica.criarCarro(100.0f);

        assertEquals(180.0f, carro.calcularDiaria(), 0.01f);
    }
}
