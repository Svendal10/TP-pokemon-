public class PokemonPlante extends Pokemon {
    public PokemonPlante(String nom, int hp, int atk) {
        super(nom, hp, atk);
    }

    @Override
    public void attaquer(Pokemon p) {
        double multiplicateur = 1.0;

        if (p instanceof PokemonEau) {
            multiplicateur = 2.0; // La Plante est forte contre l'Eau
        } else if (p instanceof PokemonFeu || p instanceof PokemonPlante) {
            multiplicateur = 0.5; // La Plante est faible contre le Feu et la Plante
        }

        int degats = (int) (this.atk * multiplicateur);
        p.recevoirDegats(degats);
        
        System.out.println(this.nom + " (Plante) attaque " + p.nom + " ! Efficacité: x" + multiplicateur + " -> Dégâts: " + degats);
    }
}
