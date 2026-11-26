package model;

public class Proprietaire {
    private int id;
    private String nom;
    private String prenom;
    private String adress;
    // CONSTRUCTEUR  //
    public  Proprietaire( int id,String nom,String prenom,String adress){
        this.id=id;
        this.nom=nom;
        this.prenom=prenom;
        this.adress=adress;
    }
    public  Proprietaire(String nom,String prenom,String adress){
        this.nom=nom;
        this.prenom=prenom;
        this.adress=adress;
    }
    public int getId(){
        return id;
    }
    public  String getNom(){
        return nom;
    }
    public String getPrenom(){
        return prenom;
    }
    public String getAdress(){
        return adress;
    }
    public void setAdress(String adress){
        this.adress=adress;
    }
    public String toString(){
        return prenom+" "+nom+" "+adress;
    }
}
