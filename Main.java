// PROGRAMA PRINCIPAL
// Aquí se demuestra el polimorfismo.
// Un objeto de tipo Producto puede almacenar diferentes tipos de productos.

public class Main {

    public static void main(String[] args) {


        // Arreglo de tipo Producto
        // Guarda objetos de diferentes clases hijas.

        Producto[] inventario = new Producto[3];


        // Creación de objetos usando herencia

        inventario[0] = new Electronico(
                "Laptop Lenovo",
                15000,
                2,
                24
        );


        inventario[1] = new Alimento(
                "Café",
                200,
                10,
                "20/08/2026"
        );


        inventario[2] = new Ropa(
                "Playera deportiva",
                500,
                5,
                "M"
        );



        // Polimorfismo:
        // Cada objeto ejecuta su propia versión de mostrarInformacion()

        for (Producto producto : inventario) {

            producto.mostrarInformacion();

            System.out.println("-----------------------");

        }



        // Uso de la interfaz Descuento

        Descuento productoDescuento = new Electronico(
                "Tablet",
                5000,
                1,
                12
        );


        System.out.println("Precio con descuento: $"
                + productoDescuento.aplicarDescuento());


    }

}