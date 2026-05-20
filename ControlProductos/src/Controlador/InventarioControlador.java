package Controlador;

import Modelo.Producto;
import Modelo.ProductoDAO;
import Vista.InventarioVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class InventarioControlador {
    
    private InventarioVista vista;
    private ProductoDAO dao;
    
    public InventarioControlador(InventarioVista vista){
        
        this.vista = vista;
        this.dao = new ProductoDAO();
        
    }
    
    public void guardar(){
        
        if(vista.txtId.getText().trim().isEmpty()||
           vista.txtNombre.getText().trim().isEmpty()||
           vista.txtPrecio.getText().trim().isEmpty()||
           vista.txtCantidad.getText().trim().isEmpty()){
            
            JOptionPane.showMessageDialog(null, "Campos Vacios");
            return;
            
        }
        
        try{
            
            int id = Integer.parseInt(vista.txtId.getText().trim());
            String nombre = vista.txtNombre.getText().trim();
            double precio = Double.parseDouble(vista.txtPrecio.getText().trim());
            int cantidad = Integer.parseInt(vista.txtCantidad.getText().trim());
            
            Producto p = new Producto(id, nombre, precio, cantidad);
            dao.guardar(p);
            
            JOptionPane.showMessageDialog(null, "Producto Agregado Con Exito");
            
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        }
        
    }
    
    public void listar(){
        
        List<Producto> lista = dao.listar();
        if(lista.isEmpty()){
            JOptionPane.showMessageDialog(null,"No Hay Productos Registrados");
        }
        
        DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
        modelo.setRowCount(0);
        
        for(Producto p : lista){
            
            modelo.addRow(new Object[]{
               p.getId(),
               p.getNombre(),
               p.getPrecio(),
               p.getCantidad()
            });
            
        } 
    }
    public void limpiar(){
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtPrecio.setText("");
        vista.txtCantidad.setText("");
    }
    
}
