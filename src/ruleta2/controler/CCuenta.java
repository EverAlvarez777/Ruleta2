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
import ruleta2.vista.VRegistro;

/**
 *
 * @author UIS
 */
public class CCuenta implements ActionListener{
   private VRegistro vistaRegistro;
   private CuentaDAO daoCuenta;

    public CCuenta(VRegistro vistaRegistro, CuentaDAO daoCuenta) {
        this.vistaRegistro = vistaRegistro;
        this.daoCuenta = daoCuenta;
        
        this.vistaRegistro.getBtnGuardar().addActionListener(this);
    }
   
    public void guardarNuevaCuenta(){
       Cuenta cuenta = tomarDatos();
       if(daoCuenta.guardarNuevaCuenta(cuenta)){
           JOptionPane.showMessageDialog(vistaRegistro, "¡Nueva cuenta guardada con Exito!");
           limpiarCampos();
       }else {
           
           limpiarCampos();
       }
       
    }
   public Cuenta tomarDatos(){
     String usuario = vistaRegistro.getTxtUsuario().getText();
     String nombre = vistaRegistro.getTxtNombre().getText();
     String contraseña = vistaRegistro.getTxtContraseña().getText();
     Cuenta NC = new Cuenta(usuario, contraseña, nombre);
     return NC;
   }
public void limpiarCampos(){
    vistaRegistro.getTxtNombre().setText("");
    vistaRegistro.getTxtUsuario().setText("");
    vistaRegistro.getTxtContraseña().setText("");
}
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vistaRegistro.getBtnGuardar()){
            guardarNuevaCuenta();
        }
    }
   public void finalizar(){
       this.vistaRegistro.dispose();
       this.vistaRegistro=null;
       this.daoCuenta=null;
   }
}
