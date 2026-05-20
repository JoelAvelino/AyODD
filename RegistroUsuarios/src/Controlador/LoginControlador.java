package Controlador;

import Modelo.UsuarioDAO;
import Vista.LoginVista;
import javax.swing.JOptionPane;

public class LoginControlador {
    
    private LoginVista vista;
    private UsuarioDAO dao;
    
    public LoginControlador(LoginVista vista){
        
        this.vista = vista;
        this.dao = new UsuarioDAO();
        
    }
    public void ingresar(){
        String usuario = vista.txtUsuarioLogin.getText().trim();
        String contraseña = String.valueOf(vista.txtContraseñaLogin.getPassword());
        
        boolean acceso = dao.iniciarSesion(usuario, contraseña);
        
        if(acceso){
            JOptionPane.showMessageDialog(null, "Bienvenido");
        }else{
            JOptionPane.showMessageDialog(null, "Usuario o Contraseña Incorrecto");
        }
        
    }
    
}
