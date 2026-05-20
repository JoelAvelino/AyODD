package Controlador;

import Modelo.Estudiante;
import Modelo.EstudianteDAO;
import Vista.EstudianteVista;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class EstudianteControlador {
    
    private EstudianteVista vista;
    private EstudianteDAO dao;
    
    public EstudianteControlador(EstudianteVista vista){
        this.vista = vista;
        this.dao = new EstudianteDAO();
    }
    public void guardar(){
        
        if(vista.txtNumControl.getText().trim().isEmpty() ||
           vista.txtNombre.getText().trim().isEmpty() ||
           vista.txtPromedio.getText().trim().isEmpty()){
            
            JOptionPane.showMessageDialog(null,"Campos Vacios");
            return;
            }
        
        
        try{
            
            int numControl = Integer.parseInt(vista.txtNumControl.getText().trim());
            String nombre = vista.txtNombre.getText().trim();
            String carrera = vista.listaCarrera.getSelectedItem().toString();
            double promedio = Double.parseDouble(vista.txtPromedio.getText().trim().replace(",","."));
            
            Estudiante e = new Estudiante(numControl, nombre, carrera, promedio);
            dao.guardar(e);
            
            JOptionPane.showMessageDialog(null,"Estudiante registrado con exito");
            limpiar();
            
        }
        catch(NumberFormatException ex){
            
            JOptionPane.showMessageDialog(null,"Datos numericos invalidos");
            
        }
    }
        public void listar(){
            
            List<Estudiante> lista = dao.listar();
            
            if(lista.isEmpty()){
                
                JOptionPane.showMessageDialog(null,"No hay estudiantes registrados");
                return;
                
            }
            DefaultTableModel modelo = (DefaultTableModel)vista.tblDatos.getModel();
            modelo.setRowCount(0);
            
            for(Estudiante e: lista){
                modelo.addRow(new Object[]{
                    e.getNumControl(),
                    e.getNombre(),
                    e.getCarrera(),
                    e.getPromedio()
                });
            }
            
        }
        public void limpiar(){
            
            vista.txtNumControl.setText("");
            vista.txtNombre.setText("");
            vista.txtPromedio.setText("");
            vista.listaCarrera.setSelectedIndex(0);
            
        }
    }
   
