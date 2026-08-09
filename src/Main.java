public class Main {
    public static void main(String[] args) {
        int stockProducto = 0;
        try {
            boolean stockSuficiente = validarStock(stockProducto);
        }
        catch (ProductoSinExistenciaException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Hola despues de validar stop");
    }

    public static boolean validarStock(int stockProducto){
        if (stockProducto <= 0){
            throw new ProductoSinExistenciaException("El producto que intenta comprar no tiene stock");
        }
        return true;
    }
}
