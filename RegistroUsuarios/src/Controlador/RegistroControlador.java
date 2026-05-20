package Controlador;

import Modelo.Usuario;
import Modelo.UsuarioDAO;
import Vista.RegistroVista;
import javax.swing.JOptionPane;

public class RegistroControlador {
    
    private RegistroVista vista;
    private UsuarioDAO dao;
    
    public RegistroControlador(
            RegistroVista vista){

        this.vista = vista;
        this.dao = new UsuarioDAO();
    }

    public void registrar(){

        if(vista.txtUsuarioRegistro.getText()
                .trim().isEmpty()){

            JOptionPane.showMessageDialog(
                null,
                "Ingrese usuario");

            return;
        }

        String usuario = vista.txtUsuarioRegistro.getText().trim();

        String contraseña = String.valueOf(vista.txtContraseñaRegistro.getPassword());

        Usuario u = new Usuario(usuario, contraseña);

        boolean registrado =
            dao.registrar(u);

        if(registrado){

            JOptionPane.showMessageDialog(
                null,
                "Usuario registrado");

            limpiar();

        }else{

            JOptionPane.showMessageDialog(
                null,
                "Usuario ya existe");
        }
    }

    public void limpiar(){

        vista.txtUsuarioRegistro.setText("");
        vista.txtContraseñaRegistro.setText("");
    }
    
}
