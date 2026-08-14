public class Main {
    public static void main(String[] args) {
        // Personalized exception - example 1
        int stockProducto = 0;
        try {
            boolean stockSuficiente = validarStock(stockProducto);
        }
        catch (ProductoSinExistenciaException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Impresion despues de validar stock");

        // Personalized exception - example 2
        int edad = 16;
        try {
            boolean edadSuficiente = validarEdad(edad);
        }
        catch (MenorEdadException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Impresion despues de validar edad");
    }

    public static boolean validarEdad(int edad){
        if (edad < 18){
            throw new MenorEdadException("El usuario es menor de edad");
        }
        return true;
    }

    public static boolean validarStock(int stockProducto){
        if (stockProducto <= 0){
            throw new ProductoSinExistenciaException("El producto que intenta comprar no tiene stock");
        }
        return true;
    }
}
