package histoire;

import personnages.Commercant;
import personnages.Humain;

public class HistoireTP4 {
	public void main() {
		Humain Prof = new Humain("Prof","Kombucha",54);
		Prof.direBonjour();
		Prof.parler("J'ai " + Prof.getArgent() + " sous en poche. Je vais pouvoir m'offrir un boisson à 12 sous");
		Prof.acheter("Kombucha", 2);
		Prof.boire();
		Prof.parler("J'ai "+Prof.getArgent()+" sous en poche. Je vais pouvoir m'acheter un jeu à 2 sous");
		Prof.acheter("jeu", 2);
		Prof.parler("Je n'ai plus que "+Prof.getArgent()+" sous en poche. Je ne peux meme pas m'offrir un kimono à 50 sous.");
		
		Commercant Marco = new Commercant ("Marco",20);
		Marco.direBonjour();
		Marco.seFaireExtorquer();
		Marco.recevoir(15);
		Marco.parler(Marco.getArgent() +" sous! Je te remercie généreux donnateur!");
		Marco.boire();
	}
}
