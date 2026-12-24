package ru.micrukov.main;

public class Main {
    public static void main(String[] args) {
        if(args.length == 2){
            try {
                System.out.println("Результат: " + pow(args[0], args[1]));
            } catch (Exception e) {
                System.out.println("Ошибка данных");
            }
        }
        
        Tasks t = new Tasks();
        t.menu();

    }

    public static double pow(String snum1, String snum2){
        int num1 = Integer.parseInt(snum1);
        int num2 = Integer.parseInt(snum2);
        return Math.pow(num1, num2);
    }
}
