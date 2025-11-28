package sistemapedagio;

import java.util.ArrayList;
import java.util.Random;

public class PostoDeControle {
	public static void main(String[] args) {

		ArrayList<Veiculo> veiculoList = new ArrayList<>();
		
		
		for (int i = 0; i < 10; i++) {
			
			try {
				
			String modelo = gerarTipoVeiculo();
			String placa = gerarPlaca();
			int velocidade = gerarVelocidade();
			int numeroEixo = gerarEixos();

			if (modelo.equals("Policia") || modelo.equals("Ambulancia") || modelo.equals("Bombeiro")) {

				Veiculo v = new Viatura(placa, modelo, velocidade);
				veiculoList.add(v);
			}
			if (modelo.equals("Caminhao")) {
				Veiculo v = new Caminhao(placa, modelo, velocidade, numeroEixo);
				veiculoList.add(v);
			}
			if (modelo.equals("Carro")) {
				Veiculo v = new Carro(placa, modelo, velocidade);
				veiculoList.add(v);

			}
			}catch(VelocidadeExcedidaException e) {
				System.out.println("ERRO: " + e.getMessage());
			}
		}
		

		for (Veiculo v : veiculoList) {
			
			v.exibirInformacoes();
			
			if (v instanceof Caminhao) {
		        Caminhao c = (Caminhao) v;
		        System.out.println("Número de eixos: " + c.getNumeroEixo());
		    }
			
			if (v instanceof Pagavel) {
				
		        Pagavel p = (Pagavel) v;
		        
		        System.out.println("Paga pedágio: R$" + p.calcularTarifa());
		    } else {
		        System.out.println("Não paga pedágio");
		    }
		}
	}

	public static String gerarPlaca() {

		Random p = new Random();

		String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String numeros = "0123456789";

		StringBuilder placa = new StringBuilder();

		// PRIMEIRAS 3 LETRAS
		for (int i = 0; i < 3; i++) {
			placa.append(letras.charAt(p.nextInt(letras.length())));
		}
		// NUMERO
		placa.append(numeros.charAt(p.nextInt(numeros.length())));
		// LETRA
		placa.append(letras.charAt(p.nextInt(letras.length())));
		// 2 NUMEROS FINAIS
		for (int i = 0; i < 2; i++) {
			placa.append(numeros.charAt(p.nextInt(numeros.length())));
		}

		return placa.toString();
	}

	public static String gerarTipoVeiculo() {
		String[] tipos = { "Carro", "Caminhao", "Policia", "Bombeiro", "Ambulancia" };

		Random t = new Random();

		int indice = t.nextInt(tipos.length);

		return tipos[indice];
	}

	public static int gerarEixos() {
		Random r = new Random();

		return r.nextInt(8) + 2;
	}

	public static int gerarVelocidade() {

		Random v = new Random();

		return v.nextInt(91) + 30;
	}

}