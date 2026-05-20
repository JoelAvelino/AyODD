package Controlador;

import Modelo.Asistencia;
import Modelo.AsistenciaDAO;
import Vista.AsistenciaVista;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AsistenciaControlador {
    
    private AsistenciaVista vista;
    private AsistenciaDAO dao;
    
    public AsistenciaControlador(AsistenciaVista vista){
        this.vista = vista;
        this.dao = new AsistenciaDAO();
    }
    
    public void guardar(){
        if(vista.txtNombre.getText().trim().isEmpty() ||
           vista.txtFecha.getText().trim().isEmpty()){
            
            JOptionPane.showMessageDialog(null,"Campos Vacios");
            return;
        }
    
        try{
            
            String nombre = vista.txtNombre.getText().trim();
            LocalDate fecha = LocalDate.parse(vista.txtFecha.getText().trim());
            boolean estado = vista.cbEstado.isSelected();
            
            Asistencia e = new Asistencia(nombre, fecha, estado);
            dao.guardar(e);
            
            JOptionPane.showMessageDialog(null,"Asistencia registrada con exito");
            limpiar();
            
        }
        catch(NumberFormatException ex){
            
            JOptionPane.showMessageDialog(null,"Datos numericos invalidos");
            
        }
    }
    
    public void listar(){
        
        List<Asistencia> lista = dao.listar();
        
        if(lista.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay Asistencias registradas");
            return;
        }
        
        DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
            modelo.setRowCount(0);
            
            for(Asistencia a: lista){
                modelo.addRow(new Object[]{
                    a.getNombre(),
                    a.getFecha(),
                    a.isEstado() ? "Asistió" : "Faltó"
                });
            }
        
    }
    public void limpiar(){
        
        vista.txtNombre.setText("");
        vista.txtFecha.setText("");
        vista.cbEstado.setSelected(false);
        
    }
}
