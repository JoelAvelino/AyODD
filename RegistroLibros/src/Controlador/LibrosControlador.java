package Controlador;

import Modelo.Libro;
import Modelo.LibrosDAO;
import Vista.LibrosVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LibrosControlador {
    
    private LibrosVista vista;
    private LibrosDAO dao;
    
    public LibrosControlador(LibrosVista vista){
        this.vista = vista;
        this.dao = new LibrosDAO();
    }
    
    public void guardar(){
        
        if(vista.txtIsbn.getText().trim().isEmpty() ||
            vista.txtTitulo.getText().trim().isEmpty() ||
            vista.txtAutor.getText().trim().isEmpty()){
            
            JOptionPane.showMessageDialog(null, "Campos Vaacios");
            return;
        }
        try{
            
            String textoIsbn = vista.txtIsbn.getText().trim();
            if(!textoIsbn.matches("\\d{13}")){
                JOptionPane.showMessageDialog(null,"El ISBN debe ser de 13 digitos");
                return;
            }
            
            long isbn = Long.parseLong(vista.txtIsbn.getText().trim());
            String titulo = vista.txtTitulo.getText().trim();
            String autor = vista.txtAutor.getText().trim();
            
            Libro l = new Libro(isbn, titulo, autor);
            dao.guardar(l);
            
            JOptionPane.showMessageDialog(null, "Libro Guardado");
            limpiar();            
            
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        }
        
    }
    
    public void listar(){
        
        List<Libro> lista = dao.listar();
        
        if(lista.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay libros registrados");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
        modelo.setRowCount(0);
        
        for(Libro l : lista){
            modelo.addRow(new Object[]{
                l.getIsbn(),
                l.getTitulo(),
                l.getAutor()
        });
            
        }
        
    }
    
    public void limpiar(){
        vista.txtIsbn.setText("");
        vista.txtTitulo.setText("");
        vista.txtAutor.setText("");
    }
}
