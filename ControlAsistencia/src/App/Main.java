package App;

import Vista.AsistenciaVista;

public class Main {
    
     public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AsistenciaVista().setVisible(true);
            }
        });
    }
    
}
