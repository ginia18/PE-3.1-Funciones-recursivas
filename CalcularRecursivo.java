public class CalcularRecursivo {

    private static double MONTO_BASE = 55.0;
    private static double MONTO_DEPENDIENTE = 15.0;
    private static double FACTURA_RURAL = 1.15;

    private static double calcularRecursivo(int dependientes, boolean esRural) {
        if (dependientes == 0) {
            return esRural ? MONTO_BASE * FACTURA_RURAL : MONTO_BASE;
        }

        double montoAnterior = calcularRecursivo(dependientes - 1, esRural);
        double adicional = esRural
                ? MONTO_DEPENDIENTE * FACTURA_RURAL
                : MONTO_DEPENDIENTE;

        return montoAnterior + adicional;
    }

    private static double calcularRecursivoError(int dependientes) {
        if (dependientes < -1) {
            return MONTO_BASE;
        }
        return calcularRecursivoError(dependientes) + MONTO_DEPENDIENTE;
    }

    public static void main(String[] args) {

        System.out.println("Caso 1: Zona Urbana $: " + calcularRecursivo(0, false));
        System.out.println("Caso 2: Alddrin Zona Urbana $: " + calcularRecursivo(3, false));
        System.out.println("Caso 3: Salinas Zona Rural $: " + calcularRecursivo(1, true));
        //System.out.println(calcularRecursivoError(3));
    }
}
