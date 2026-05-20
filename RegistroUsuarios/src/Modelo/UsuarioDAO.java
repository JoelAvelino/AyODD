package Modelo;

import java.io.*;
import javax.swing.JOptionPane;

public class UsuarioDAO {
    
    private String ruta = "usuarios.txt";
     public boolean registrar(Usuario u){

        try(BufferedReader br =
            new BufferedReader(new FileReader(ruta))){

            String linea;

            while((linea = br.readLine()) != null){

                String[] datos = linea.split(",");

                String existente = datos[0];

                if(existente.equalsIgnoreCase(
                        u.getUsuario())){

                    return false;
                }
            }

        }catch(IOException ex){
        }

        try(BufferedWriter bw = new BufferedWriter( new FileWriter(ruta, true))){
                bw.write(
                u.getUsuario() + "," +
                u.getContraseña());

            bw.newLine();

            return true;

        }catch(IOException ex){

            return false;
        }
    }

    public boolean iniciarSesion(
            String usuario,
            String contraseña){

        try(BufferedReader br = new BufferedReader(
                new FileReader(ruta))){

            String linea;

            while((linea = br.readLine()) != null){

                String[] datos = linea.split(",");

                String usuarioArchivo = datos[0];
                String passwordArchivo = datos[1];

                if(usuarioArchivo.equals(usuario) && passwordArchivo.equals(contraseña)){
                    return true;
                }
            }

        }catch(IOException ex){
        }
        return false;
    }
}
