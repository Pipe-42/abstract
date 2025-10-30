public abstract class Notificacion implements procesable {
    protected String destinatario;
    protected String mensaje;
    protected boolean datosProcesados;

    public Notificacion(String destinatario, String mensaje) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.datosProcesados = false;
    }


    public abstract void enviar();

    @Override
    public boolean procesarDatos() {
        if (this.mensaje == null || this.mensaje.trim().isEmpty()) {
            System.out.println("Error: El mensaje de la notificación está vacío.");
            this.datosProcesados = false;
            return false;
        }
        this.datosProcesados = true;
        System.out.println("Datos de notificación básicos procesados con éxito.");
        return true;
    }

    public final void prepararYEnviar() {
        if (procesarDatos()) {
            enviar();
            System.out.println("Notificación enviada a: " + this.destinatario);
        } else {
            System.out.println("Fallo en el envío debido a datos no procesados.");
        }
    }
}