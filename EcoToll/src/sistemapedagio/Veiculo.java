package sistemapedagio;

public abstract class Veiculo {
	
	private String placa ; 
	private String modelo ; 
	private int velocidade;
	
	
	Veiculo(String placa, String modelo, int velocidade) throws VelocidadeExcedidaException{
		this.placa = placa;
		this.modelo = modelo;
		this.velocidade = velocidade;
		
		if(velocidade > 100) {
			throw new VelocidadeExcedidaException("Velocidade acima do permitido!!!");
		}
	}
	
	
	public String getPlaca() {
		return placa;
	}

	public String getModelo() {
		return modelo;
	}

	public int getVelocidade() {
		return velocidade;
	}


	void exibirInformacoes() {
		System.out.println("Placa: " + placa + " - Modelo: " + modelo + " - " + velocidade + "km/h");
	}
}
