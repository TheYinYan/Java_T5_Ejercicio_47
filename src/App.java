public class App {
    public static void main(String[] args) throws Exception {
        int num = 0;
        boolean correcto = false;
        do {
            num = Integer.parseInt(
                    System.console().readLine("Por favor, introduzca la altura (número impar mayor o igual a 5): "));

            if (num < 5 || (num % 2) == 0)
                System.out.println("La altura introducida no es correcta");
            else
                correcto = true;

        } while (!correcto);

        for (int i = 1; i <= num; i++) {
            System.out.print("M");
            for (int j = 0; j < 4; j++) {
                System.out.print((i == 1 || i == (num / 2+1) || i == num) ? "M" : " ");
            }
            System.out.println("M");
        }
    }
}
