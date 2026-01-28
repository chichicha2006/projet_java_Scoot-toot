package Vue;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Controller.ParcController;
//import Controller.menuController;
import Model.ClientModel;
import Model.ParcModel;
import Model.ScooterModel;

import java.awt.*;
import java.util.Vector;

public class ParcVue extends JFrame {
	 ParcModel parc;

    public ParcVue(ParcModel parc) {
        setTitle("Parc Scooter");
        setSize(700,700);

        

        
//--------------------------------------------------------------------------------------------------

//--------------------------------------------------------------------------------------------------        
        JPanel grandePage = new JPanel();
        grandePage.setLayout(new CardLayout());
        
        //mettre les 2 client et scooter
        JPanel page = new JPanel();
        page.setLayout(new GridLayout(1, 2));
        
        //ajouter client ---------------------------------------------------------
        JPanel clientP = new JPanel(new GridLayout(15, 1));
        
        JLabel l1 = new JLabel("information client");
        JLabel nomT = new JLabel("NOM");
        JTextField nom = new JTextField("");
        JLabel prenomT = new JLabel("PRENOM");
        JTextField prenom = new JTextField("");
        JLabel dateT = new JLabel("DATE DE NAISSANCE");
        JTextField date = new JTextField("");
        JLabel idT = new JLabel("ID DU CLIENT");
        JTextField id = new JTextField("");
        JLabel mailT = new JLabel("ADRESSE MAIL");
        JTextField mail = new JTextField("");
        JLabel permisT = new JLabel("TYPE DE PERMIS");
        String[] items = {"sélectionner un type de permis","AM", "A1", "A2", "A", "B", "sans permis"};
        JComboBox<String> permis = new JComboBox<>(items);
        permis.setMaximumRowCount(7);

        JButton ajoutC = new JButton("ajouter client");
      

        clientP.add(l1);
        clientP.add(nomT);
        clientP.add(nom);
        clientP.add(prenomT);
        clientP.add(prenom);
        clientP.add(dateT);
        clientP.add(date);
        clientP.add(idT);
        clientP.add(id);
        clientP.add(mailT);
        clientP.add(mail);
        clientP.add(permisT);
        clientP.add(permis); 
        clientP.add(ajoutC);
        

        
        JButton afficherClients = new JButton("Afficher les clients");//-------------
        clientP.add(afficherClients);
        
        
        //ajouter scooter -----------------------------------------------------
        JPanel scooterP = new JPanel(new GridLayout(15, 1));
        
        JLabel l2 = new JLabel("ajouter un scooter");
        JLabel modeleT = new JLabel("MODELE DE SCOOTER CHOISI");
        JTextField modele = new JTextField("");
        JLabel idST = new JLabel ("ID DU SCOOTER"); 
        JTextField idS = new JTextField("");
        JLabel kiloT = new JLabel ("KILOMETRAGE DU SCOOTER");
        JTextField kilo = new JTextField("");
        JLabel prixLabel = new JLabel("Prix/Jour");
        JTextField prixField = new JTextField("000");
        JLabel dispoLabel = new JLabel("Disponibilité");
        JCheckBox dispoCheckBox = new JCheckBox("Disponible");
        JButton ajoutS = new JButton("ajouter scooter");
        JLabel v1 = new JLabel("");
        JLabel v2 = new JLabel("");
        
        
        scooterP.add(l2);
        scooterP.add(modeleT);
        scooterP.add(modele);
        scooterP.add(idST);
        scooterP.add(idS);
        scooterP.add(kiloT);
        scooterP.add(kilo);
        scooterP.add(prixLabel); 
        scooterP.add(prixField);
        scooterP.add(dispoLabel);
        scooterP.add(dispoCheckBox); 
        scooterP.add(v1); // espace
        scooterP.add(v2); // espace
        scooterP.add(ajoutS);
        
        JButton afficherScooters = new JButton("Afficher les scooters");//---------
        scooterP.add(afficherScooters);



        //les 2
        page.add(clientP);
        page.add(scooterP);
        
        grandePage.add(page);
        setContentPane(grandePage);
        
        //--------------------------------------------------------------------------------------------------------------------------
        JPanel page2 = new JPanel ();
        //ici je suis cencé afficher les clients mais sayé chui bloquée 
        JLabel labelClients = new JLabel("hola");
        page2.add(labelClients);
        
        grandePage.add(page2);
     

       
        

        
        //relier controler a vue---------------------------------------------------------------------------------------------------
        ParcController controller = new ParcController(parc,nom, prenom, date, id, mail, permis,modele,idS,kilo,prixField,dispoCheckBox, page,page2);
        ajoutC.addActionListener(controller);
        ajoutS.addActionListener(controller);
        afficherClients.addActionListener(controller);
        afficherScooters.addActionListener(controller);
        
      //-----------------------------------------------------------------------------------------
        

        
       
    }
}