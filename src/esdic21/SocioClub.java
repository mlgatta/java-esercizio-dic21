package esdic21;

import java.util.Scanner;

public class SocioClub implements Certificato {
	private String nome;
	private String cognome;
	private int annoCertificato;
	private String medico;
	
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
	
	public void setAnnoCertificato(int annoCertificato) {
		// regola: accetta solo certificati non più vecchi di due anni
		boolean ancora = false;
		
		do {
			if (annoCertificato >= 2024 && annoCertificato <= 2026) {
				this.annoCertificato = annoCertificato;
				ancora = false;
			} else {
				System.out.println("Il certificato medico non deve essere più vecchio di due anni.");
				System.out.print("Inserisci l'anno del certificato: ");
				annoCertificato = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getAnnoCertificato() {
		return annoCertificato;
	}
	
	// ------------------------------------------------------------
	
	public void setMedico(String medico) {
		// regola: almeno 2 caratteri anche per il cognome del medico
		boolean ancora = true;
		
		do {
			if (medico.length() >= 2) {
				this.medico = medico;
				ancora = false;
			} else {
				System.out.println("I cognomi devono essere di almeno 2 caratteri.");
				System.out.print("Inserisci il cognome del medico: ");
				medico = inputTesti.nextLine();
			}
		} while (ancora);
	}
	
	public String getMedico() {
		return medico;
	}
}
