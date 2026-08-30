/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package decir_si_la_fecha_correcta;

import javax.swing.JOptionPane;

/**
 *
 * @author julia
 */
public class Decir_si_la_fecha_correcta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int dias,meses,años;
        
        dias=Integer.parseInt(JOptionPane.showInputDialog("digite el dia : "));
        meses=Integer.parseInt(JOptionPane.showInputDialog("digite el mes : "));
        años=Integer.parseInt(JOptionPane.showInputDialog("digite el año : "));
        
       if ((dias>=1)&&(dias<=30)) {//si el dia es correcto
          if((meses>=1)&&(meses<=12)){//si el mes correcto
              if(años!=0){//el año es correcto
                  
                  JOptionPane.showMessageDialog(null, "fecha correcta");
                  
              }else{JOptionPane.showMessageDialog(null, "el año es incorrecto");}
             
          }
          else{JOptionPane.showMessageDialog(null, "el mes es incorrecto");}
       }
      
       else{JOptionPane.showMessageDialog(null, "el dia es incorrecto");}
        
    }
    
}
