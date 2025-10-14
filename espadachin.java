public class espadachin extends personaje{
    
    public espadachin(double vida, int nivel, double daño, String arma){

        super(vida,nivel,daño,arma); 

    }

    @Override
    public void accion() {
        System.out.println("El espadachin realiza un ataque");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("La vida de el espadachin es: " + getVida());
        System.out.println("El nivel de el espadachin es: " + getNivel());
        System.out.println("El daño de el espadachin es: " + getDaño());
        System.out.println("El arma de el espadachin es: " + getArma());
        System.out.println("-------------------");

    }

}
