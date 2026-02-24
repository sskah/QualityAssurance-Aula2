package TestesAppCalculadora;

import static org.junit.Assert.*;

import org.junit.Test;

import FontesAppCalculadora.CalculadoraAritmetica;

public class CalculadoraAritmeticaTeste {
	
	//Atributos de comparação de resultado
	private int resultadoReal;
	private int resultadoEsperado;
	
	//Testes de soma
	@Test
	public void testeSomar2com3() {
		resultadoEsperado = 5;
		CalculadoraAritmetica calcular = new CalculadoraAritmetica();
		
		resultadoReal = calcular.somar(2, 3);
		assertEquals(resultadoEsperado, resultadoReal);
	}
	
	@Test
	public void testeSomar3com3() {
		resultadoEsperado = 6;
		CalculadoraAritmetica calcular = new CalculadoraAritmetica();
		
		resultadoReal = calcular.somar(3, 3);
		assertEquals(resultadoEsperado, resultadoReal);
	}
	
	@Test
	public void testeSomar5com3() {
		resultadoEsperado = 8;
		CalculadoraAritmetica calcular = new CalculadoraAritmetica();
		
		resultadoReal = calcular.somar(5, 3);
		assertEquals(resultadoEsperado, resultadoReal);
	}
	
	

}
