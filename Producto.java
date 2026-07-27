// CLASE ABSTRACTA
// Contiene los atributos y métodos comunes de todos los productos.

public abstract class Producto {

    protected String nombre;
    protected double precio;
    protected int cantidad;


    // Constructor

    public Producto(String nombre, double precio, int cantidad){

        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;

    }


    // Método abstracto
    // Cada producto tendrá su propia forma de mostrar información.

    public abstract void mostrarInformacion();



    // Método común para todos los productos

    public double calcularValorInventario(){

        return precio * cantidad;

    }

}