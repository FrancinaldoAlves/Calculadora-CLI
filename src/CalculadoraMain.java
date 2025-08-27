public class CalculadoraMain {
    public static int somar(int num1, int num2){
        return num1 + num2;
    }
    public static int subtrair(int num1, int num2){
        return num1 - num2;
    }
    public static int mul(int num1, int num2){
        return num1 * num2;
    }
    public static int div (int num1, int num2){
        return num1 / num2;
    }
    public static int pot (int num1, int num2){
        return (int) Math.pow(num1,num2);
    }

    public static void main(String[] args) {

        String operacao = args[1];
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[2]);

        switch (operacao) {
            case "+" -> {
                int resultado = somar(num1,num2);
                System.out.printf("Resultado da soma: %d\n",resultado);
            }
            case "-" -> {
                int resultado = subtrair(num1,num2);
                System.out.printf("Resultado da subtração: %d\n",resultado);
            }
            case "x" -> {
                int resultado = mul(num1,num2);
                System.out.printf("Resultado da multiplicação: %d\n",resultado);
            }
            case ":" -> {
                int resultado = div(num1,num2);
                System.out.printf("Resultado da divisão: %d\n",resultado);
            }
            case "^" -> {
                int resultado = pot(num1,num2);
                System.out.printf("Resultado da exponenciação: %d\n",resultado);
            }
            default -> System.out.println("Operacao invalida");
        }

        for (int i = 0; i < args.length; i++){
            System.out.println(args[i]);
        }
    }
}
