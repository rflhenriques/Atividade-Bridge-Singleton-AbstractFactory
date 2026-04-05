package test.locadora;

import locadora.Veiculo;
import locadora.VeiculoFactory;
import locadora.FrotaEconomicaFactory;
import locadora.FrotaLuxoFactory;
import locadora.ConfiguracaoLocadora;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MotoTest {

    @BeforeEach
    void setUp() {
        ConfiguracaoLocadora.getInstance().setTaxaSeguroGlobal(0.10f);
    }

    @Test
    void deveRetornarDiariaMotoEconomica() {
        // Usa a fábrica econômica
        VeiculoFactory fabrica = FrotaEconomicaFactory.getInstance();
        Veiculo moto = fabrica.criarMoto(50.0f);

        assertEquals(52.5f, moto.calcularDiaria(), 0.01f);
    }

    @Test
    void deveRetornarDiariaMotoLuxo() {
        // Usa a fábrica de luxo
        VeiculoFactory fabrica = FrotaLuxoFactory.getInstance();
        Veiculo moto = fabrica.criarMoto(50.0f);

        assertEquals(78.75f, moto.calcularDiaria(), 0.01f);
    }
}
