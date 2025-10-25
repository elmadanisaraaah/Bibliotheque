public abstract class Utilisateur{
    //Attribut
    protected String nom;
    protected String prenom;
    protected String numeroId;
    protected Livre[] livresEmpruntes;
    protected int nombreEmprunts;
    //constructeur
    public Utilisateur(String nom, String prenom, String numeroId){
        this.nom = nom;
        this.prenom = prenom;
        this.numeroId = numeroId;
        this.livresEmpruntes = new Livre[10];
        this.nombreEmprunts = 0;
    }
    //getter
    public String getNom(){return nom;}
    public String getPrenom(){return prenom;}
    public String getnumeroId(){return numeroId;}
    public int getNombreEmprunts(){return nombreEmprunts;}
    //Setters
    public void setNom(String nom){this.nom = nom;}
    public void setAuteur(String prenom){this.prenom = prenom;}
    public void setnumeroId(String numeroId){this.numeroId = numeroId;}
    //methodes abstrait
    public abstract Boolean peutemprunter();
    public abstract int getLimitEmprunt();
    //emprunterlivre()
    public boolean emprunterLivre(Livre livre){
        if(!peutemprunter()) {return false;}
        if(livre.isDisponible()){return false;}
        livre.emprunter();
        livresEmpruntes[nombreEmprunts++] = livre;
        return true;
    }
    //toString()
    public String toString(){
        return this.nom + this.prenom + "ID: " + this.numeroId;
    }
}