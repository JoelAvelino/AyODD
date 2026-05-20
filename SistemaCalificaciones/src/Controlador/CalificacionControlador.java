package Controlador;

import Modelo.Calificaciones;
import Modelo.CalificacionesDAO;
import Vista.CalificacionesVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CalificacionControlador {
    
    private CalificacionesVista vista;
    private CalificacionesDAO dao;
    
    public CalificacionControlador(CalificacionesVista vista){
        this.vista = vista;
        this.dao = new CalificacionesDAO();
    }
    
    public void guardar(){
        if(vista.txtNombre.getText().trim().isEmpty()
          ||  vista.txtCalificacion.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "Campos Vacios");
            return;
        }
    
        try{
            String nombre = vista.txtNombre.getText().trim();
            String materia = vista.listaMateria.getSelectedItem().toString();
            double calificacion = Double.parseDouble(vista.txtCalificacion.getText().trim().replace(",","."));
            
            Calificaciones c = new Calificaciones(nombre, materia, calificacion);
            dao.guardar(c);
            
            JOptionPane.showMessageDialog(null, "Calificacion registrada con éxito");
            limpiar();
            
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, "Datos numericos invalidos");
        }
        
    }
    
    public void listar(){
        
        List<Calificaciones> lista = dao.listar();
        
        if(lista.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay calificaciones registradas");
            return;
        }
        
        DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
        modelo.setRowCount(0);
        
        for(Calificaciones c : lista){
            modelo.addRow(new Object[]{
                c.getNombre(),
                c.getMateria(),
                c.getCalificacion()
            });
        }
        
    }
    
    public void limpiar(){
        
        vista.txtNombre.setText("");
        vista.txtCalificacion.setText("");
        vista.listaMateria.setSelectedIndex(0);
    }
    
    
    
}
