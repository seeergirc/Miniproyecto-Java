import java.util.Random;

public class proyecto {
    static void main(String[] args) {
        /*
         * ¿De qué va el juego? (2 o 3 frases)
         *
         * El juego trata de un naúfrago el cual queda varado en una isla desierta y tiene que tratar de sobrevivir el máximo, creando sus herramientas, consiguiendo comida e intentando no caer en la locura
         *
         * ¿Cómo es una partida?
         *
         * ¿Qué decide el jugador?
         *
         * ¿Qué datos se piden al usuario?
         *
         * ¿Cuáles son enteros, decimales o texto?
         *
         * ¿Qué valores no son válidos?
         *
         * ¿Cómo se gana y cómo se pierde?
         *
         * ¿Cómo y dónde vamos a incluir los requisitos del apartado anterior?
         *
         * ¿Quién hace qué? (Reparto de tareas)
         *
         *
         *
         */

        int vida = 100;
        int comida = 100;
        int agua = 100;


        System.out.println(generarRandom());
        mostrarStats(vida, comida, agua);

        if (vida > 75 && agua >= 75 && comida >= 75){
            System.out.println("Has sobrevivido correctamento");
        } else if (vida > 75 && agua >= 50 && comida >= 75) {
            System.out.println("Has sobrevivido correctamento");
        }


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


}
