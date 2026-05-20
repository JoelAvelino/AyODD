package Controlador;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import Modelo.Producto;
import Modelo.ProductoDAO;
import Vista.ProductoVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class ControladorProducto {
    
    private ProductoVista vista;
    private ProductoDAO dao;
    
    public ControladorProducto(ProductoVista vista){
        
        this.vista = vista;
        this.dao = new ProductoDAO();
        
    }
    
    public void guardar(){
        if( vista.txtFecha.getText().trim().isEmpty() ||
            vista.txtProducto.getText().trim().isEmpty() ||
            vista.txtCantidad.getText().trim().isEmpty() ||
            vista.txtTotal.getText().trim().isEmpty() ){
            
            JOptionPane.showMessageDialog(null, "Campos Vacios");
            return;
            
        }
        
        try{
            
            LocalDate fecha = LocalDate.parse(vista.txtFecha.getText().trim());
            String producto = vista.txtProducto.getText().trim();
            int cantidad = Integer.parseInt(vista.txtCantidad.getText().trim());
            double total = Double.parseDouble(vista.txtTotal.getText().trim());
            
            Producto p = new Producto(fecha, producto, cantidad, total);
            dao.guardar(p);
            
            JOptionPane.showMessageDialog(null, "Registro agregado con éxito");
            
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        }catch(DateTimeParseException ex){
            JOptionPane.showMessageDialog(null, "Fecha invalida");
        }
            
        
    }
    
    public void listar(){
        
        List<Producto> lista = dao.listar();
        if(lista.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay Productos registrados");
        }
        
        DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
        modelo.setRowCount(0);
        
        for(Producto p : lista){
            
            modelo.addRow(new Object[]{
                p.getFecha(),
                p.getProducto(),
                p.getCantidad(),
                p.getTotal()
            });
        }
        
    }

    public void limpiar(){
        vista.txtFecha.setText("");
        vista.txtProducto.setText("");
        vista.txtCantidad.setText("");
        vista.txtTotal.setText("");
    }
    
}

