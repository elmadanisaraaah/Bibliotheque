public class Livre {
    //Attributs
    private String titre;
    private String auteur;
    private String isbn;
    private String genre;
    private boolean disponible;
    private int anneePublication;
    //Constructeur
    public Livre(String titre, String auteur, String isbn, String genre, int anneePublication){
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.genre = genre;
        this.disponible = true;
        this.anneePublication = anneePublication;
    }
    //getters
    public String getTitre(){return titre;}
    public String getAuteur(){return auteur;}
    public String getIsbn(){return isbn;}
    public String getGenre(){return genre;}
    public boolean isDisponible(){return disponible;}
    public int getAnneePublication(){return anneePublication;}
    //setters
    public void setTitre(String titre){this.titre = titre;}
    public void setAuteur(String auteur){this.auteur = auteur;}
    public void setIsbn(String isbn){this.isbn = isbn;}
    public void setGenre(String genre){this.genre = genre;}
    public void setDisponible(Boolean disponible){this.disponible = disponible;}
    public void setAnneePublicaton(int anneePublication){this.anneePublication = anneePublication;}
    // toString()
    public String toString(){
        return "Livre:" + this.titre + this.auteur + this.isbn + this.genre + "Disponible:" + (disponible ? "True": "False") + this.anneePublication;
    }
    //emprunter()
    public void emprunter(){
        if(disponible){
            disponible = false;
            System.out.println("Le livre est emprunter avec success! ");
        }else{
            System.out.println("Le livre est deja emprunter! ");
        }
    }
    //retourner()
    public void retourner(){
        if(!disponible){
            disponible = true;
            System.out.println("Le livre a retourner avec success! ");
        }else{
            System.out.println("Le livre est deja disponible! ");
        }
    }
}
