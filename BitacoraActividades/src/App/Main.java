package App;

import Vista.BitacoraVista;
public class Main {
    
    public static void main(String[] args){
        java.awt.EventQueue.invokeLater(new Runnable(){
            public void run(){
                new BitacoraVista().setVisible(true);
            }
        });
    }
    
}
