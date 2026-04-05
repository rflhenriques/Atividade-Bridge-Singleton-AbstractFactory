package locadora;

public class FrotaLuxoFactory implements VeiculoFactory {

    private static FrotaLuxoFactory instance = new FrotaLuxoFactory();

    private FrotaLuxoFactory() {}

    public static FrotaLuxoFactory getInstance() {
        return instance;
    }

    @Override
    public Carro criarCarro(float diariaBase) {
        Carro carro = new Carro(diariaBase);
        carro.setCategoria(Luxo.getInstance());
        return carro;
    }

    @Override
    public Moto criarMoto(float diariaBase) {
        Moto moto = new Moto(diariaBase);
        moto.setCategoria(Luxo.getInstance());
        return moto;
    }
}
