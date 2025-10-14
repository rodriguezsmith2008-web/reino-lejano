public class sanador extends personaje{
    
    private double cura;

    public sanador(double vida, int nivel, double daño, String arma, double cura){

        super(vida,nivel,daño,arma); 

        this.cura = cura;
        

    }

    @Override
    public void accion() {
        System.out.println("El sanador cura a sus aliados");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("La vida de el sanador es: " + getVida());
        System.out.println("El nivel de el sanador es: " + getNivel());
        System.out.println("El daño de el sanador es: " + getDaño());
        System.out.println("El arma de el sanador es: " + getArma());
        System.out.println("La cura de el sanador es: " + cura);
        System.out.println("-------------------");
    }

    public double getCura() {
        return cura;
    }

    public void setCura(double cura) {
        this.cura = cura;
    }

}
