package sistemapedagio;

public class Viatura extends Veiculo{

	Viatura(String placa, String modelo, int velocidade) throws VelocidadeExcedidaException {
		super(placa, modelo, velocidade);
	}
}
