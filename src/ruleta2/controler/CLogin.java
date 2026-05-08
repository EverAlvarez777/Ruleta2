/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ruleta2.controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import ruleta2.modelo.Cuenta;
import ruleta2.modelo.CuentaDAO;
import ruleta2.vista.ScreenManager;
import ruleta2.vista.VLogin;

/**
 *
 * @author UIS
 */
public class CLogin implements ActionListener{
 private VLogin vistaLogin;
 private CuentaDAO daoCuenta;
 

    public CLogin(VLogin vistaLogin, CuentaDAO daoCuenta) {
        this.vistaLogin = vistaLogin;
        this.daoCuenta = daoCuenta;
        
        this.vistaLogin.getBtnEntrar().addActionListener(this);
    }

public Cuenta iniciarSesion(){
  Cuenta cuenta = tomarDatos();
  Cuenta cuentaReal = daoCuenta.consultarCuenta(cuenta); 
  if(cuentaReal != null){
      limpiarCampos();
      ScreenManager.abrirRuleta(cuentaReal); 
      return cuentaReal;
  }else{
      JOptionPane.showMessageDialog(vistaLogin, "Error, usuario y/o contraseña Incorrecta");
      limpiarCampos();
  }
  return null;
}

public Cuenta tomarDatos(){
     String usuario = vistaLogin.getTxtUsuarioIngresado().getText();
     String nombre = "";
     String contraseña = vistaLogin.getTxtContraseñaIngresada().getText();
     Cuenta VC = new Cuenta(usuario, contraseña, nombre);
     return VC;
   }
public void limpiarCampos(){
    vistaLogin.getTxtUsuarioIngresado().setText("");
    vistaLogin.getTxtContraseñaIngresada().setText("");
}
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vistaLogin.getBtnEntrar()){
            iniciarSesion();
        }
    }
  public void finalizar(){
       this.vistaLogin.dispose();
       this.vistaLogin=null;
   }
}
