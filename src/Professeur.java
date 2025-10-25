public class Professeur extends Utilisateur{
    //Attribut
    private String departement;
    private boolean estTitulaire;
    //constructeur
    public Professeur(String nom, String prenom, String numeroId , String departement){
        super(nom, prenom , numeroId);
        this.departement = departement;
        this.estTitulaire = true;
    }
    //getters
    public String getDepartement(){return departement;}
    public boolean isTitulaire(){return estTitulaire;}
    //setter
    public void setDeparetement(String departement){this.departement = departement;}
    public void setEstTitulaire(Boolean estTitulaire){this.estTitulaire = estTitulaire;}
    //Calling les methdoe abstract
    @Override
    public Boolean peutemprunter(){
        int limit = (estTitulaire ? 5 : 10);
        return nombreEmprunts < limit;
    }
    @Override
    public int getLimitEmprunt(){
        return estTitulaire ? 5 : 10;
    }
    
}
