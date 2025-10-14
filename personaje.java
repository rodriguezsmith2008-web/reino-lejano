public class personaje {
    
    private double vida;
    private int nivel;
    private double daño;
    private String arma;


    public personaje (double vida, int nivel, double daño, String arma){

        this.vida = vida;
        this.nivel = nivel;
        this.daño = daño;
        this.arma = arma;
        
    }

    public double getVida() {
        return vida;
    }

    public int getNivel() {
        return nivel;
    }

    public double getDaño() {
        return daño;
    }

    public String getArma() {
        return arma;
    }

    public void setVida(double vida) {
        this.vida = vida;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setDaño(double daño) {
        this.daño = daño;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    public void accion(){

    };

    public void mostrarInfo(){
        
    };



}
