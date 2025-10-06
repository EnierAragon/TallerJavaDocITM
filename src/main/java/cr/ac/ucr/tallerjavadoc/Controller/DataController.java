/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.Controller;

import cr.ac.ucr.tallerjavadoc.Model.UserData;

/**
 *
 * @author enier
 */
public class DataController {

    private UserData uData;

    public DataController() {
        uData = new UserData("C40607", 0, false, "Lorens");
    }

    public UserData getuData() {
        return uData;
    }

}
