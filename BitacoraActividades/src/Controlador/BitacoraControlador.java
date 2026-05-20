package Controlador;

import Modelo.Bitacora;
import Modelo.BitacoraDAO;
import Vista.BitacoraVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BitacoraControlador {
    
    private BitacoraVista vista;
    private BitacoraDAO dao;
    
    public BitacoraControlador(BitacoraVista vista){
        this.vista = vista;
        this.dao = new BitacoraDAO();
    }
    
    public void guardar(){
        if(vista.txtFecha.getText().trim().isEmpty()||
           vista.txtActividad.getText().trim().isEmpty()){
            
            JOptionPane.showMessageDialog(null, "Campos Vacios");
            return;
        }
        try{
            LocalDate fecha = LocalDate.parse(vista.txtFecha.getText().trim());
            String actividad = vista.txtActividad.getText().trim();
            Bitacora b = new Bitacora(fecha, actividad);
            dao.guardar(b);
            
            JOptionPane.showMessageDialog(null, "Atividad agregada con éxito");
            limpiar();
            
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        }catch(DateTimeParseException ex){
            JOptionPane.showMessageDialog(null, "Fecha invalida");
        }
       
    }
    
    public void listar(){
    
        List<Bitacora> lista = dao.listar();
        if(lista.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay actividades registradas");
        }
        
        DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
        modelo.setRowCount(0);
        
        for(Bitacora b : lista){
            modelo.addRow(new Object[]{
                b.getFecha(),
                b.getActividad()
            });
        }
        
    }
    
    public void limpiar(){
        vista.txtFecha.setText("");
        vista.txtActividad.setText("");
    }
}
