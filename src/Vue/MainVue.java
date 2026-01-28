package Vue;

import Model.ClientModel;
import Model.ParcModel;
import Model.ScooterModel;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class MainVue {
public static void main(String[] args) {
	   ParcModel parc = new ParcModel("Parc1", "adresse1");
       AccueilVue v1 = new AccueilVue(parc);
        v1.show();
      //  v1.pack();
        
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date dateNaissance = null;
		try {
			dateNaissance = sdf.parse("29/04/2006");
		} catch (ParseException e) {
               // TODO Auto-generated catch block
            e.printStackTrace();
		}
     // Génération automatique de 30 clients et 30 scooters
     for (int i = 1; i <= 100; i++) {
         // Création du client
         ClientModel client = new ClientModel("nom"+i,"prenom"+i,dateNaissance,String.valueOf(i),"mail"+i,"AM", parc);
         parc.ajouterClient(client);

         // Création du scooter
         String id = "S" + i;
         boolean dispo = true;
         String modele = "Modèle" + (i % 5 + 1); // Modèle1 à Modèle5
         int kilometrage = 1000 + i * 10;
         int prixJ = (int) (20.0 + (i % 5)); // Prix de 20.0 à 24.0

         ScooterModel scooter = new ScooterModel(modele,dispo,id,kilometrage,prixJ,parc);
         
         
         parc.ajouterScooter(scooter);
     }

        
    }
}