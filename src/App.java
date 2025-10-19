public class App {
    public static void main(String[] args) throws Exception {
        try {
            int num = Integer.parseInt(
                    System.console().readLine("Introduzca un número y le mostraré su tabla de multiplicar: "));
            int i = 0;
            while (i < 11) {
                System.out.printf("%-3d x %3d = %4d%n", num, i, num * i);
                i += 1;
            }
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}