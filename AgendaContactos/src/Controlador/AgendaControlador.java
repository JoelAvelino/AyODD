package Controlador;

import Modelo.Contacto;
import Modelo.ContactoDAO;
import Vista.AgendaVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AgendaControlador {
    
    private AgendaVista vista; 
    private ContactoDAO dao;
    
    public AgendaControlador(AgendaVista vista){
        
        this.vista = vista;
        this.dao = new ContactoDAO();
        
    }
    
   public void guardar(){
       
       if(vista.txtNombre.getText().trim().isEmpty()||
          vista.txtTelefono.getText().trim().isEmpty() ||
          vista.txtEmail.getText().trim().isEmpty()){
           
           JOptionPane.showMessageDialog(null,"Campos Vacios");
           return;
           
       }
       
       try{
          
           String textoTelefono = vista.txtTelefono.getText().trim();
           if(!textoTelefono.matches("\\d{10}")){
               JOptionPane.showMessageDialog(null,"Ingrese 10 digitos");
               return;
               
           }
           
           
           
           long telefono = Long.parseLong(vista.txtTelefono.getText().trim());
           String nombre = vista.txtNombre.getText().trim();
           String email = vista.txtEmail.getText().trim();
           
           Contacto c = new Contacto(nombre, telefono, email);
           dao.guardar(c);
           
           JOptionPane.showMessageDialog(null,"Contacto Guardado");
           
       }catch(NumberFormatException ex){
           JOptionPane.showMessageDialog(null, ex.toString());
       }
       
   }
   
   public void listar(){
    
       List<Contacto> lista = dao.listar();
       
       if(lista.isEmpty()){
           JOptionPane.showMessageDialog(null,"No hay contactos registrados");
           return;
       }
       DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
       modelo.setRowCount(0);
       
       for(Contacto c: lista){
           modelo.addRow(new Object[]{
              c.getNombre(),
              c.getTelefono(),
              c.getEmail()
           });
       }
       
   }
   
   public void limpiar(){
       
       vista.txtNombre.setText("");
       vista.txtTelefono.setText("");
       vista.txtEmail.setText("");
       
   }
    
}
