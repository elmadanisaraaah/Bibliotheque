public class TestBibliotheque {
            public static void creerDonneesTest(Bibliotheque biblio) {
                Catalogue catalogue = new Catalogue();
            // Utiliser des boucles pour créer plusieurs objets
            for (int i = 1; i <= 5; i++) {
                Livre livre = new Livre(
                    "Titre" + i,              
                    "Auteur" + i,             
                    "ISBN-" + i,              
                    "Genre" + i,              
                    2000 + i                  
                );
                catalogue.AjouterLivre(livre);
            }

            // Créer et ajouter 3 étudiants
            for (int i = 1; i <= 3; i++) {
                Utilisateur etudiant = new Etudiant(
                    "NomE" + i,               
                    "PrenomE" + i,            
                    "E" + i,                  
                    "Licence"                 
                );
                biblio.inscrireUtilisateur(etudiant);
            }

            // Créer et ajouter 2 professeurs
            for (int i = 1; i <= 2; i++) {
                Utilisateur professeur = new Professeur(
                    "NomP" + i,              
                    "PrenomP" + i,            
                    "P" + i,                  
                    "Informatique"            
                );
                biblio.inscrireUtilisateur(professeur);
            }

            System.out.println("Données de test créées avec succès !");
        }
    public static void main(String[] args){
        //instnace de bibliotheque
        Bibliotheque biblio = new Bibliotheque();
        //creer livres 
        Livre livre1 = new Livre("Les Misérables", "Victor Hugo", "ISBN-111", "Roman", 1862);
        Livre livre2 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", "ISBN-222", "Conte", 1943);
        Livre livre3 = new Livre("Dune", "Frank Herbert", "ISBN-333", "Science-fiction", 1965);
        Livre livre4 = new Livre("Pride and Prejudice", "Jane Austen", "ISBN-444", "Romance", 1813);
        Livre livre5 = new Livre("The Hobbit", "J.R.R. Tolkien", "ISBN-555", "Fantasy", 1937);
        //ajouter les livre
        Catalogue catalogue = new Catalogue();
        catalogue.AjouterLivre(livre1);
        catalogue.AjouterLivre(livre2);
        catalogue.AjouterLivre(livre3);
        catalogue.AjouterLivre(livre4);
        catalogue.AjouterLivre(livre5);
        //t inscrire des utilisateurs
        Utilisateur E1 = new Etudiant("sara", "ELmadani", "1122", "Licence");
        Utilisateur E2 = new Etudiant("Wissal", "ELmadani", "1133", "Master");
        Utilisateur E3 = new Etudiant("Nouhaila", "ELmadani", "3333", "Doctorat");
        Utilisateur P1 = new Professeur("BOUKHAL", "hassan", "1111", "Physics");
        Utilisateur P2 = new Professeur("BENNANI", "Hajar", "2222", "Math");    
        //tester les emprunts
        biblio.effectuerEmprunt("ISBN-111", "Les Misérables");
        biblio.effectuerEmprunt("ISBN-555", "Pride and Prejudice");
        //tester les recherche.
        System.out.println(catalogue.recherche("Dune"));
        System.out.println(catalogue.recherche("Le Petit Prince","Antoine de Saint-Exupéry"));
        System.out.println(catalogue.recherche(1965));
        //afficher statiques
        catalogue.statistiquesParGenre();
        biblio.afficherStatistiquesEmprunets();
        //tester limit
        biblio.effectuerEmprunt("1122", "Les Misérables");
        biblio.effectuerEmprunt("1122", "The Hobbit");
        biblio.effectuerEmprunt("1122", "Pride and Prejudice");

        creerDonneesTest(biblio);

    }
}
