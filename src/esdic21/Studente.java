package esdic21;

public class Studente extends Persona implements Certificato {
	private int classe;
	private char sezione;
	private String matricola;
	private int contatoreMatricola;
	private int annoCertificato;
	private String medico;
	
	// incapsulamento
	
	public void setClasse(int classe) {
		// regola: la classe può essere dalla 1° alla 5°
		boolean ancora = true;
		
		do {
			if (classe >= 1 && classe <= 5) {
				this.classe = classe;
				ancora = false;
			} else {
				System.out.println("Le classi di una scuola primaria vanno da 1 a 5.");
				System.out.print("Inserisci la classe: ");
				classe = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getClasse() {
		return classe;
	}
	
	// ------------------------------------------------------------
	
	public void setSezione(char sezione) {
		// regola: le sezioni possibili sono A, B, C, D
		
		boolean ancora = true;
		
		do {
			switch (sezione) {
				case 'A':
				case 'B':
				case 'C':
				case 'D':
					this.sezione = sezione;
					ancora = false;
					break;
				default:
					System.out.println("Sono ammessi soltanto le sezioni A, B, C, D.");
					System.out.print("Inserisci la sezione: ");
					sezione = inputTesti.nextLine().toUpperCase().charAt(0);
			}
		} while (ancora);
	}
	
	public char getSezione() {
		return sezione;
	}
	
	// ------------------------------------------------------------
	
	public void setAnnoNascita(int annoNascita) {
		// regola: gli anni degli studenti sono compresi tra 6 e 12 (considerando i ripetenti)
		
		boolean ancora = true;
		
		do {
			if (annoNascita >= 2014 && annoNascita <= 2020) {
				this.annoNascita = annoNascita;
				ancora = false;
			} else {
				System.out.println("Gli studenti devono avere tra 6 e 12 anni compresi.");
				System.out.print("Inserisci l'anno di nascita: ");
				annoNascita = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getAnnoNascita() {
		return annoNascita;
	}
	
	// ------------------------------------------------------------
	
	public void setMatricola() {
		// regola: matricola univoca di 6 caratteri, composta dalle ultime due cifre dell'anno di nascita, da un numero progressivo di tre cifre e dalla sezione frequentata
		
		contatoreMatricola++;

		int cifreAnno = getAnnoNascita() % 100;
	
		String cifreAnnoOk;
		if (cifreAnno < 10) {
			cifreAnnoOk = "0" + cifreAnno;
		} else {
			cifreAnnoOk = "" + cifreAnno;
		}

		String progressivo;
		if (contatoreMatricola < 10) {
			progressivo = "00" + contatoreMatricola;
		} else if (contatoreMatricola < 100) {
			progressivo = "0" + contatoreMatricola;
		} else {
			progressivo = "" + contatoreMatricola;
		}

		this.matricola = cifreAnnoOk + progressivo + getSezione();
	}
	
	public String getMatricola() {
		return matricola;
	}
	
	// ------------------------------------------------------------
	
	public void setAnnoCertificato(int annoCertificato) {
		// regola: accetta solo certificati non più vecchi di due anni
		boolean ancora = true;
			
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
