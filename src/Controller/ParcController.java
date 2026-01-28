package Controller;

import Model.ClientModel;
import Model.ParcModel;
import Model.ScooterModel;
import Vue.ClientVue;
import Vue.ScooterVue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.*;

public class ParcController implements ActionListener {

    ParcModel parcScooter;
    //client
    JTextField nom; 
    JTextField prenom;
    JTextField date;
    JTextField idT;
    JTextField mail;
    JComboBox<String> permis;
    //scooter
    JTextField modele; 
    JTextField ids; 
    JTextField kilo; 
    JTextField prixJour; 
    JCheckBox dispoCheckBox;
    //
    JPanel page;
    JPanel page2;
    
    
    
   

    public ParcController(ParcModel pS, JTextField n, JTextField pr, JTextField d, JTextField i, JTextField m, JComboBox<String> per,JTextField mod, 
    JTextField idss,JTextField k,JTextField prix,JCheckBox dis,JPanel p,JPanel p2) {
        parcScooter = pS;
        //client
        nom = n;
        prenom = pr;
        date = d;
        idT = i;
        mail = m;
        permis = per;
        //scooter
        modele = mod;
        ids=idss;
        kilo=k;
        prixJour=prix;
        dispoCheckBox=dis;
        //jpanel (pour le cacher apres)
        page = p;
        page2 = p2;
        
        
    }

    public JCheckBox getDispoCheckBox() {
        return dispoCheckBox;
    }

	@Override
    public void actionPerformed(ActionEvent e) {
        
         


        if(((JButton)e.getSource()).getText().equals("ajouter client")) {//----------------------------------------------------------------------------------------
        	//les variables dans le if pour pas que ça mélange avec scooter
        	String nomClient =nom.getText(); 
            String prenomClient =prenom.getText();
            Date dateClient =null;
             try {
            dateClient = new Date(new SimpleDateFormat("dd/MM/yyyy").parse(date.getText()).getTime());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(page, "Veuillez entrer une date valide au format dd/MM/yyyy.");
            return;
        }
            String idClient = idT.getText();
            String mailClient = mail.getText();
            String permisClient = (String) permis.getSelectedItem();
            
            
        	// Vérifier que les champs obligatoires ne sont pas vides
            if (nomClient.isEmpty() || prenomClient.isEmpty() || idClient.isEmpty() || mailClient.isEmpty() || permis.equals("Sélectionner un type de permis")) {
                JOptionPane.showMessageDialog(page, "Veuillez remplir tous les champs obligatoires.");
                return;
            }
            //ajouter le client
            ClientModel client = new ClientModel(nomClient, prenomClient, dateClient, idClient, mailClient, permisClient, parcScooter);
            parcScooter.ajouterClient(client);
            
            JOptionPane.showMessageDialog(null, "client ajouté avec succès !");
            
            //tout remettre a zero
            nom.setText("");
            prenom.setText("");
            date.setText("");
            idT.setText("");
            mail.setText("");
            permis.setSelectedIndex(0); 

                }
        if(((JButton)e.getSource()).getText().equals("ajouter scooter")) {//------------------------------------------------------------------------------------------
        	String modeleScooter = modele.getText();
            Boolean dispo = getDispoCheckBox().isSelected();;
            String idScooter = ids.getText();
            int kilometrageScooter = Integer.parseInt(kilo.getText());
            int prix = Integer.parseInt(prixJour.getText());//si c'est vide le code plante
            
        	//vérifier que les champs importants ne sont pas vides
        	if (modeleScooter.isEmpty() || idScooter.isEmpty()) {
                JOptionPane.showMessageDialog(page, "Veuillez remplir tous les champs obligatoires.");
                return;
            }
        	//ajouter le scooter au parc
            parcScooter.ajouterScooter(new ScooterModel(modeleScooter,dispo,idScooter,kilometrageScooter,prix, parcScooter));
            JOptionPane.showMessageDialog(null, "scooter ajouté avec succès !");
            //tout vider
            modele.setText("");
            ids.setText("");
            kilo.setText("");
            prixJour.setText("000");
            dispoCheckBox.setSelected(false);
                }
        if(((JButton)e.getSource()).getText().equals("Afficher les clients")) {//-----------------------------------------------------------------------------------------------------
        	// Afficher la vue des clients
            ClientVue clientVue = new ClientVue(parcScooter);
            new ClientController(clientVue, parcScooter);
            clientVue.setVisible(true);
        	
                }
        if(((JButton)e.getSource()).getText().equals("Afficher les scooters")) {
        	 // Afficher la vue des scooters
            ScooterVue scooterVue = new ScooterVue(parcScooter);
            new ScooterController(scooterVue, parcScooter);
            scooterVue.setVisible(true);
        }
        //----------------------------------------------------------------------------------------------------------------------
        
            }
	
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

