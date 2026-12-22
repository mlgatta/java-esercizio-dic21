package esdic21;

public class Docente extends Persona {
	private String materia;
	
	// incapsulamento
	
	public void setMateria(String materia) {
		// regola: sono ammesse solo le materie di scuola primaria
		boolean ancora = true;
		
		do {
			switch (materia) {
				case "italiano", "matematica", "inglese", "storia", "geografia", "scienze", "musica", "arte", "educazione fisica", "religione":
					this.materia = materia;
					ancora = false;
					break;
				default:
					System.out.println("Sono ammesse solo le materie insegnate in una scuola primaria.");
					System.out.print("Inserisci la materia: ");
					materia = inputTesti.nextLine();
			}
		} while (ancora);
	}
	
	public String getMateria() {
		return materia;
	}
	
	// ------------------------------------------------------------
	
	public void setAnnoNascita(int annoNascita) {
		// regola: i docenti devono avere tra i 30 e i 60 anni
		boolean ancora = true;
		
		do {
			if (annoNascita >= 1966 && annoNascita <= 1996) {
				this.annoNascita = annoNascita;
				ancora = false;
			} else {
				System.out.println("Gli insegnanti devono avere tra 30 e 60 anni compresi.");
				System.out.print("Inserisci l'anno di nascita: ");
				annoNascita = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getAnnoNascita() {
		return annoNascita;
	}
}
