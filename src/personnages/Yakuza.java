package personnages;

public class Yakuza extends Humain{

	private String clan;
	private int reputation = 0;
	
	public Yakuza(String nom, String boissonFavorite, int argent) {
		super(nom, boissonFavorite, argent);
	}
	
	public void extorquer(Commercant victime) {
		super.parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		super.parler(victime + ", si tu tiens à la vie donne moi ta bourse !");
		super.argent += victime.seFaireExtorquer();
		reputation += 1;
		super.parler("");
	}
}
