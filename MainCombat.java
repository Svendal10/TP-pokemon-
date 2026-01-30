public class MainCombat {
    public static void main(String[] args) {
        // Création des objets 
        PokemonFeu salameche = new PokemonFeu("Salameche", 100, 20);
        PokemonEau carapuce = new PokemonEau("Carapuce", 100, 20);

        System.out.println("--- PRÉSENTATION DES COMBATTANTS ---");
        System.out.println(salameche.toString());
        System.out.println(carapuce.toString());
        System.out.println("------------------------------------\n");

        // Boucle de combat : continue tant que personne n'est mort
        while (!salameche.isDead() && !carapuce.isDead()) {
            
            // Tour du premier Pokemon
            salameche.attaquer(carapuce);
            System.out.println("Points de vie restants de Carapuce : " + carapuce.hp);

            // On vérifie si le combat doit s'arrêter immédiatement
            if (carapuce.isDead()) {
                System.out.println("Carapuce est KO !");
                break; // Sort de la boucle
            }

            System.out.println(); 

            // Tour du deuxième Pokemon
            carapuce.attaquer(salameche);
            System.out.println("Points de vie restants de Salameche : " + salameche.hp);

            if (salameche.isDead()) {
                System.out.println("Salameche est KO !");
                break;
            }
            
            System.out.println("---------- Fin du tour ----------");
        }

        // Résultat final
        System.out.println("\n--- LE COMBAT EST TERMINÉ ---");
        if (salameche.isDead()) {
            System.out.println("VAINQUEUR : Carapuce !");
        } else {
            System.out.println("VAINQUEUR : Salameche !");
        }
    }
}
