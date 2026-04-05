package locadora;

public class FrotaEconomicaFactory implements VeiculoFactory {

    private static FrotaEconomicaFactory instance = new FrotaEconomicaFactory();

    private FrotaEconomicaFactory() {}

    public static FrotaEconomicaFactory getInstance() {
        return instance;
    }

    @Override
    public Carro criarCarro(float diariaBase) {
        Carro carro = new Carro(diariaBase);
        carro.setCategoria(Economico.getInstance());
        return carro;
    }

    @Override
    public Moto criarMoto(float diariaBase) {
        Moto moto = new Moto(diariaBase);
        moto.setCategoria(Economico.getInstance());
        return moto;
    }
}
