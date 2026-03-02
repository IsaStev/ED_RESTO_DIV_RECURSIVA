package controller;
//RECEBER DIVIDENDO E DIVISOR (INTEIROS) E EXIBIR O RESTO DA DIVISÃO ATRAVES DE SUBTRAÇÕES.
public class RestoController {

	public RestoController () {
		super();
	}
	
	public int DivisaoResto (int dividendo, int divisor) {
		
		//CONDIÇÃO DE PARADA
		if(dividendo < divisor) {
			return dividendo;
		} else {
			dividendo = (dividendo - divisor);
			return DivisaoResto (dividendo, divisor);
			//return DivisaoResto(dividendo - divisor, divisor);
		}
	}
}