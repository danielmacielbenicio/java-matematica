package matematicaProjeto;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int lucro;
		int receita;
		
		System.out.println("DIGITE A QUANTIDADE DE OBJETOS À SER VENDIDA: // VALOR: PELÚCIA - R$18 | CROCHÊ - R$32");
		
		int quant = sc.nextInt();
		double a =-1;
		double b;
		double c;
		double pontoMax;
		double lucroMax;
		Produto pelucia = new Produto();
		pelucia.setCusto(18);
		
		Produto croche= new Produto();
		croche.setCusto(32);
		System.out.println("DIGITE A OPÇÃO DESEJADA -- PELÚCIA [1] || CROCHÊ [2]");
		int opcoes = sc.nextInt();

	
		if (opcoes >= 3) {
			
			System.out.println("vaise fode");
			
		} else {
			switch (opcoes) {
			case 1:
				b = quant + pelucia.getCusto();
				c = -quant *pelucia.getCusto();
				
				//Ponto de máximo (Preço ótimo)
				pontoMax = -b / (2 * a);
				
				//Lucro máximo
				lucroMax = a * Math.pow(pontoMax, 2) + b* pontoMax + c;
				
				//Saída formatada
				System.out.println("Preço de venda para obter lucro máximo: R$ " +pontoMax);
				System.out.println("O lucro máximo é de R$: " + lucroMax);
				receita = (quant - pelucia.getCusto())*pelucia.getCusto();
				lucro = (receita - pelucia.getCusto());
				System.out.println("O seu lucro foi de : " + lucro); 
				break;
			
			
		case 2:
			b = quant + croche.getCusto();
			c = -quant * croche.getCusto();
			
			//Ponto de máximo (Preço ótimo)
			pontoMax = -b / (2 * a);
			
			//Lucro máximo
			lucroMax = a * Math.pow(pontoMax, 2) + b* pontoMax + c;
			
			//Saída formatada
			System.out.println("Preço de venda para obter lucro máximo: R$ " +pontoMax);
			System.out.println("O lucro máximo é de R$: " + lucroMax);
			receita = (quant - croche.getCusto())*croche.getCusto();
			lucro = (receita - croche.getCusto());
			System.out.println("O seu lucro foi de : " + lucro); 
			break;
			}
		}
		
	}

}
