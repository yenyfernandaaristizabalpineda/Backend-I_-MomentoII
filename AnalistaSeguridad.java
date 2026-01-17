public class AnalistaSeguridad extends EmpleadoSeguridad implements Monitoreo {

    private String especialidad;

    public AnalistaSeguridad(String nombre, String nivelAcceso, String especialidad) {
        super(nombre, nivelAcceso);
        this.especialidad = especialidad;
    }

    @Override
    public void realizarFuncion() {
        System.out.println(nombre + " analiza amenazas de ciberseguridad.");
    }

    @Override
    public void monitorearSistema() {
        System.out.println(nombre + " esta monitoreando el sistema.");
    }

    @Override
    public void generarReporte(){
        System.out.println(nombre + "generar un reporte de seguridad");
    }

}
