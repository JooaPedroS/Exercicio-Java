public class Main {

    static int letraA(int a, int b) {
        return (a * 2) + (b / 2);
    }

    static float letraB(int a, float b) {
        return (a * 3) + b;
    }

    static float letraC(float a) {
        return (float) Math.pow(a, 3);
    }

    public static void main(String[] args) {

        int num1 = 1;
        int num2 = 2;
        float num3 = 3.5f;

        // a soma de duas vezes o primeiro com a metade do segundo
        System.out.println(letraA(num1, num2));

        // a soma do terceiro com o primeiro três vezes
        System.out.println(letraB(num1, num3));

        // o cubo do terceiro
        System.out.println(letraC(num3));
    }
}