package locadora;

public interface VeiculoFactory {
    Carro criarCarro(float diariaBase);
    Moto criarMoto(float diariaBase);
}
