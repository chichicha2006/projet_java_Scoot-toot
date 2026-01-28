package Vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Controller.LocationController;

import java.awt.*;
import java.text.SimpleDateFormat;

import Model.ParcModel;
import Model.ClientModel;
import Model.LocationModel;

public class LocationVue extends JFrame {

    public JTable locationTable;
    private JButton addButton;
    private JButton modifyButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton allButton;

    public LocationVue(ParcModel parc) {
        setTitle("Gestion des Locations");
        setSize(800, 600);


        //panneau principal
        JPanel mainPanel = new JPanel(new BorderLayout());

        //tableau pour afficher les locations
        String[] columnNames = { "Client","ID Client", "Immatriculation Scooter", "Date Début", "Date Fin", "Prix Total", "Statut" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        // Remplir le tableau avec les données des locations
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        for (ClientModel client : parc.roleClient) {
            for (LocationModel location : client.roleLocation) {
                Object[] rowData = {
                    client.nom + " " + client.prenom,
                    client.id_client,
                    location.scooter.numero_identification,
                    dateFormat.format(location.dateDebut), 
                    dateFormat.format(location.dateFin),  
                    location.calculerMontant(),
                    location.retour==null ? "En cours" : "Retourné"
                };
                tableModel.addRow(rowData);
            }
        }

        locationTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(locationTable);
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
        
        //lier au controller 
        LocationController controller = new LocationController(this, parc);
        addButton.addActionListener(controller);
        modifyButton.addActionListener(controller);
        deleteButton.addActionListener(controller);
        searchButton.addActionListener(controller);
        allButton.addActionListener(controller);

        // Ajouter le panneau principal à la fenêtre
        getContentPane().add(mainPanel);

        setVisible(true);
    }



}