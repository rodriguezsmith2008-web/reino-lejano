public class arquero extends personaje{
    public arquero(double vida, int nivel, double daño, String arma){

        super(vida,nivel,daño,arma); 

    }

    @Override
    public void accion() {
        System.out.println("El arquero realiza un ataque");
    }


    @Override
    public void mostrarInfo() {
        System.out.println("La vida de el arquero es: " + getVida());
        System.out.println("El nivel de el arquero es: " + getNivel());
        System.out.println("El daño de el arquero es: " + getDaño());
        System.out.println("El arma de el arquero es: " + getArma());
        System.out.println("-------------------");

    }
}
