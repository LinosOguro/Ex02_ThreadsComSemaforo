package controller;

import java.util.concurrent.Semaphore;

public class ThreadPrato extends Thread {
	
	private int idPrato;
	private static int ordemPronto;
	private static int ordemEntrega;
	private Semaphore semaforo;
	
	public ThreadPrato(int idPrato, Semaphore semaforo) {
		this.idPrato = idPrato;
		this.semaforo = semaforo;
	}
	
	public void run() {
		cozinhaPrato();
		
		try {
			semaforo.acquire();
			entregaPrato();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			semaforo.release();
		}
	}

	private void cozinhaPrato() {
		String nome;
		double tempoTotal;
		
		if (idPrato % 2 == 0) {
			nome = "Lasanha à Bolonhesa";
			tempoTotal = 600 + (Math.random() * 600);			
		} else {
			nome = "Sopa de Cebola";
			tempoTotal = 500 + (Math.random() * 300);			
		}
		System.out.println("Prato #" + idPrato + "(" + nome + ") iniciou o cozimento.");
		int tempo = 100;
		
		int etapas = (int)(tempoTotal / 100);
		for (int i = 1; i <= etapas; i++) {
			try {
				sleep(tempo);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			int percentual = (i * 100) / etapas;
			System.out.println("Prato #" + idPrato + " >>> " + percentual + "%");
		}
		
		ordemPronto++;
		System.out.println("Prato #" + idPrato + " ficou pronto! Foi o " + ordemPronto + "° a terminar.");
	}
	

	private void entregaPrato() {
		String nomePrato;
		int tempo = 500;
		if (idPrato % 2 == 0) {
		    nomePrato = "Lasanha à Bolonhesa";
		} else {
		    nomePrato = "Sopa de Cebola";
		}
		
		System.out.println(">>> Entregando " + nomePrato + " (Prato #" + idPrato + ")...");
		try {
			sleep(tempo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ordemEntrega++;
		System.out.println(">>> " + nomePrato + ("Prato #" + idPrato + ") entregue! Foi o " + ordemEntrega + "° entregue."));
	}
}
