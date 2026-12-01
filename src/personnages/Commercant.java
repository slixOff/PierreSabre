package personnages;

public class Commercant extends Humain{

	public Commercant(String nom, int argent) {
		super(nom, "thé", argent);
	}
	
	public int seFaireExtorquer() {
		int argentExtorque = super.argent;
		super.argent=0;
		super.parler("J'ai tout perdu! Le monde est trop injuste...");
		return argentExtorque;
	}
	
	public void recevoir(int argent) {
		super.argent = super.argent + argent;
	}
}
