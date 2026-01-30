public class PokemonEau extends Pokemon {
    public PokemonEau(String nom, int hp, int atk) {
        super(nom, hp, atk);
    }

    @Override
    public void attaquer(Pokemon p) {
        double multiplicateur = 1.0;

        if (p instanceof PokemonFeu) {
            multiplicateur = 2.0; // L'Eau est forte contre le Feu
        } else if (p instanceof PokemonEau || p instanceof PokemonPlante) {
            multiplicateur = 0.5; // L'Eau est faible contre l'Eau et la Plante
        }

        int degats = (int) (this.atk * multiplicateur);
        p.recevoirDegats(degats);
        
        System.out.println(this.nom + " (Eau) attaque " + p.nom + " ! Efficacité: x" + multiplicateur + " -> Dégâts: " + degats);
    }
}
