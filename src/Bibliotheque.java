public class Bibliotheque {
    //Attribut
    private Catalogue catalogue;
    private Utilisateur[] utilisateurs;
    private int nombreUtilisateurs;
    private static final int MAX_UTILISATEURS = 50;
    //constructeur
    public Bibliotheque(){
        this.catalogue = new Catalogue();
        this.utilisateurs = new Utilisateur[MAX_UTILISATEURS];
        this.nombreUtilisateurs = 0;
    }
    //inscrireUtilisateur()
    public boolean inscrireUtilisateur(Utilisateur utilisateur) {
        if(nombreUtilisateurs >= MAX_UTILISATEURS){
            System.out.println("the Bibliotheque est plein!");
            return false;
        }

        for(int i = 0 ; i < MAX_UTILISATEURS ; i++){
            if(utilisateurs[i].getnumeroId().equalsIgnoreCase(utilisateur.getnumeroId())){
                System.out.println("the utilisateur deja exist.");
                return false;
            }
        }
        utilisateurs[nombreUtilisateurs++] = utilisateur;
        return true;
    }
    //effectuerEmprunt()
    public boolean effectuerEmprunt(String numeroId, String titreLivre) {
        Utilisateur utilisateur = null;
        for(int i = 0 ; i < nombreUtilisateurs ; i++){
            if(utilisateurs[i].getnumeroId().equalsIgnoreCase(numeroId)){
                utilisateur = utilisateurs[i];
            }
        }
        if(utilisateur == null){
            System.out.println("Cette numeroId est non exist!");
            return false;
        }

        Livre livre = catalogue.recherche(titreLivre);
        if(livre == null){
            System.out.println("Livre avec se titre n\'exit pas ");
            return false;
        }

        utilisateur.emprunterLivre(livre);
        return true;
    }
    //afficherempruntspar type d'utilisateur
    public void afficherStatistiquesEmprunets(){
        int empruntEtudiant = 0;
        int empruntProf = 0;
        for(int i = 0 ; i < nombreUtilisateurs ; i++){
            Utilisateur user = utilisateurs[i] ;
            if(user instanceof Etudiant){
                empruntEtudiant += user.getNombreEmprunts();
            }else if(user instanceof Professeur){
                empruntProf += user.getNombreEmprunts();
            }
        }
        System.out.println("Etudiant: " + empruntEtudiant);
        System.out.println("Professeur: " + empruntProf);
    }
    public void afficherTousLesUtilisateurs() {
        for(int i = 0 ; i < nombreUtilisateurs ; i++){
            System.out.println(utilisateurs[i].toString());
        }
    }

}
