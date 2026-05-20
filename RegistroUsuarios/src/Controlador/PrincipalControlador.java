package Controlador;

import Vista.LoginVista;
import Vista.PrincipalVista;
import Vista.RegistroVista;


public class PrincipalControlador {
    
    private PrincipalVista vista;
    
    public PrincipalControlador(PrincipalVista vista){
        this.vista = vista;
            
    }
    
    public void abrirRegistro(){
        RegistroVista registro = new RegistroVista();
        registro.setVisible(true);
        vista.dispose();
    }
    public void abrirLogin(){
        LoginVista login = new LoginVista();
        login.setVisible(true);
        vista.dispose();
    }
}
