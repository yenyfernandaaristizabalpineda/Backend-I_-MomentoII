public class Main {

    public static void main(String[] args) {

        EmpleadoSeguridad empleado1 = new AnalistaSeguridad
        ("Laura", "Alto", "Analisis de malware");

        EmpleadoSeguridad empleado2 = new AdministradorRed
        ("Carlos", "Medio");



        empleado1.mostrarInfo();    
        empleado1.realizarFuncion();

        empleado2.mostrarInfo();
        empleado2.realizarFuncion();

        Monitoreo monitoreo = AnalistaSeguridad(
            "Ana", "Alto", "Analista de trafico"
        );

        monitoreo.monitorearSistema();
        monitoreo.generarReporte();
    }
}
