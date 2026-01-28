package Controller;

import Vue.RetourVue;
import Model.ParcModel;
import Model.ClientModel;
import Model.LocationModel;
import Model.RetourModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RetourController implements ActionListener {
    private RetourVue view;
    private ParcModel parc;

    public RetourController(RetourVue view, ParcModel parc) {
        this.view = view;
        this.parc = parc;

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (((JButton)e.getSource()).getText().equals("Ajouter")) {
        	ajouterRetour();
        } else if (((JButton)e.getSource()).getText().equals("Modifier")) {
            modifierRetour();
        } else if (((JButton)e.getSource()).getText().equals("Supprimer")) {
            supprimerRetour();
        } else if (((JButton)e.getSource()).getText().equals("Rechercher")) {
            rechercherRetour();
        } else if (((JButton)e.getSource()).getText().equals("Afficher tous")) {
            afficherTousLesRetours();
        }
    }

    
    
    private void ajouterRetour() {//-------------------------------------------------------------------------------------------------------------------
        // Exemple de formulaire pour ajouter un retour
        JTextField idField = new JTextField();
        JTextField kmField = new JTextField();
        JTextField dateField = new JTextField("dd/MM/yyyy");
        JComboBox<LocationModel> locationComboBox = new JComboBox<>();

        // Remplir le comboBox avec les locations disponibles
        for (ClientModel client : parc.roleClient) {
            for (LocationModel location : client.roleLocation) {
                if (location.retour == null) { // Location sans retour
                    locationComboBox.addItem(location);
                }
            }
        }

        Object[] message = {
            "ID Retour :", idField,
            "Kilométrage ajouté :", kmField,
            "Date de retour (dd/MM/yyyy) :", dateField,
            "Location :", locationComboBox
        };

        int option = JOptionPane.showConfirmDialog(view, message, "Ajouter un retour", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText());
                int km = Integer.parseInt(kmField.getText());
                Date date = new SimpleDateFormat("dd/MM/yyyy").parse(dateField.getText());
                LocationModel location = (LocationModel) locationComboBox.getSelectedItem();

                if (location != null) {
                    RetourModel retour = new RetourModel(id, km, date, location);
                    location.setRetour(retour); // Associer le retour à la location

                    JOptionPane.showMessageDialog(view, "Retour ajouté avec succès !");
                    afficherTousLesRetours(); // Rafraîchir le tableau
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Erreur lors de l'ajout du retour : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    
    
    private void modifierRetour() {//-------------------------------------------------------------------------------------------------------------------
        int selectedRow = view.retourTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Veuillez sélectionner un retour à modifier.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DefaultTableModel tableModel = (DefaultTableModel) view.retourTable.getModel();
        int idRetour = (int) tableModel.getValueAt(selectedRow, 0);

        RetourModel retourAModifier = null;
        for (ClientModel client : parc.roleClient) {
            for (LocationModel location : client.roleLocation) {
                RetourModel retour = location.retour;
                if (retour != null && retour.idRetour == idRetour) {
                    retourAModifier = retour;
                    break;
                }
            }
        }

        if (retourAModifier == null) {
            JOptionPane.showMessageDialog(view, "Retour introuvable.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JTextField kmField = new JTextField(String.valueOf(retourAModifier.kilometrage_ajouter));
        JTextField dateField = new JTextField(new SimpleDateFormat("dd/MM/yyyy").format(retourAModifier.dateR));

        Object[] message = {
            "Kilométrage ajouté :", kmField,
            "Date de retour (dd/MM/yyyy) :", dateField
        };

        int option = JOptionPane.showConfirmDialog(view, message, "Modifier un retour", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int km = Integer.parseInt(kmField.getText());
                Date date = new SimpleDateFormat("dd/MM/yyyy").parse(dateField.getText());

                retourAModifier.setKilometrage_ajouter(km);
                retourAModifier.setDateR(date);

                JOptionPane.showMessageDialog(view, "Retour modifié avec succès !");
                afficherTousLesRetours(); // Rafraîchir le tableau
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Erreur lors de la modification du retour : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    
    
    
    private void supprimerRetour() {//-------------------------------------------------------------------------------------------------------------------
        int selectedRow = view.retourTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Veuillez sélectionner un retour à supprimer.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DefaultTableModel tableModel = (DefaultTableModel) view.retourTable.getModel();
        int idRetour = (int) tableModel.getValueAt(selectedRow, 0);

        for (ClientModel client : parc.roleClient) {
            for (LocationModel location : client.roleLocation) {
                RetourModel retour = location.retour;
                if (retour != null && retour.idRetour == idRetour) {
                    location.supprimerRetour(); // Supprimer le retour de la location
                    JOptionPane.showMessageDialog(view, "Retour supprimé avec succès !");
                    afficherTousLesRetours(); // Rafraîchir le tableau
                    return;
                }
            }
        }

        JOptionPane.showMessageDialog(view, "Retour introuvable.", "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    
    
    
    
    private void rechercherRetour() {//-----------------------------------------------------------------------------------------------------------------------------------------------------
        String searchTerm = JOptionPane.showInputDialog(view, "Entrez l'ID du retour ou le nom du client :", "Rechercher un retour", JOptionPane.QUESTION_MESSAGE);

        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Veuillez entrer un critère de recherche valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DefaultTableModel tableModel = (DefaultTableModel) view.retourTable.getModel();
        tableModel.setRowCount(0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        for (ClientModel client : parc.roleClient) {
            for (LocationModel location : client.roleLocation) {
                RetourModel retour = location.retour;
                if (retour != null && (String.valueOf(retour.idRetour).equals(searchTerm) ||
                        (client.nom + " " + client.prenom).toLowerCase().contains(searchTerm.toLowerCase()))) {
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
    }

    private void afficherTousLesRetours() {//--------------------------------------------------------------------------------------------------------------
        DefaultTableModel tableModel = (DefaultTableModel) view.retourTable.getModel();
        tableModel.setRowCount(0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        for (ClientModel client : parc.roleClient) {
            for (LocationModel location : client.roleLocation) {
                RetourModel retour = location.retour;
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
    }
}