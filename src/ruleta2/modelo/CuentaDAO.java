/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ruleta2.modelo;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author UIS
 */
public class CuentaDAO {
    
   private ArrayList<Cuenta> cuentas = new ArrayList<>();
   
   public boolean guardarNuevaCuenta(Cuenta cuenta){
       try{
           for (Cuenta q : cuentas) {
            if(q.getUsuario().equals(cuenta.getUsuario())){
                JOptionPane.showMessageDialog(null, "Usuario ya existente, Ingrese uno diferente");
             return false;   
            }
           }
           if(cuenta.getNombre().equals("")||cuenta.getContraseña().equals("")||cuenta.getUsuario().equals("")){
            JOptionPane.showMessageDialog(null, "Hay campos vacios"); 
            return false;
           }
     return cuentas.add(cuenta);
       }catch(Exception e){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error al guardar la nueva cuenta");
       }
       return false;
   }
   public ArrayList<Cuenta> verCuentas(){
       return cuentas;
   }
   public Cuenta consultarCuenta(Cuenta cuenta){
       for (Cuenta q : cuentas) {
         if(q.getUsuario().equals(cuenta.getUsuario())&& q.getContraseña().equals(cuenta.getContraseña())) {
           return q;  
         } 
       }
       return null;
   }
   public boolean recargarSaldo(Cuenta cuenta, double saldoRecargado){
       for (Cuenta w : cuentas) {
       if(w.getUsuario().equals(cuenta.getUsuario())){
           double nuevoSaldo = saldoRecargado + w.getSaldo();
          w.setSaldo(nuevoSaldo);
        return true;
       }  
       }
       return false;
  
   }
}
