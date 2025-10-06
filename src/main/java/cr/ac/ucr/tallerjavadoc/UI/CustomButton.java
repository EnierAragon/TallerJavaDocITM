/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.UI;

import java.awt.Dimension;
import javax.swing.JButton;

/**
 *
 * @author enier
 */
public class CustomButton extends JButton {

    public CustomButton() {
        this.setName("DefaultButton");
        this.setActionCommand("DefaultCommand");
        this.setVisible(true);
    }

    public CustomButton(String name, Dimension max, Dimension min, Dimension pref, Boolean active) {
        this.setName(name);
        this.setText(name);
        this.setActionCommand(name);
        this.setMaximumSize(max);
        this.setMinimumSize(min);
        this.setPreferredSize(pref);
        this.setSize(pref);
        this.setVisible(active);
        this.setBorderPainted(active);
        this.setOpaque(active);
    }

}
