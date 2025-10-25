public class Catalogue {
    //Attribut
    private Livre[] livres;
    private int nombreLivres;
    private static final int TAILLE_MAX = 100;
    //Constructeur
    public Catalogue(){
        this.nombreLivres = 0;
        this.livres = new Livre[TAILLE_MAX];
    }
    //AjouterLivre
    public boolean AjouterLivre(Livre livre){
        if(nombreLivres >= TAILLE_MAX){
            return false;
        }
        livres[nombreLivres++] = livre;
        return true;
    }
    //Recherche Titre
    public Livre recherche(String titre){
        for(int i = 0 ; i < nombreLivres ; i++){
            if(livres[i].getTitre().equalsIgnoreCase(titre)){
                return livres[i];
            }
        }
        return null;
    }
    //Recherche Titre,Auteur
    public Livre recherche(String titre, String auteur){
        for(int i = 0 ; i < nombreLivres ; i++){
            if(livres[i].getTitre().equalsIgnoreCase(titre) && livres[i].getAuteur().equalsIgnoreCase(auteur)){
                return livres[i];
            }
        }
        return null;
    }
    //Recherche AnneePublication
    public Livre[] recherche(int anneePublication){
        int count = 0;
        for(int i = 0 ; i < nombreLivres ; i++){
            if(livres[i].getAnneePublication() == anneePublication){
                count++;
            }
        }
        Livre[] Results = new Livre[count];
        int index = 0;
        for(int i = 0 ; i < nombreLivres ; i++){
            if(livres[i].getAnneePublication() == anneePublication){
                Results[index] = livres[i];
            }
        }
        return Results;  
    }
    //afficherlivresdisponibles()
    public void afficherlivresdisponibles(){
        for(Livre livre : livres){
            if(livre.isDisponible() && livre != null){
                System.out.println(livre);
            }
        }
    }
    //statistiquesParGenre()
    public void statistiquesParGenre(){
        int nbrRomance = 0;
        int nbrDrama = 0;
        int nbrComique = 0;
        int nbrhorror = 0;

        for(int i = 0 ; i < nombreLivres ; i++){
            String genre = livres[i].getGenre();
            if(genre.equalsIgnoreCase("Romance")){
                nbrRomance++;
            }else if (genre.equalsIgnoreCase("Drama")){
                nbrDrama++;
            }else if(genre.equalsIgnoreCase("Comique")){
                nbrComique++;
            }else if(genre.equalsIgnoreCase("Horror")){
                nbrhorror++;
            }
        }
        System.out.println("Romance: " + nbrRomance);
        System.out.println("Drama: "  + nbrDrama);
        System.out.println("Comique: " + nbrComique);
        System.out.println("Horro: " + nbrhorror);
    }

}
