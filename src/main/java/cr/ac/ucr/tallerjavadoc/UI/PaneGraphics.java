/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import javax.swing.JPanel;

/**
 *
 * @author enier
 */
public class PaneGraphics extends JPanel {

    Dimension pref = new Dimension(800, 400);
    Dimension min = new Dimension(200, 100);
    Dimension max = new Dimension(8000, 4000);

    public PaneGraphics() {
        this.setLayout(new GridBagLayout());
        initParameters();
    }

    private void initParameters() {
        this.setBackground(Color.LIGHT_GRAY);
        this.setSize(pref);
        this.setPreferredSize(pref);
        this.setMaximumSize(max);
        this.setMinimumSize(min);
        this.setVisible(true);
    }

}
