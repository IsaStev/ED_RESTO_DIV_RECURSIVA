package view;
//RECEBER DIVIDENDO E DIVISOR (INTEIROS) E EXIBIR O RESTO DA DIVISÃO ATRAVES DE SUBTRAÇÕES.
import controller.RestoController;
public class RestoView {
	
	public static void main (String [] args) {
		
		RestoController restoController = new RestoController();
		
		int dividendo = 13;
		int divisor = 3;
		int resto = restoController.DivisaoResto(dividendo, divisor);
		
		System.out.println("O resto da divisão é: " + resto);
	}
}