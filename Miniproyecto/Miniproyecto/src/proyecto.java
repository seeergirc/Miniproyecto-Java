import java.util.Random;
import java.util.Scanner;

public class proyecto {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
         * ¿De qué va el juego? (2 o 3 frases)
         *
         * El juego trata de un naúfrago el cual queda varado en una isla desierta y tiene que tratar de sobrevivir, realizando decisiones que cambiarán el futuro de su vida.
         *
         * ¿Cómo es una partida? ¿Qué decide el jugador?
         *
         * Una partida trata de diferentes situaciones en las cuales el jugador tiene que decidir si quiere o no hacerlas, teniendo en cuanta sus estadísticas y que necesita sobrevivir.
         *
         * ¿Cómo se gana y cómo se pierde?
         *
         * Se gana realizando las decisiones correctas que impiden que tu vida llegue a 0.
         *
         * Se pierde cuando tu vida llega a 0.
         *
         */

        int vida = 100;
        int comida = 100;
        int agua = 100;
        int bayas = generarRandom();


        System.out.println(bayas);
        mostrarStats(vida, comida, agua);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("Escribe si o no");
        String respuesta = sc.nextLine().trim().toLowerCase();
        respuesta = validar(sc, respuesta);

        System.out.println("Escribe 1 o 2");
        String respuestaT = sc.nextLine().trim();

        int respuestaNumero = Integer.parseInt(respuestaT);
        respuestaNumero = validarNumero(sc, respuestaNumero);

        System.out.println("Tu respuesta numérica es: " + respuestaNumero);

        for (int i = 1; i <= bayas; i++) {
            comida += 10;
        }


        if (bayas == 4 || bayas == 1) {
            System.out.println("Te has intoxicado.");
            // Aquí va la prueba de cordura
            vida -= 20;
        } else {
            System.out.println("Has disfrutado las bayas y ya no estas hambriento.");
        }

        mostrarStats(vida, comida, agua);

    }

    public static int generarRandom() {
        Random random = new Random();
        return random.nextInt(1, 5);
    }

    public static void mostrarStats(int vida, int comida, int agua){
        System.out.println("Tu vida actual es: " + vida);
        System.out.println("Tu comida es: " + comida);
        System.out.println("Tu agua es: " + agua);
    }

    public static String validar(Scanner sc, String respuesta){
        while (!respuesta.equals("si") && !respuesta.equals("no")) {
            System.out.println("Respuesta incorrecta. Escribe si o no:");
            respuesta = sc.nextLine();
        }
        return respuesta;
    }

    public static int validarNumero(Scanner sc, int respuesta){
        while (respuesta < 1 || respuesta > 2) {
            System.out.println("Respuesta incorrecta. Escribe 1 o 2:");
            String respuestaT = sc.nextLine();
            respuesta = Integer.parseInt(respuestaT);
        }
        return respuesta;
    }
}
