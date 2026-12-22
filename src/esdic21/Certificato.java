package esdic21;

public interface Certificato {
	
	// interfaccia per chi deve avere il certificato medico per la palestra
	
	
	// accetta solo certificati non piu' vecchi di due anni
	public void setAnnoCertificato(int annoCertificato);
	public int getAnnoCertificato();

	public void setMedico(String medico);
	public String getMedico();
}
