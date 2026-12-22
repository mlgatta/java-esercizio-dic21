package esdic21;

import java.util.Scanner;

public abstract class Persona {
	private String nome;
	private String cognome;
	protected int annoNascita;
	
	Scanner inputTesti = new Scanner(System.in);
	Scanner inputNumeri = new Scanner(System.in);
	
	
	// incapsulamento
	
	public void setNome(String nome) {
		// regola: almeno 4 caratteri
		boolean ancora = true;
		
		do {
			if (nome.length() >= 4) {
				this.nome = nome;
				ancora = false;
			} else {
				System.out.println("I nomi devono essere di almeno 4 caratteri.");
				System.out.print("Inserisci il nome: ");
				nome = inputTesti.nextLine();
			}
		} while (ancora);
	}
	
	public String getNome() {
		return nome;
	}
	
	// ------------------------------------------------------------
	
	public void setCognome(String cognome) {
		// regola: almeno 2 caratteri
		boolean ancora = true;
		
		do {
			if (cognome.length() >= 2) {
				this.cognome = cognome;
				ancora = false;
			} else {
				System.out.println("I cognomi devono essere di almeno 2 caratteri.");
				System.out.print("Inserisci il cognome: ");
				cognome = inputTesti.nextLine();
			}
		} while (ancora);
	}
	
	public String getCognome() {
		return cognome;
	}
	
	// ------------------------------------------------------------
	
	public abstract void setAnnoNascita(int annoNascita);
	
	public abstract int getAnnoNascita();
}


