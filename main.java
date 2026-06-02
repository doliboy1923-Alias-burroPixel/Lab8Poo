public class main {

    public static void main(String[] args) {

        GestorAsistencia gestor =
                new GestorAsistencia();

        System.out.println("=== INGRESOS ===");
        gestor.procesarIngresos(
                "Ingreso_Empleados_Fecha_02_06_2026.txt"
        );

        System.out.println();

        System.out.println("=== SALIDAS ===");
        gestor.procesarSalidas(
                "Salida_Empleados_Fecha_02_06_2026.txt"
        );
    }
}