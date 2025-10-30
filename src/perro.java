public class perro extends animal implements interfaz{

    public perro (){
        super();
        setNombre("Perro");
    }
    public void moverse(){
        System.out.println("El perro esta caminan");
    }

    @Override
    public boolean Animales() {
        System.out.println("El perro esta vivo");
        return false;
    }
}