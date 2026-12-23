package esdic21;

import java.util.ArrayList;
import java.util.Scanner;



public class Scuola {

	public static void main(String[] args) {
		Scanner inputTesti = new Scanner(System.in);
		Scanner inputNumeri = new Scanner(System.in);
		
		ArrayList<Studente> listaStudenti = new ArrayList<>();
		ArrayList<Docente> listaDocenti = new ArrayList<>();
		ArrayList<SocioClub> listaSoci = new ArrayList<>();
		
		int scelta;
		
		do {
			System.out.println("\n---- GESTIONE SCUOLA ----");
			System.out.println("\n1. Inserisci nuovo studente");
			System.out.println("2. Inserisci nuovo docente");
			System.out.println("3. Inserisci nuovo socio del club");
			System.out.println("4. Stampa lista degli studenti");
			System.out.println("5. Stampa lista dei docenti");
			System.out.println("6. Stampa lista dei soci del club");
			System.out.println("0. Esci");
			System.out.println("\nScelta: ");
			
			scelta = inputNumeri.nextInt();
			
			switch (scelta) {
				
				case 1:
					Studente nuovoStud = new Studente();
					
					System.out.print("Inserisci il nome dello studente (almeno 4 caratteri): ");
					nuovoStud.setNome(inputTesti.nextLine()); 
					
					System.out.print("Inserisci il cognome dello studente (almeno 2 caratteri): ");
					nuovoStud.setCognome(inputTesti.nextLine());
					
					System.out.print("Inserisci l'anno di nascita dello studente (devono avere tra 6 e 12 anni compresi): ");
					nuovoStud.setAnnoNascita(inputNumeri.nextInt());
					
					
					if (nuovoStud.getAnnoNascita() < 2014 || nuovoStud.getAnnoNascita() > 2020) {
						break;
					} else {
						System.out.print("Inserisci la classe dello studente (da 1 a 5): ");
						nuovoStud.setClasse(inputNumeri.nextInt());
						
						System.out.print("Inserisci la sezione dello studente (A, B, C, D): ");
						nuovoStud.setSezione(inputTesti.nextLine().toUpperCase().charAt(0));
						
						System.out.print("Inserisci l'anno di rilascio del certificato medico (non più vecchio di due anni): ");
						nuovoStud.setAnnoCertificato(inputNumeri.nextInt());
						
						System.out.print("Inserisci il cognome del medico che ha rilasciato il certicato (almeno 2 caratteri): ");
						nuovoStud.setMedico(inputTesti.nextLine());
						
						nuovoStud.setMatricola();
						listaStudenti.add(nuovoStud);
						System.out.println("\nStudente inserito correttamente.");
					}
					break;
				case 2:
					Docente nuovoDoc = new Docente();
					
					System.out.print("Inserisci il nome del docente (almeno 4 caratteri): ");
					nuovoDoc.setNome(inputTesti.nextLine()); 
					
					System.out.print("Inserisci il cognome del docente (almeno 2 caratteri): ");
					nuovoDoc.setCognome(inputTesti.nextLine());
					
					System.out.print("Inserisci l'anno di nascita del docente (devono avere tra 30 e 60 anni compresi): ");
					nuovoDoc.setAnnoNascita(inputNumeri.nextInt());
					
					if (nuovoDoc.getAnnoNascita() < 1966 || nuovoDoc.getAnnoNascita() > 1996) {
						break;
					} else {
						System.out.print("Inserisci la materia del docente (1 = italiano, 2 = matematica, 3 = inglese, 4 = storia, 5 = geografia,\n 6 = scienze, 7 = musica, 8 = arte, 9 = educazione fisica, 10 = religione): ");
						nuovoDoc.setMateria(inputNumeri.nextInt());
						
						
						listaDocenti.add(nuovoDoc);
						System.out.println("\nDocente inserito correttamente.");
					}
					break;
					
				case 3:
					SocioClub nuovoSocio = new SocioClub();
					
					System.out.print("Inserisci il nome del socio (almeno 4 caratteri): ");
					nuovoSocio.setNome(inputTesti.nextLine()); 
					
					System.out.print("Inserisci il cognome del socio (almeno 2 caratteri): ");
					nuovoSocio.setCognome(inputTesti.nextLine());
					
					System.out.print("Inserisci l'anno di rilascio del certificato medico (non più vecchio di due anni): ");
					nuovoSocio.setAnnoCertificato(inputNumeri.nextInt());
					
					System.out.print("Inserisci il cognome del medico che ha rilasciato il certicato (almeno 2 caratteri): ");
					nuovoSocio.setMedico(inputTesti.nextLine());
					
					listaSoci.add(nuovoSocio);
					System.out.println("\nSocio inserito correttamente.");
					break;
					
				case 4:
					stampaElencoStudenti(listaStudenti);
					break;
					
				case 5:
					stampaElencoDocenti(listaDocenti);
					break;
					
				case 6:
					stampaElencoSoci(listaSoci);
					break;
					
				case 0:
					System.out.println("\nChiusura programma...");
					break;
					
				default:
					System.out.println("\nScelta non valida.");
						
			}
			
		} while (scelta != 0);
		
		inputTesti.close();
		inputNumeri.close();
		System.exit(0);

	}
	
	private static void stampaElencoStudenti(ArrayList<Studente> lista) {
		System.out.println("\n---- ELENCO STUDENTI ----");
		for (int i = 0; i < lista.size(); i++) {
			Studente mioStudente = lista.get(i);
			System.out.println("\nMatricola: " + mioStudente.getMatricola());
			System.out.println("Nome: " + mioStudente.getNome());
			System.out.println("Cognome: " + mioStudente.getCognome());
			System.out.println("Anno di nascita: " + mioStudente.getAnnoNascita());
			System.out.println("Classe: " + mioStudente.getClasse() + mioStudente.getSezione());
			System.out.println("Anno del certificato medico: " + mioStudente.getAnnoCertificato());
			System.out.println("Medico del certificato medico: " + mioStudente.getMedico());
		}
	}
	
	private static void stampaElencoDocenti(ArrayList<Docente> lista) {
		System.out.println("\n---- ELENCO DOCENTI ----");
		for (int i = 0; i < lista.size(); i++) {
			Docente mioDocente = lista.get(i);
			System.out.println("\nNome: " + mioDocente.getNome());
			System.out.println("Cognome: " + mioDocente.getCognome());
			System.out.println("Anno di nascita: " + mioDocente.getAnnoNascita());
			System.out.println("Materia: " + mioDocente.getMateria());
		}
	}
	
	private static void stampaElencoSoci(ArrayList<SocioClub> lista) {
		System.out.println("\n---- ELENCO SOCI ----");
		for (int i = 0; i < lista.size(); i++) {
			SocioClub mioSocio = lista.get(i);
			System.out.println("\nNome: " + mioSocio.getNome());
			System.out.println("Cognome: " + mioSocio.getCognome());
			System.out.println("Anno del certificato medico: " + mioSocio.getAnnoCertificato());
			System.out.println("Medico del certificato medico: " + mioSocio.getMedico());
		}
		
	}
	

}
