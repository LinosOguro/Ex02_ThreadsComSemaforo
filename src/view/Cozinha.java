package view;

import java.util.concurrent.Semaphore;

import controller.ThreadPrato;

public class Cozinha {
	
	public static void main(String[] args) {
		
		int qtdPratos = 5;
		int permissoes = 1;
		Semaphore semaforo = new Semaphore(permissoes);
		for (int i = 1; i <= qtdPratos; i++) {
			Thread t = new ThreadPrato(i, semaforo);
			t.start();
		}
	}
}
