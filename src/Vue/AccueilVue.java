package Vue;

import javax.swing.*;
import java.awt.*;
import Controller.AccueilController;
import Model.ParcModel;

public class AccueilVue extends JFrame {
    private ParcModel parc;

    public AccueilVue(ParcModel p) {
        parc = p;
        setTitle("LOCATION SCOOTER");
        setSize(700, 700);
        
        // Créer un JPanel pour les boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel titleLabel = new JLabel("Bienvenue dans le système de gestion de location de scooters", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        getContentPane().add(titleLabel, BorderLayout.NORTH);
        
        // Ajouter les boutons
        JButton saisieParcButton = new JButton("Saisie de Parc");
        JButton locationsButton = new JButton("Locations");
        JButton retourButton = new JButton("Retours");
        JButton statistiquesButton = new JButton("Statistiques");
        JButton quitterButton = new JButton("Quitter");

        
        buttonPanel.add(saisieParcButton);
        buttonPanel.add(locationsButton);
        buttonPanel.add(retourButton);
        buttonPanel.add(statistiquesButton);
        buttonPanel.add(quitterButton);

        // Positionner en haut
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        //image
        ImageIcon originalIcon = new ImageIcon("./pic_scooter.jpg"); 
        Image scaledImage = originalIcon.getImage().getScaledInstance(700, 400, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel imageLabel = new JLabel(scaledIcon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        getContentPane().add(imageLabel, BorderLayout.CENTER);

        //lier les boutons au controller
        AccueilController controller = new AccueilController(parc);
        locationsButton.addActionListener(controller);
        retourButton.addActionListener(controller);
        statistiquesButton.addActionListener(controller);
        saisieParcButton.addActionListener(controller);
        quitterButton.addActionListener(controller);

        setVisible(true);
    }

}






