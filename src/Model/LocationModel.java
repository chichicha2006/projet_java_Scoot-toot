package Model;


import java.text.SimpleDateFormat;
import java.util.*;


public class LocationModel {
 
    public Date dateDebut;
    public Date dateFin;
    public ScooterModel scooter;
    public RetourModel retour;
    public ClientModel client;



  

    
    
    public LocationModel(Date dDebut, Date dFin, ScooterModel s, ClientModel c) {
        dateDebut = dDebut;
        dateFin = dFin;
        scooter = s;
        client = c;
        scooter.ajouterLocation(this);
        client.ajouterLocation(this);
        scooter.setDisponible(false);
    }
    //methodes dont on aura besoin
    
    public double calculerPenalite() {	//locationVue
        if (retour == null){
            return 0;
        }
        if (retour.dateR.after(dateFin)) {
            long diff = retour.dateR.getTime() - dateFin.getTime();
            long diffDays = diff / (24 * 60 * 60 * 1000);
            return (diffDays * scooter.prixJ* 1.4); // penalité de 40%
        }
        return 0;
    }
    public double calculerMontant() {	//locationVue
        long diff = dateFin.getTime() - dateDebut.getTime();
        long diffDays = diff / (24 * 60 * 60 * 1000);
        return diffDays * scooter.prixJ+ calculerPenalite(); // Montant total
    }
    
    public void setRetour(RetourModel r) {
        retour = r;
        scooter.setDisponible(true);
        scooter.kilometrage += retour.kilometrage_ajouter;
        
    }

 public void supprimerRetour() {
     if (retour != null) {
         retour = null;
         scooter.setDisponible(false);
     } else {
         System.out.println("Aucun retour à supprimer.");
     }
 }
 
 public String toString() {	//pour pas que ça affiche l'adresse memoire 
     SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    return 
            "Client :" + client.nom +" "+ client.prenom+ '\n' +
            " Scooter :" + scooter.numero_identification +'\n'+
            " Date debut  :" + dateFormat.format(dateDebut) +'\n'+
            " Date fin :" + dateFormat.format(dateFin) +'\n'+
            " Retour :" + (retour != null ? "Deja retourné" : "Aucun retour") +'\n';
}

    
  
}