/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.UI;

import java.awt.Dimension;
import javax.swing.JTextField;

/**
 *
 * @author enier
 */
public class CustomTextField extends JTextField {

    public CustomTextField() {
        this.setName("DefaultTextField");
        this.setText("Espacion de texto Por Defecto");
        this.setVisible(true);
    }

    public CustomTextField(String name, String text, Dimension min, Dimension max, Dimension prefered) {
        this.setName(name);
        this.setText(text);
        this.setMaximumSize(max);
        this.setMinimumSize(min);
        this.setPreferredSize(prefered);
        this.setSize(prefered);
        this.setVisible(true);
    }

}
