package Model;
import java.util.*;

public class RetourModel {

    public int idRetour;
    public int kilometrage_ajouter;
    public Date dateR;
    public LocationModel location;


    public RetourModel(int id, int km, Date dR, LocationModel l) {
        if (l == null) {
            System.out.println("La location ne peut pas être nulle.");
        }
        if (dR == null) {
            System.out.println("La date de retour ne peut pas être nulle.");
        }
        if (km < 0) {
            System.out.println("Le kilométrage ajouté ne peut pas être négatif.");
        }
        if (dR.before(l.dateDebut) ) {
            System.out.println("La date de retour est fausse.");
        }
        idRetour = id;
        kilometrage_ajouter = km;
        dateR = dR;
        location = l;
      }

    public void setIdRetour(int id) {
        idRetour = id;
    }
    public void setKilometrage_ajouter(int km) {
        if (km < 0) {
            System.out.println("Le kilométrage ajouté ne peut pas être négatif.");
        }
        kilometrage_ajouter = km;
    }

    public void setDateR(Date dR) {
        if (dR == null) {
            System.out.println("La date de retour ne peut pas être nulle.");
        }
        if (dR.before(location.dateDebut) || dR.before(location.dateFin)) {
            System.out.println("La date de retour est fausse.");
        }
        dateR = dR;
    }

    public void setLocation(LocationModel l) {
        if (l == null) {
            System.out.println("La location ne peut pas être nulle.");
        }
        location = l;
    }

    public String toString() {
        return "Retour N°" + idRetour + " \n " +
                "Date Retour : " + dateR + '\n' +
                " kilometrage Effectué :" + kilometrage_ajouter +'\n'+
                " Client :" + location.client.nom +'\n'+
                " Scooter :" + location.scooter.numero_identification ;
    }
}