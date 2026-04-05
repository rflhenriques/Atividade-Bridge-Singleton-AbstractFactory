import locadora.ConfiguracaoLocadora;
import locadora.VeiculoFactory;
import locadora.FrotaEconomicaFactory;
import locadora.FrotaLuxoFactory;
import locadora.Veiculo;

public class Main {
    public static void main(String[] args) {
        ConfiguracaoLocadora config = ConfiguracaoLocadora.getInstance();
        config.setNomeLocadora("Super Locadora Integrada");
        config.setTaxaSeguroGlobal(0.15f);

        System.out.println("Bem-vindo à " + config.getNomeLocadora());
        System.out.println("-------------------------------------------------");

        VeiculoFactory fabricaEconomica = FrotaEconomicaFactory.getInstance();

        Veiculo meuCarroPopular = fabricaEconomica.criarCarro(100.0f);
        Veiculo minhaMotoPopular = fabricaEconomica.criarMoto(50.0f);

        System.out.println("Diária Carro Econômico: R$ " + meuCarroPopular.calcularDiaria());
        System.out.println("Diária Moto Econômica: R$ " + minhaMotoPopular.calcularDiaria());

        System.out.println("-------------------------------------------------");

        VeiculoFactory fabricaLuxo = FrotaLuxoFactory.getInstance();

        Veiculo meuCarroLuxo = fabricaLuxo.criarCarro(100.0f);
        Veiculo minhaMotoLuxo = fabricaLuxo.criarMoto(50.0f);

        System.out.println("Diária Carro Luxo: R$ " + meuCarroLuxo.calcularDiaria());
        System.out.println("Diária Moto Luxo: R$ " + minhaMotoLuxo.calcularDiaria());
    }
}
