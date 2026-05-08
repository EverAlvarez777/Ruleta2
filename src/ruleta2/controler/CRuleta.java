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
import ruleta2.vista.VRuleta;

/**
 *
 * @author UIS
 */
public class CRuleta implements ActionListener{

    private VRuleta vistaruleta;
    private CuentaDAO daoCuenta;
    private Cuenta cuentaA;

    public CRuleta(VRuleta vistaruleta, CuentaDAO daoCuenta, Cuenta cuenta) {
        this.vistaruleta = vistaruleta;
        this.daoCuenta = daoCuenta;
        this.cuentaA = cuenta;
  
        
        this.vistaruleta.getBtnGirar().addActionListener(this);
        this.vistaruleta.getBtnRecargar().addActionListener(this);
        
    }
    public void tomarSaldo(){
    double saldo = Double.parseDouble(vistaruleta.getTxtValorRecarga().getText());
        cuentaA.setSaldo(cuentaA.getSaldo() + saldo);
        JOptionPane.showMessageDialog(vistaruleta, "¡Recarga Correcta!");
        saldoActual(cuentaA);
    }
    public void saldoActual(Cuenta cuenta){
      String saldo = String.valueOf(cuenta.getSaldo());
      vistaruleta.getTxtSaldoActual().setText(saldo);
    }
    public void tomarJuego(Cuenta cuenta){
     int numero = (int) vistaruleta.getSpinnerNumeroApostado().getValue();
     try{
     double montoApostar = Double.parseDouble(vistaruleta.getTxtMontoApostado().getText());
     if(montoApostar>0){
         
     
     if(cuenta.getSaldo()>=montoApostar){
         jugar(numero, cuenta, montoApostar);
     
     }else {
         JOptionPane.showMessageDialog(vistaruleta,"¡Salso Insuficiente!");
     }
     }else{
        JOptionPane.showMessageDialog(vistaruleta, "Valor de apuesta Invalido"); 
     }
     }catch(Exception e){
         JOptionPane.showMessageDialog(vistaruleta, "Valor de apuesta Invalido");
     }
    }
     public void jugar(int numeroIngresado,Cuenta cuenta,double montoApostar){
      int numeroGanador = (int) (Math.random() * 37) ;
      vistaruleta.getTxtNumeroGanador().setText(String.valueOf(numeroGanador));
      if (numeroGanador==numeroIngresado){
          cuenta.setSaldo(cuenta.getSaldo()+montoApostar*35);
          
          JOptionPane.showMessageDialog(vistaruleta, "¡Has Ganado Felicidades!");
          saldoActual(cuenta);
      }else{
      cuenta.setSaldo(cuenta.getSaldo()-montoApostar); 
          saldoActual(cuenta);
      }
     }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vistaruleta.getBtnRecargar()){
            tomarSaldo();
        }else if(e.getSource()==vistaruleta.getBtnGirar()){
            tomarJuego(cuentaA);
        }
    }
public void finalizar(){
       this.vistaruleta.dispose();
       this.vistaruleta=null;
   }

}
