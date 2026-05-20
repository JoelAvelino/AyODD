package App;

import Vista.CalificacionesVista;
public class Main {
    
     public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CalificacionesVista().setVisible(true);
            }
        });
    }
    
    
}
