package Controlador;

import Modelo.Pedido;
import Modelo.PedidoDAO;
import Vista.PedidoVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PedidoControlador {
    
    private PedidoVista vista;
    private PedidoDAO dao;
    
    public PedidoControlador(PedidoVista vista){
        this.vista = vista;
        this.dao = new PedidoDAO();
    }
    public void guardar(){
        if(vista.txtCliente.getText().trim().isEmpty() ||
           vista.txtProducto.getText().trim().isEmpty() ||
           vista.txtCantidad.getText().trim().isEmpty()){
            
            JOptionPane.showMessageDialog(null,"Campos Vacios");
            return;
        }
        try{
            
            String cliente = vista.txtCliente.getText().trim();
            String producto = vista.txtProducto.getText().trim();
            int cantidad = Integer.parseInt(vista.txtCantidad.getText().trim());
            
            Pedido p = new Pedido(cliente, producto, cantidad);
            dao.guardar(p);
            
            JOptionPane.showMessageDialog(null,"Pedido registrado con exito");
            limpiar();
            
        }
        catch(NumberFormatException ex){
            
            JOptionPane.showMessageDialog(null,"Datos numericos invalidos");
            
        }
    }
    
    public void listar(){
            
            List<Pedido> lista = dao.listar();
            
            if(lista.isEmpty()){
                
                JOptionPane.showMessageDialog(null,"No hay pedidos registrados");
                return;
                
            }
            DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
            modelo.setRowCount(0);
            
            for(Pedido p: lista){
                modelo.addRow(new Object[]{
                    p.getCliente(),
                    p.getProducto(),
                    p.getCantidad(),
                });
            }
            
        }
    public void limpiar(){
            
            vista.txtCliente.setText("");
            vista.txtProducto.setText("");
            vista.txtCantidad.setText("");
            
        }
    
}
