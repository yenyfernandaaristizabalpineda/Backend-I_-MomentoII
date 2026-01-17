public abstract class EmpleadoSeguridad {

    protected String nombre;
    protected String nivelAcceso;

    public EmpleadoSeguridad(String nombre, String nivelAcceso) {
        this.nombre = nombre;
        this.nivelAcceso = nivelAcceso;
    }



    public String getNombre() {
        return nombre;
    }

    public String getNivelAcceso() {
        return nivelAcceso;
    }


    public void mostrarInfo(){
        System.out.println( "Hola " + nombre + " su nivel de acceso es: " + nivelAcceso);
    
    }
    public abstract void realizarFuncion();
}
