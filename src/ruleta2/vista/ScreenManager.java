/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ruleta2.vista;

import ruleta2.controler.CCuenta;
import ruleta2.controler.CLogin;
import ruleta2.controler.CMenu;
import ruleta2.controler.CRuleta;
import ruleta2.modelo.Cuenta;
import ruleta2.modelo.CuentaDAO;

/**
 *
 * @author UIS
 */
public class ScreenManager {
 public static CuentaDAO daoCuenta = new CuentaDAO(); 
 public static void abrirMenu(){
     VMenu vistamenu = new VMenu();
     CMenu controlerMenu =new CMenu(vistamenu);
     
     vistamenu.setVisible(true);
     vistamenu.setLocationRelativeTo(null);
     vistamenu.setTitle("Menu Principal");
 }
 public static void cerrarMenu(CMenu controlerMenu){
  if(controlerMenu!=null){
      controlerMenu.finalizar();
      controlerMenu=null;
  }  
 }
public static void abrirNuevaCuenta(){
    VRegistro vistaRegistro = new VRegistro();
    
    CCuenta controlerCuenta = new CCuenta(vistaRegistro, daoCuenta);
   vistaRegistro.setVisible(true);
     vistaRegistro.setLocationRelativeTo(null);
    vistaRegistro.setTitle("Nueva Cuenta");
 }
 public static void cerrarNuevaCuenta( CCuenta controlerCuenta){
  if(controlerCuenta!=null){
      controlerCuenta.finalizar();
      controlerCuenta=null;
      abrirMenu();
  }
 }
  public static void abrirLogin(){
      VLogin vistaLogin = new VLogin();
      CLogin controlerLogin =new CLogin(vistaLogin, daoCuenta);
      
     vistaLogin.setVisible(true);
     vistaLogin.setLocationRelativeTo(null);
     vistaLogin.setTitle("Iniciar Sesion"); 
  }
  public static void cerrarLogin( CLogin controlerLogin){
  if(controlerLogin!=null){
      controlerLogin.finalizar();
      
      abrirMenu();
  }
  }
public static void abrirRuleta(Cuenta cuenta){
  VRuleta vistaRuleta = new VRuleta(); 
 CRuleta controlerRuleta = new CRuleta(vistaRuleta, daoCuenta, cuenta);

 vistaRuleta.setVisible(true);
     vistaRuleta.setLocationRelativeTo(null);
     vistaRuleta.setTitle("Ruleta");
     vistaRuleta.getTxtSaldoActual().setText(String.valueOf(cuenta.getSaldo())); 
}
public static void cerrarRuleta(CRuleta controlerRuleta ){
  if(controlerRuleta!=null){
      controlerRuleta.finalizar();
      controlerRuleta=null;
      abrirLogin();
}
}
}
