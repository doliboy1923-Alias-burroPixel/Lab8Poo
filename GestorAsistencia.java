import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalTime;

public class GestorAsistencia {

    public void procesarIngresos(String archivo) {

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split("\\|");

                String rut = partes[0].replace("Rut:", "").trim();
                String nombre = partes[1].replace("Nombre:", "").trim();
                String horaTexto = partes[2]
                        .replace("Hora de ingreso:", "")
                        .trim();

                Funcionario funcionario =
                        new Funcionario(rut, nombre, horaTexto);

                verificarAtraso(funcionario);
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }

    public void procesarSalidas(String archivo) {

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split("\\|");

                String rut = partes[0].replace("Rut:", "").trim();
                String nombre = partes[1].replace("Nombre:", "").trim();
                String horaTexto = partes[2]
                        .replace("Hora de salida:", "")
                        .trim();

                Funcionario funcionario =
                        new Funcionario(rut, nombre, horaTexto);

                verificarHorasExtra(funcionario);
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }

    private void verificarAtraso(Funcionario funcionario) {

        LocalTime horaIngreso =
                LocalTime.parse(funcionario.getHora());

        LocalTime horaLimite =
                LocalTime.of(8, 30);

        if (horaIngreso.isAfter(horaLimite)) {

            System.out.println(
                    funcionario.getRut()
                            + " | "
                            + funcionario.getNombre()
                            + " | "
                            + funcionario.getHora()
                            + " [ATRASO]"
            );

        } else {

            System.out.println(
                    funcionario.getRut()
                            + " | "
                            + funcionario.getNombre()
                            + " | "
                            + funcionario.getHora()
            );
        }
    }

    private void verificarHorasExtra(Funcionario funcionario) {

        LocalTime horaSalida =
                LocalTime.parse(funcionario.getHora());

        LocalTime horaLimite =
                LocalTime.of(17, 0);

        if (horaSalida.isAfter(horaLimite)) {

            Duration diferencia =
                    Duration.between(horaLimite, horaSalida);

            long horas = diferencia.toHours();
            long minutos = diferencia.toMinutes() % 60;

            System.out.println(
                    funcionario.getRut()
                            + " | "
                            + funcionario.getNombre()
                            + " | "
                            + funcionario.getHora()
                            + " [TIEMPO EXTRA: "
                            + horas + "h "
                            + minutos + "m]"
            );

        } else {

            System.out.println(
                    funcionario.getRut()
                            + " | "
                            + funcionario.getNombre()
                            + " | "
                            + funcionario.getHora()
            );
        }
    }
}