import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        personaje personaje1 = null;
        personaje personaje2 = null;
        personaje personaje3 = null;

       
        System.out.println("Crear Personaje 1: \n1. Espadachin\n2. Arquero\n3. Sanador");
        int tipo1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese la vida: ");
        double vida1 = scanner.nextDouble();
        System.out.print("Ingrese el nivel: ");
        int nivel1 = scanner.nextInt();
        System.out.print("Ingrese el daño: ");
        double daño1 = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Ingrese el arma: ");
        String arma1 = scanner.nextLine();

        if (tipo1 == 1) {
            personaje1 = new espadachin(vida1, nivel1, daño1, arma1);
        } else if (tipo1 == 2) {
            personaje1 = new arquero(vida1, nivel1, daño1, arma1);
        } else if (tipo1 == 3) {
            System.out.print("Ingrese la cura: ");
            double cura1 = scanner.nextDouble();
            personaje1 = new sanador(vida1, nivel1, daño1, arma1, cura1);
        }

      
        System.out.println("\nCrear Personaje 2: \n1. Espadachin\n2. Arquero\n3. Sanador");
        int tipo2 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese la vida: ");
        double vida2 = scanner.nextDouble();
        System.out.print("Ingrese el nivel: ");
        int nivel2 = scanner.nextInt();
        System.out.print("Ingrese el daño: ");
        double daño2 = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Ingrese el arma: ");
        String arma2 = scanner.nextLine();

        if (tipo2 == 1) {
            personaje2 = new espadachin(vida2, nivel2, daño2, arma2);
        } else if (tipo2 == 2) {
            personaje2 = new arquero(vida2, nivel2, daño2, arma2);
        } else if (tipo2 == 3) {
            System.out.print("Ingrese la cura: ");
            double cura2 = scanner.nextDouble();
            personaje2 = new sanador(vida2, nivel2, daño2, arma2, cura2);
        }

       
        System.out.println("\nCrear Personaje 3: \n1. Espadachin\n2. Arquero\n3. Sanador");
        int tipo3 = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Ingrese la vida: ");
        double vida3 = scanner.nextDouble();
        System.out.print("Ingrese el nivel: ");
        int nivel3 = scanner.nextInt();
        System.out.print("Ingrese el daño: ");
        double daño3 = scanner.nextDouble();
        scanner.nextLine(); 
        System.out.print("Ingrese el arma: ");
        String arma3 = scanner.nextLine();

        if (tipo3 == 1) {
            personaje3 = new espadachin(vida3, nivel3, daño3, arma3);
        } else if (tipo3 == 2) {
            personaje3 = new arquero(vida3, nivel3, daño3, arma3);
        } else if (tipo3 == 3) {
            System.out.print("Ingrese la cura: ");
            double cura3 = scanner.nextDouble();
            personaje3 = new sanador(vida3, nivel3, daño3, arma3, cura3);
        }

      
        personaje1.accion();
        personaje1.mostrarInfo();

        personaje2.accion();
        personaje2.mostrarInfo();

        personaje3.accion();
        personaje3.mostrarInfo();


        System.out.println("¿Qué personaje sube de nivel?  \n1. Personaje 1 \n2. Personaje 2 \n3. Personaje 3");
        int personajeNivel = scanner.nextInt();

        switch (personajeNivel) {
            case 1:
                personaje1.setNivel(personaje1.getNivel() + 1);
                personaje1.setVida(personaje1.getVida() + 150);
                personaje1.setDaño(personaje1.getDaño() + 40);
                if (personaje1 instanceof sanador) {
                    ((sanador) personaje1).setCura(((sanador) personaje1).getCura() + 300);
                }
                personaje1.mostrarInfo();
                break;

            case 2:
                personaje2.setNivel(personaje2.getNivel() + 1);
                personaje2.setVida(personaje2.getVida() + 150);
                personaje2.setDaño(personaje2.getDaño() + 40);
                if (personaje2 instanceof sanador) {
                    ((sanador) personaje2).setCura(((sanador) personaje2).getCura() + 300);
                }
                personaje2.mostrarInfo();
                break;

            case 3:
                personaje3.setNivel(personaje3.getNivel() + 1);
                personaje3.setVida(personaje3.getVida() + 150);
                personaje3.setDaño(personaje3.getDaño() + 40);
                if (personaje3 instanceof sanador) {
                    ((sanador) personaje3).setCura(((sanador) personaje3).getCura() + 300);
                }
                personaje3.mostrarInfo();
                break;

            default:
                System.out.println("Opción inválida.");
                break;
        }

        scanner.close();
    }
}
