public class CálculosNuméricos {

    public static double calcularLogaritmoNeperiano(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("El valor debe ser un número positivo");
        }
        return Math.log(valor);
    }

    public static double calcularRaízCuadrada(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("El valor debe ser un número positivo");
        }
        return Math.sqrt(valor);
    }
}
