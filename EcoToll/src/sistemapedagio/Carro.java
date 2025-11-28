package sistemapedagio;

public class Carro extends Veiculo implements Pagavel{
	
	Carro(String placa, String modelo, int velocidade) throws VelocidadeExcedidaException {
		super(placa, modelo, velocidade);
	}

	@Override
	public double calcularTarifa() {
		return 7;
	}

}
