/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.Controller;

import cr.ac.ucr.tallerjavadoc.UI.WindowFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author enier
 */
public class ActionController implements ActionListener {

    WindowFrame window;
    DataController cData;

    public ActionController() {
        initComponents();
    }

    private void initComponents() {
        cData = new DataController();
        window = new WindowFrame();
        window.addListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Guardar" -> {
                cData.getuData().setId(window.getTxtID());
                cData.getuData().setName(window.getTxtName());
                cData.getuData().setCash(Integer.parseInt(window.getTxtCash()));
                cData.getuData().setDeath(Boolean.parseBoolean(window.getTxtDeath()));
                System.out.println("[Data] se preciono" + e.getActionCommand());
            }
            case "Refrescar" -> {
                cData.getuData().karmaCalc();
                window.setTxtID(cData.getuData().getId());
                window.setTxtName(cData.getuData().getName());
                window.setTxtCash(String.valueOf(cData.getuData().getCash()));
                window.setTxtDeath(String.valueOf(cData.getuData().isDeath()));
                System.out.println("[Data] se preciono" + e.getActionCommand());
            }
            case "Borrar" -> {
                cData.getuData().deleteData();
                window.setTxtName("");
                window.setTxtID("");
                window.setTxtCash("");
                window.setTxtDeath("false");
                System.out.println("[Data] se preciono" + e.getActionCommand());
            }
            case "Muerte..." -> {
                if (cData.getuData().getKarma() <= 4000) {
                    cData.getuData().setDeath(true);
                } else {
                    cData.getuData().setDeath(false);
                }
                System.out.println("[Data] se preciono" + e.getActionCommand());
            }
            default ->
                System.out.println("[Warn] out of controller command:" + e.getActionCommand());
        }
    }

}
