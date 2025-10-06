/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.UI;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.JFrame;

/**
 *
 * @author enier
 */
public class WindowFrame extends JFrame {

    Dimension pref = new Dimension(840, 840);
    Dimension min = new Dimension(200, 200);
    Dimension max = new Dimension(8000, 8000);

    GridBagConstraints cons = new GridBagConstraints();

    PaneGraphics scream;
    PaneButtons board;

    CustomLabel lbName;
    CustomLabel lbID;
    CustomLabel lbCash;
    CustomLabel lbDeath;
    CustomTextField txtName;
    CustomTextField txtID;
    CustomTextField txtCash;
    CustomTextField txtDeath;
    CustomButton btnSave;
    CustomButton btnDelete;
    CustomButton btnRefresh;
    CustomButton btnDeath;

    public WindowFrame() {

        initParameters();
        initComponets();
        addComponentsToFrame();
        addComponentsToPane();
    }

    private void initParameters() {
        this.setName("Taller JavaDoc");
        this.getContentPane().setLayout(new GridBagLayout());
        this.setSize(pref);
        this.setPreferredSize(pref);
        this.setMaximumSize(max);
        this.setMinimumSize(min);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    private void initComponets() {
        scream = new PaneGraphics();
        board = new PaneButtons();
        pref = new Dimension(200, 55);
        lbID = new CustomLabel(min, max, pref, "LbID", "ID", true);
        lbName = new CustomLabel(min, max, pref, "LbName", "Nombre", true);
        lbCash = new CustomLabel(min, max, pref, "LbCash", "Dinero", true);
        lbDeath = new CustomLabel(min, max, pref, "LbDeath", "Muerto?", true);

        pref = new Dimension(200, 55);
        txtID = new CustomTextField("txtID", "Ingrese el ID", min, max, pref);
        txtName = new CustomTextField("txtName", "Ingrese el Nombre", min, max, pref);
        txtCash = new CustomTextField("txtCash", "Ingrese el Dinero", min, max, pref);
        txtDeath = new CustomTextField("txtDeath", "...", min, max, pref);
        txtDeath.setEditable(false);

        pref = new Dimension(150, 55);
        btnSave = new CustomButton("Guardar", max, min, pref, true);
        btnRefresh = new CustomButton("Refrescar", max, min, pref, true);
        btnDelete = new CustomButton("Borrar", max, min, pref, true);
        btnDeath = new CustomButton("Muerte...", max, min, pref, true);
    }

    private void addComponentsToFrame() {
        cons.gridx = 0;
        cons.gridy = 0;
        this.getContentPane().add(scream, cons);
        cons.gridy = 1;
        this.getContentPane().add(board, cons);

    }

    private void addComponentsToPane() {
        cons.insets = new Insets(10, 15, 10, 15);

        cons.gridy = 0;
        scream.add(lbID, cons);
        cons.gridx = 1;
        scream.add(txtID, cons);
        cons.gridx = 0;

        cons.gridy = 1;
        scream.add(lbName, cons);
        cons.gridx = 1;
        scream.add(txtName, cons);
        cons.gridx = 0;

        cons.gridy = 2;
        scream.add(lbCash, cons);
        cons.gridx = 1;
        scream.add(txtCash, cons);
        cons.gridx = 0;

        cons.gridy = 3;
        scream.add(lbDeath, cons);
        cons.gridx = 1;
        scream.add(txtDeath, cons);
        cons.gridx = 0;

        cons.gridy = 0;
        board.add(btnSave, cons);
        cons.gridx = 1;
        board.add(btnRefresh, cons);
        cons.gridx = 2;
        board.add(btnDelete, cons);
        cons.gridx = 3;
        board.add(btnDeath, cons);
    }

    public void addListener(ActionListener controller) {
        btnDeath.addActionListener(controller);
        btnDelete.addActionListener(controller);
        btnRefresh.addActionListener(controller);
        btnSave.addActionListener(controller);
    }

    public String getTxtName() {
        return txtName.getText();
    }

    public void setTxtName(String txt) {
        this.txtName.setText(txt);
    }

    public String getTxtID() {
        return txtID.getText();
    }

    public void setTxtID(String txt) {
        this.txtID.setText(txt);
    }

    public String getTxtCash() {
        return txtCash.getText();
    }

    public void setTxtCash(String txt) {
        this.txtCash.setText(txt);
    }

    public String getTxtDeath() {
        return txtDeath.getText();
    }

    public void setTxtDeath(String txt) {
        this.txtDeath.setText(txt);
    }

}
