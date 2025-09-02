public class publicacion {

    protected String titulo;
    protected String autor;

    public publicacion(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void mostrarFicha() {
    System.out.println("El titulo del libro es: " + this.titulo + ", el autor es: " + this.autor);
    
}
