package Vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Controller.RetourController;

import java.awt.*;
import java.text.SimpleDateFormat;
import Model.ParcModel;
import Model.ClientModel;
import Model.LocationModel;
import Model.RetourModel;

public class RetourVue extends JFrame {
    public JTable retourTable;
    public JButton addButton;
    public JButton modifyButton;
    public JButton deleteButton;
    public JButton searchButton;
    public JButton allButton;

    public RetourVue(ParcModel parc) {
        setTitle("Gestion des Retours");
        setSize(800, 600);
       

        // Créer un panneau principal
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Tableau pour afficher les retours
        String[] columnNames = { "ID Retour", "Date Retour", "Kilométrage effectué", "Client", "Immatricule Scooter", "Date Début", "Date Fin", "Montant Total" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        // Remplir le tableau avec les données des retours
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        for (ClientModel client : parc.roleClient) { // Parcourir les clients
            for (LocationModel location : client.roleLocation) { // Parcourir les locations du client
                RetourModel retour = location.retour; // Récupérer le retour associé à la location
                if (retour != null) { 
                    Object[] rowData = {
                        retour.idRetour,
                        dateFormat.format(retour.dateR),
                        retour.kilometrage_ajouter,
                        client.nom + " " + client.prenom,
                        location.scooter.numero_identification,
                        dateFormat.format(location.dateDebut),
                        dateFormat.format(location.dateFin),
                        location.calculerMontant()
                    };
                    tableModel.addRow(rowData);
                }
            }
        }

        retourTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(retourTable);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Panneau pour les boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addButton = new JButton("Ajouter");
        modifyButton = new JButton("Modifier");
        deleteButton = new JButton("Supprimer");
        searchButton = new JButton("Rechercher");
        allButton = new JButton("Afficher tous");

        buttonPanel.add(addButton);
        buttonPanel.add(modifyButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(allButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Ajouter le panneau principal à la fenêtre
        getContentPane().add(mainPanel);

        setVisible(true);
        
        RetourController controller = new RetourController(this, parc); 
        addButton.addActionListener(controller);
        modifyButton.addActionListener(controller);
        deleteButton.addActionListener(controller);
        searchButton.addActionListener(controller);
        allButton.addActionListener(controller);

    }


}