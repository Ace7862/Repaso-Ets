package videoclub;
public class CPelicula {

    private String titulo;
    private String director;
    private int anio;
    private boolean alquilada;
    private int stock;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director){
        this.director = director;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio){
        this.anio = anio;
    }

    public boolean  getAlquilada() {
        return alquilada;
    }

    public void setAlquiler(boolean  alquilada){
        this.alquilada = alquilada;
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public CPelicula(String titulo, String director, int anio, int stock) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.stock = stock;
        this.alquilada = false;
    }

    public void mostrarInformacion() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Director: " + director);
        System.out.println("Anio: " + anio);
        System.out.println("Stock disponible: " + stock);
        System.out.println("Alquilada: " + alquilada);
    }

    public void alquilar(int cantidad) {
        if (stock > 0) {
            stock = stock - cantidad;
            alquilada = true;
            System.out.println("Pelicula alquilada correctamente.");
        } else {
            System.out.println("No hay unidades disponibles.");
        }
    }

    public void devolver(int cantidad) {
        stock = stock + cantidad;
        alquilada = false;
        System.out.println("Pelicula devuelta correctamente.");
    }
}
