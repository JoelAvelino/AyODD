package Modelo;

public class Libro {
    
    private long isbn;
    private String titulo;
    private String autor;
    
    public Libro(long isbn, String titulo, String autor){
        
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        
    }
    
    public long getIsbn(){
        return isbn;
    }
    public String getTitulo(){
        return titulo;
    }
    public String getAutor(){
        return autor;
    }
}
