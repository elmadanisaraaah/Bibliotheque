public class Etudiant extends Utilisateur{
    //Attributs
    private String niveauEtude; // "Licence", "Master", "Doctorat"
    //construvteur
    public Etudiant(String nom, String prenom, String numeroId , String niveauEtude ){
        super(nom,prenom,numeroId);
        this.niveauEtude = niveauEtude;
    }
    // getter
    public String getNiveauEtude(){return niveauEtude;}
    //setter
    public void setNiveauEtude(String niveauEtude){this.niveauEtude = niveauEtude;}
    //Calling methodes abstract
    @Override
    public Boolean peutemprunter(){
        return nombreEmprunts < 3;
    }

    @Override 
    public int getLimitEmprunt(){
        return 3;
    }
    // toString()
    public String toString(){
        return super.toString() + this.niveauEtude ;
    }
}