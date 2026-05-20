package App;

import Vista.ProductoVista;
public class Main {
    
    public static void main(String[] args){
        java.awt.EventQueue.invokeLater(new Runnable(){
           public void run(){
               new ProductoVista().setVisible(true);
           } 
        });
    }   
}
