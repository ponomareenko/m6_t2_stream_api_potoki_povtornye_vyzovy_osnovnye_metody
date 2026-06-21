public class Main {
    static void main(String[] args) {
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2); // a = 3
        int b = calc.minus.apply(1,1); // b = 0
        int c = calc.devide.apply(a, b); // тут возникает ошибка из-за деления на ноль a/b = 3/0

        calc.println.accept(c);
    }
}