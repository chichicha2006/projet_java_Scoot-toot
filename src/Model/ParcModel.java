package Model;


import java.util.*;


public class ParcModel {
    
    
     public String nom;
     public String adresse;



//    Vector<PenaliteModel> rolePenalite = new Vector<PenaliteModel>();
    public Vector<ScooterModel> roleScooter = new Vector<ScooterModel>();
    public Vector<ClientModel> roleClient= new Vector<ClientModel>();



    public ParcModel(String n, String a) {
       
        nom = n;
        adresse = a;
    }


    public void ajouterScooter(ScooterModel s) {
        roleScooter.add(s);
    }
    public  void ajouterClient(ClientModel c) {
        roleClient.add(c);
    }

    
    //methodes dont on aura besoin
    
    public Vector<ScooterModel> getScootersDispo() {		//locationController
        Vector<ScooterModel> scootersDisponibles = new Vector<>();
        for (ScooterModel scooter : roleScooter) {
            if (scooter.disponible) {
                scootersDisponibles.add(scooter);
            }
        }
        return scootersDisponibles;
    }
    public ScooterModel rechercherScooterId(String id) {		//locationController
        if (id != null) {
            for (ScooterModel scooter : roleScooter) {
                if (scooter.numero_identification.equals(id)) {
                    return scooter;
                }
            }
        }
        return null;
    }


    public ClientModel rechercherClientId(String id) {
        if (id != null) {
            for (ClientModel client : roleClient) {
                if (client.id_client.equals(id)) {
                    return client;
                }
            }
        }
        return null;
    }
    //-----------------------------------------------------------------------------------------------------------------------------------
    public void supprimerClient(ClientModel c) {
        if (c != null) {
            if (roleClient.contains(c)) {
                // Créer une copie pour éviter ConcurrentModificationException
                Vector<LocationModel> locationsCopy = new Vector<>(c.roleLocation);
                for (LocationModel loc : locationsCopy) {
                    c.supprimerLocation(loc);
                }
                roleClient.remove(c); // Supprimer le client du parc
            } else {
                System.out.println("Le client n'existe pas dans le parc.");
            }
        }
    }
    public void supprimerScooter(ScooterModel s) {
        if (s != null) {
            if (roleScooter.contains(s)) {
                // Créer une copie pour éviter ConcurrentModificationException
                Vector<LocationModel> locationsCopy = new Vector<>(s.roleLocation);
                for (LocationModel loc : locationsCopy) {
                    s.supprimerLocation(loc);
                }
                roleScooter.remove(s); // Supprimer le scooter du parc
            } else {
                System.out.println("Le scooter n'existe pas dans le parc.");
            }
        }
    }
    
}