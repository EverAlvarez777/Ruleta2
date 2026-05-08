/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ruleta2.controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import ruleta2.vista.ScreenManager;
import ruleta2.vista.VMenu;

/**
 *
 * @author UIS
 */
public class CMenu implements ActionListener{
    
  private VMenu vistaMenu;

    public CMenu(VMenu vistaMenu) {
        this.vistaMenu = vistaMenu;
        
        this.vistaMenu.getBtnIniciarSesion().addActionListener(this);
        this.vistaMenu.getBtnNuevaCuenta().addActionListener(this);
    }
  

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vistaMenu.getBtnIniciarSesion()){
            ScreenManager.abrirLogin();
        }else if(e.getSource()==vistaMenu.getBtnNuevaCuenta()){
            ScreenManager.abrirNuevaCuenta();
        }
    }
   public void finalizar(){
       this.vistaMenu.dispose();
       this.vistaMenu=null;
   }
  
}
