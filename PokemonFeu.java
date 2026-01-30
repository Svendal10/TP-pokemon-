public class PokemonFeu extends Pokemon {
    public PokemonFeu(String nom, int hp, int atk) {
        // Appelle le constructeur de la classe parente 
        super(nom, hp, atk);
    }

    @Override
    public void attaquer(Pokemon p) {
        double multiplicateur = 1.0;

        
        if (p instanceof PokemonPlante) {
            multiplicateur = 2.0; // Le Feu est fort contre la Plante
        } else if (p instanceof PokemonEau || p instanceof PokemonFeu) {
            multiplicateur = 0.5; // Le Feu est faible contre l'Eau et le Feu
        }

        // Calcul des dégâts finaux 
        int degats = (int) (this.atk * multiplicateur);
        p.recevoirDegats(degats);
        
        System.out.println(this.nom + " (Feu) attaque " + p.nom + " ! Efficacité: x" + multiplicateur + " -> Dégâts: " + degats);
    }
}
