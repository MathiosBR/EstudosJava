package oo.composicao;

public class CarroTeste {
	public static void main(String[] args) {
		Carro c1 = new Carro();
		System.out.println(c1.estaLigado());
		
		if(c1.estaLigado() == false) {
			c1.ligar();
			System.out.println(c1.estaLigado());
			System.out.println(c1.motor.giros());
			
			c1.acelerar();
			c1.acelerar();
			c1.acelerar();
			c1.acelerar();
			
			System.out.println(c1.motor.giros());
			
			c1.frear();
			c1.frear();
			c1.frear();
			c1.frear();
			c1.frear();
			c1.frear();
			c1.frear(); // Mínimo de 600 rpm
			//Faltou encapsulamento c1.motor.fatorInjecao = -30;
			
			System.out.println(c1.motor.giros());

			//Relacao bidirecional por conta de chamadas internas de Motor em Carro e de Carro em Motor.
			System.out.println(c1.motor.carro.motor.carro.motor.giros());
		}
		else {
			c1.desligar();
		}
	}
}
