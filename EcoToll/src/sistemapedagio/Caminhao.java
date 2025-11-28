package sistemapedagio;

public class Caminhao extends Veiculo implements Pagavel {
	
	private int numeroEixo;
	
	Caminhao(String placa, String modelo, int velocidade, int numeroEixo) throws VelocidadeExcedidaException {
		super(placa, modelo, velocidade);
		this.numeroEixo = numeroEixo;
	}
	
	public int getNumeroEixo() {
		return numeroEixo;
	}

	@Override
	public double calcularTarifa() {
		return 7 * numeroEixo;
	}

}
