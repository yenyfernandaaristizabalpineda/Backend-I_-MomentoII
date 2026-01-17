public class AdministradorRed extends EmpleadoSeguridad {

    public AdministradorRed(String nombre, String nivelAcceso) {
        super(nombre, nivelAcceso);
    }

    @Override
    public void realizarFuncion() {
        System.out.println(nombre + " administra la red y servidores.");
    }
}
