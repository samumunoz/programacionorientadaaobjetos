public class EquipoMaratónProgramación {
    String nombreEquipo;
    String universidad;
    String lenguajeProgramación;
    Programador[] programadores;
    int tamañoEquipo;

    public EquipoMaratónProgramación(String nombreEquipo, String universidad, String lenguajeProgramación) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramación = lenguajeProgramación;
        tamañoEquipo = 0;
        programadores = new Programador[3];
    }

    public boolean estáLleno() {
        return tamañoEquipo == programadores.length;
    }

    public void añadir(Programador programador) throws Exception {
        if (estáLleno()) {
            throw new Exception("El equipo está completo. No se pudo agregar programador.");
        }
        programadores[tamañoEquipo] = programador;
        tamañoEquipo++;
    }

    public static void validarCampo(String campo) throws Exception {
        for (int j = 0; j < campo.length(); j++) {
            char c = campo.charAt(j);
            if (Character.isDigit(c)) {
                throw new Exception("El nombre no puede tener dígitos.");
            }
        }
        if (campo.length() > 20) {
            throw new Exception("La longitud no debe ser superior a 20 caracteres.");
        }
    }
}
