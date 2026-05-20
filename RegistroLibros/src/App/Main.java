package App;

import Vista.LibrosVista;

public class Main {
  
    public static void main(String[] args){
        java.awt.EventQueue.invokeLater(new Runnable(){
            public void run(){
                new LibrosVista().setVisible(true);
            }
        });
        
    }
    
}
