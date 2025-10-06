/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.UI;

import java.awt.Dimension;
import javax.swing.JLabel;

/**
 *
 * @author enier
 */
public class CustomLabel extends JLabel {

    public CustomLabel() {
        this.setName("DefaultLabel");
        this.setText("Etiqueta Por Defecto");
        this.setVisible(true);
    }

    public CustomLabel(Dimension min, Dimension max, Dimension prefered, String name, String text, boolean active) {
        this.setName(name);
        this.setText(text);
        this.setMinimumSize(min);
        this.setMaximumSize(max);
        this.setPreferredSize(prefered);
        this.setSize(prefered);
        this.setVisible(active);
        this.setHorizontalAlignment(CENTER);
    }

}
