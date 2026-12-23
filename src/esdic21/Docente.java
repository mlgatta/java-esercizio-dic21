package esdic21;

public class Docente extends Persona {
	private String materia;
	
	// incapsulamento
	
	public void setMateria(int indice) {
		// regola: 1 = italiano, 2 = matematica, 3 = inglese, 4 = storia, 5 = geografia,\n 6 = scienze, 7 = musica, 8 = arte, 9 = educazione fisica, 10 = religione
		boolean ancora = true;
		
		do {
			switch (indice) {
				case 1:
					this.materia = "Italiano";
					ancora = false;
					break;
				case 2:
					this.materia = "Matematica";
					ancora = false;
					break;
				case 3:
					this.materia = "Inglese";
					ancora = false;
					break;
				case 4:
					this.materia = "Storia";
					ancora = false;
					break;
				case 5:
					this.materia = "Geografia";
					ancora = false;
					break;
				case 6:
					this.materia = "Scienze";
					ancora = false;
					break;
				case 7:
					this.materia = "Musica";
					ancora = false;
					break;
				case 8:
					this.materia = "Arte";
					ancora = false;
					break;
				case 9:
					this.materia = "Educazione fisica";
					ancora = false;
					break;
				case 10:
					this.materia = "Religione";
					ancora = false;
					break;
				default:
					System.out.println("Sono ammessi soltanto numeri relativi alle materie elencate.");
					System.out.print("Inserisci il numero relativo alla materia: ");
					indice = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public String getMateria() {
		return materia;
	}
	
	// ------------------------------------------------------------
	
	public void setAnnoNascita(int annoNascita) {
		// regola: i docenti devono avere tra i 30 e i 60 anni
			if (annoNascita >= 1966 && annoNascita <= 1996) {
				this.annoNascita = annoNascita;
			} else {
				System.out.println("Gli insegnanti devono avere tra 30 e 60 anni compresi.");
			}
	}
	
	public int getAnnoNascita() {
		return annoNascita;
	}
}
