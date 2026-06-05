package  videoclub;
public class Main {

    public static void operativa_pelicula(CPelicula pelicula1, int cantidad)
    {
        pelicula1.mostrarInformacion();
        pelicula1.alquilar(cantidad);
        pelicula1.devolver(cantidad);
        pelicula1.mostrarInformacion();       
    }

    public static void main(String[] args) {
        CPelicula pelicula1 = new CPelicula("El viaje", "Ana Torres", 2020, 3);

    operativa_pelicula(pelicula1, 1);

    }
}
