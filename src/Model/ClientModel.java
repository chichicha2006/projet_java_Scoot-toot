package Model;


import java.util.*;


public class ClientModel {

    public String nom;
    public String prenom;
    public Date dateDeNaissance;
    public String id_client;
    public String mail;
    public String permis;
    public ParcModel parc;

    ParcModel roleParcScooter;
    public Vector<LocationModel> roleLocation = new Vector<LocationModel>();

    
    public ClientModel(String n, String p, Date d, String id, String m, String per, ParcModel ps) {
        nom = n;
        prenom = p;
        dateDeNaissance = d;
        id_client = id;
        mail = m;
        permis = per;
        parc = ps;
    }
    
    public void ajouterLocation(LocationModel l) {
        roleLocation.add(l);
    }
    //methodes dont on aura besoin

    public String toString() {	//sinon dans jcombobox ça affiche l'adresse mémoire au lieu des clients 
        return "Client N°" + id_client + " | " +
                " nom :" + nom + " | " +
                " Prenom :" + prenom +" | "+
                " Date de naissance :" + dateDeNaissance +'|'+
                " Mail :" + mail +" | "+
                " Permis :" + permis +" | ";
    }
    //--------------------------------------------------------------------------------------------
    public void setMail(String m) {
        mail = m;
    }
    public void setPermis(String p) {
        permis = p;
    }
    public void supprimerLocation(LocationModel l) {
        if (l != null) {
            if (roleLocation.contains(l)) {
                l.scooter.supprimerLocation(l);
            } else {
                System.out.println("La location n'existe pas dans le client.");
            }
        }
    }


    
    
}