public class Pokemon {
    // Attributs 'protected' pour qu'ils soient accessibles dans les classes enfants
    protected String nom;
    protected int hp;
    protected int atk;

    // Constructeur pour initialiser un nouveau Pokemon
    public Pokemon(String nom, int hp, int atk) {
        this.nom = nom;
        this.hp = hp;
        this.atk = atk;
    }

    // Méthode pour vérifier si le Pokemon est KO
    public boolean isDead() {
        return this.hp <= 0;
    }

    // Méthode de base pour attaquer (sera personnalisée par les types)
    public void attaquer(Pokemon p) {
        int degats = this.atk;
        p.recevoirDegats(degats);
        System.out.println(this.nom + " attaque " + p.nom + " et inflige " + degats + " dégâts.");
    }

    // Méthode pour déduire les points de vie sans descendre en dessous de 0
    public void recevoirDegats(int degats) {
        this.hp -= degats;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    // Redéfinition pour afficher proprement les infos du Pokemon
    @Override
    public String toString() {
        return this.nom + " [HP: " + this.hp + ", ATK: " + this.atk + "]";
    }
}
