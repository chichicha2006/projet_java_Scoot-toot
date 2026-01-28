package Model;


import java.util.*;


public class ScooterModel {


   

    public String modele;
    public String numero_identification;
    public int kilometrage;
    public boolean disponible;
    public int prixJ;
    public ParcModel parc;


    public Vector<LocationModel> roleLocation = new Vector<LocationModel>();
    public void ajouterLocation(LocationModel l) {
        roleLocation.add(l);
    }

    public ScooterModel(String modeleScooter, boolean dispo,String idScooter, int km, int prix,ParcModel p) {
        modele = modeleScooter;
        numero_identification = idScooter;
        kilometrage = km;
        parc = p;
        disponible = dispo;
        prixJ = prix;
    }

   
    
   
    //methodes


    public void setDisponible(boolean d) {		//locationController
        disponible = d;
    }
    public void supprimerLocation(LocationModel l) {	//locationController
        if (l == null || !roleLocation.remove(l)) {
            System.out.println("La location n'existe pas dans le scooter.");
            return;
        }

        l.client.roleLocation.remove(l);
        this.setDisponible(true);
    }
    public String toString() {
        return "Scooter N°" + numero_identification + " | " +
                "modele :" + modele + " | " +
                "Prix/Jour :" + prixJ + " | " +
                " kilometrage :" + kilometrage +" | "+
                " disponible :" + (disponible ? "oui": "non") +" | ";
    }
    public void setPrixJ(int prix) {
        prixJ = prix;
    }
    public void setKilometrage(int km) {
        kilometrage = km;
    }

        
   

    
}
