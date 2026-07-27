// CLASE DERIVADA
// Hereda de Producto y aplica la interfaz Descuento.

public class Electronico extends Producto implements Descuento {

    private int garantiaMeses;


    public Electronico(String nombre, double precio, int cantidad, int garantiaMeses) {

        super(nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;

    }


    // Sobrescribe el método abstracto de Producto

    @Override
    public void mostrarInformacion() {

        System.out.println("Producto electrónico");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Valor inventario: $" + calcularValorInventario());

    }



    // Implementa el método de la interfaz Descuento

    @Override
    public double aplicarDescuento() {

        return precio * 0.90;

    }

}
