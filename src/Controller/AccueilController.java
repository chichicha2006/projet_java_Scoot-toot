package Controller;

import java.awt.event.*;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import Vue.LocationVue;
import Vue.ParcVue;
import Vue.RetourVue;
import Model.ClientModel;
import Model.LocationModel;
import Model.ParcModel;


public class AccueilController implements ActionListener {
	public ParcModel parcScooter;

    public AccueilController( ParcModel parc) {
        parcScooter = parc;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (((JButton)e.getSource()).getText().equals("Locations")) {
            LocationVue locationVue = new LocationVue(parcScooter);
            locationVue.setVisible(true);
        } else if (((JButton)e.getSource()).getText().equals("Retours")) {
            RetourVue retourVue = new RetourVue(parcScooter);
            retourVue.setVisible(true);
    
        } else if (((JButton)e.getSource()).getText().equals("Statistiques")) {
            afficherStatistiques();
            
        } else if (((JButton)e.getSource()).getText().equals("Saisie de Parc")) {
            ParcVue parcVue = new ParcVue(parcScooter);
            parcVue.setVisible(true);
        } else if (((JButton)e.getSource()).getText().equals("Quitter")) {
            System.exit(0);
        }
    }
    
    private void afficherStatistiques() {
        // Initialiser les compteurs
        int totalClients = parcScooter.roleClient.size();
        int totalScooters = parcScooter.roleScooter.size();
        int locationsEnCours = 0;
        int retoursEffectues = 0;

        // Parcourir les clients pour compter les locations en cours et les retours effectués
        for (ClientModel client : parcScooter.roleClient) {
            for (LocationModel location : client.roleLocation) {
                if (location.retour == null) {
                    locationsEnCours++; // Location sans retour
                } else {
                    retoursEffectues++; // Location avec retour
                }
            }
        }

        // Construire le message des statistiques
        String message = String.format(
            "Statistiques :\n" +
            "- Nombre total de clients : %d\n" +
            "- Nombre total de scooters : %d\n" +
            "- Locations en cours : %d\n" +
            "- Retours effectués : %d",
            totalClients, totalScooters, locationsEnCours, retoursEffectues
        );

        // Afficher les statistiques dans une boîte de dialogue
        JOptionPane.showMessageDialog(null, message, "Statistiques", JOptionPane.INFORMATION_MESSAGE);
    }
}
    