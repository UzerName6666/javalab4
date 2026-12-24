package ru.micrukov.main;

import ru.micrukov.cusarray.ConstantArray;
import ru.micrukov.tasks.CApply;
import ru.micrukov.tasks.CCollection;
import ru.micrukov.tasks.CFill;
import ru.micrukov.tasks.CFilter;
import ru.micrukov.tasks.CReduce;
import ru.micrukov.util.*;
import ru.micrukov.weapon.Gun;

public class Tasks {
    public void menu(){
        InputManager iout = new InputManager();
        int inputmenu;
        do {
            System.out.println("1 - Заполнение массива"); 
            System.out.println("2 - Функция"); 
            System.out.println("3 - Фильтр"); 
            System.out.println("4 - Сжать"); 
            System.out.println("5 - Коллекция"); 
            System.out.println("6 - Сравнимое"); 
            System.out.print("Выберите задачу (Только демо варианты) (0 для выхода): "); 
            inputmenu = iout.inputInt();
            iout.clearConsole();
            if(inputmenu == 0){
                break;
            }
            int inputmenuadd = 0;
            if(inputmenu != 5){
                do { 
                    System.out.println("1 - Демо"); 
                    System.out.println("2 - Ручной ввод"); 
                    System.out.print("Выберите тип ввода:"); 
                    inputmenuadd = iout.inputInt();
                    if(inputmenuadd != 1 && inputmenuadd != 2){
                        System.out.println("Введите 1 или 2"); 
                        inputmenuadd = 0;
                    }
                } while (inputmenuadd == 0);
            }
            if(inputmenu == 1){
                CFill task1 = new CFill();
                if(inputmenuadd == 1){
                    ConstantArray<String> table1 = new ConstantArray<String>("test");
                    System.out.println("Исходная таблица:");
                    System.out.println(table1);
                    System.out.println("Трансформированная таблица:");
                    task1.fillArray(table1);
                    System.out.println(table1);
                    System.out.println("-".repeat(25));

                    ConstantArray<Integer> table2 = new ConstantArray<Integer>(1);
                    System.out.println("Исходная таблица:");
                    System.out.println(table2);
                    System.out.println("Трансформированная таблица:");
                    task1.fillArray(table2);
                    System.out.println(table2);
                    System.out.println("-".repeat(25));
                }
                else{
                    do {
                        System.out.println("Укажите тип массива"); 
                        System.out.println("1 - Строка"); 
                        System.out.println("2 - Число"); 
                        System.out.print("Выберите тип ввода:");
                        inputmenuadd = iout.inputInt();
                        if(inputmenuadd < 2 && inputmenuadd > 1){
                            System.out.println("Введите 1 или 2"); 
                            inputmenuadd = 0;
                        }
                    } while (inputmenuadd == 0);
                    int size = 0;
                    do { 
                        System.out.print("Введите размер массива: "); 
                        size = iout.inputInt();
                    } while (size < 0);
                    if(inputmenuadd == 1){
                        ConstantArray<String> arr = new ConstantArray<String>("");
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){
                            
                            arr.setAt(i, iout.inputStr());
                        }
                        task1.fillArray(arr);
                        System.out.println("Ответ"); 
                        System.out.println(arr);
                    }
                    else{
                        ConstantArray<Integer> arr = new ConstantArray<Integer>(0);
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){   
                            arr.setAt(i, (Integer)(iout.inputInt()));
                        }
                        task1.fillArray(arr);
                        System.out.println("Ответ"); 
                        System.out.println(arr);
                    }
                }
                
            }
            else if(inputmenu == 2){
                CApply task1 = new CApply();

                if(inputmenuadd == 1){
                    ConstantArray<String> table1 = new ConstantArray<String>("qwerty", "asdfg", "zx");
                    ConstantArray<Integer> table1out = task1.apply(table1);

                    System.out.println("Исходная таблица:");
                    System.out.println(table1);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table1out);
                    System.out.println("-".repeat(25));

                    ConstantArray<Integer> table2 = new ConstantArray<Integer>(1, -3, 7);
                    ConstantArray<Integer> table2out = task1.apply(table2);

                    System.out.println("Исходная таблица:");
                    System.out.println(table2);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table2out);
                    System.out.println("-".repeat(25));

                    ConstantArray<ConstantArray> table3 = new ConstantArray<ConstantArray>(new ConstantArray<Integer>(1, 3), new ConstantArray<Integer>(5, -7, 1));
                    ConstantArray<Integer> table3out = task1.apply(table3);

                    System.out.println("Исходная таблица:");
                    System.out.println(table3);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table3out);
                    System.out.println("-".repeat(25));
                }
                else{
                    do {
                        System.out.println("Укажите тип массива"); 
                        System.out.println("1 - Строка"); 
                        System.out.println("2 - Число"); 
                        System.out.print("Выберите тип ввода:");
                        inputmenuadd = iout.inputInt();
                        if(inputmenuadd < 2 && inputmenuadd > 1){
                            System.out.println("Введите 1 или 2"); 
                            inputmenuadd = 0;
                        }
                    } while (inputmenuadd == 0);
                    int size = 0;
                    do { 
                        System.out.print("Введите размер массива: "); 
                        size = iout.inputInt();
                    } while (size < 0);
                    if(inputmenuadd == 1){
                        ConstantArray<String> arr = new ConstantArray<String>("");
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){
                            arr.setAt(i, iout.inputStr());
                        }
                        System.out.println("Ответ"); 
                        System.out.println(task1.apply(arr));
                    }
                    else{
                        ConstantArray<Integer> arr = new ConstantArray<Integer>(0);
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){ 
                            arr.setAt(i, (Integer)(iout.inputInt()));
                        }
                        System.out.println("Ответ"); 
                        System.out.println(task1.apply(arr));
                    }
                }
                
                
            }
            else if(inputmenu == 3){
                CFilter task1 = new CFilter();
                if(inputmenuadd == 1){
                    ConstantArray<String> table1 = new ConstantArray<String>("qwerty", "asdfg", "zx");
                    ConstantArray<Integer> table1out = task1.filter(table1);

                    System.out.println("Исходная таблица:");
                    System.out.println(table1);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table1out);
                    System.out.println("-".repeat(25));

                    ConstantArray<Integer> table2 = new ConstantArray<Integer>(1, -3, 7);
                    ConstantArray<Integer> table2out = task1.filter(table2);

                    System.out.println("Исходная таблица:");
                    System.out.println(table2);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table2out);
                    System.out.println("-".repeat(25));

                    ConstantArray<ConstantArray> table3 = new ConstantArray<ConstantArray>(new ConstantArray<Integer>(1, 3), new ConstantArray<Integer>(5, -7, 1), new ConstantArray<Integer>(-5, -7, -2));
                    ConstantArray<Integer> table3out = task1.filter(table3);

                    System.out.println("Исходная таблица:");
                    System.out.println(table3);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table3out);
                    System.out.println("-".repeat(25));
                }
                else{
                    do {
                        System.out.println("Укажите тип массива"); 
                        System.out.println("1 - Строка"); 
                        System.out.println("2 - Число"); 
                        System.out.print("Выберите тип ввода:");
                        inputmenuadd = iout.inputInt();
                        if(inputmenuadd < 2 && inputmenuadd > 1){
                            System.out.println("Введите 1 или 2"); 
                            inputmenuadd = 0;
                        }
                    } while (inputmenuadd == 0);
                    int size = 0;
                    do { 
                        System.out.print("Введите размер массива: "); 
                        size = iout.inputInt();
                    } while (size < 0);
                    if(inputmenuadd == 1){
                        ConstantArray<String> arr = new ConstantArray<String>("");
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){
                            arr.setAt(i, iout.inputStr());
                        }
                        System.out.println("Ответ"); 
                        System.out.println(task1.filter(arr));
                    }
                    else{
                        ConstantArray<Integer> arr = new ConstantArray<Integer>(0);
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){ 
                            arr.setAt(i, (Integer)(iout.inputInt()));
                        }
                        System.out.println("Ответ"); 
                        System.out.println(task1.filter(arr));
                    }
                }
            }
            else if(inputmenu == 4){
                CReduce task1 = new CReduce();
                if (inputmenuadd == 1){
                    ConstantArray<String> table1 = new ConstantArray<String>("qwerty", "asdfg", "zx");
                    String table1out = (String) task1.reduce(table1);

                    System.out.println("Исходная таблица:");
                    System.out.println(table1);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table1out);
                    System.out.println("-".repeat(25));

                    ConstantArray<Integer> table2 = new ConstantArray<Integer>(1, -3, 7);
                    Integer table2out = (Integer) task1.reduce(table2);

                    System.out.println("Исходная таблица:");
                    System.out.println(table2);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table2out);
                    System.out.println("-".repeat(25));

                    ConstantArray<ConstantArray<Integer>> table3 = new ConstantArray<ConstantArray<Integer>>(new ConstantArray<Integer>(1, 3), new ConstantArray<Integer>(5, -7, 1), new ConstantArray<Integer>(-5, -7, -2));
                    Integer table3out = (Integer) task1.reduce(table3);

                    System.out.println("Исходная таблица:");
                    System.out.println(table3);
                    System.out.println("Трансформированная таблица:");
                    System.out.println(table3out);
                    System.out.println("-".repeat(25));
                }
                else{
                    do {
                        System.out.println("Укажите тип массива"); 
                        System.out.println("1 - Строка"); 
                        System.out.println("2 - Число"); 
                        System.out.print("Выберите тип ввода:");
                        inputmenuadd = iout.inputInt();
                        if(inputmenuadd < 2 && inputmenuadd > 1){
                            System.out.println("Введите 1 или 2"); 
                            inputmenuadd = 0;
                        }
                    } while (inputmenuadd == 0);
                    int size = 0;
                    do { 
                        System.out.print("Введите размер массива: "); 
                        size = iout.inputInt();
                    } while (size < 0);
                    if(inputmenuadd == 1){
                        ConstantArray<String> arr = new ConstantArray<String>("");
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){
                            arr.setAt(i, iout.inputStr());
                        }
                        System.out.println("Ответ"); 
                        System.out.println((String) task1.reduce(arr));
                    }
                    else{
                        ConstantArray<Integer> arr = new ConstantArray<Integer>(0);
                        arr.setSize(size);
                        System.out.println("Заполните массив значениями"); 
                        for(int i = 0; i < size; i++){ 
                            arr.setAt(i, (Integer)(iout.inputInt()));
                        }
                        System.out.println("Ответ"); 
                        System.out.println((Integer) task1.reduce(arr));
                    }
                }
            }
            else if(inputmenu == 5){
                CCollection task1 = new CCollection();

                ConstantArray<Integer> table2 = new ConstantArray<Integer>(1, -3, 7);
                ConstantArray<ConstantArray<Integer>> table2out = task1.Transform1(table2);

                System.out.println("Исходная таблица:");
                System.out.println(table2);
                System.out.println("Трансформированная таблица:");
                System.out.println(table2out);
                System.out.println("-".repeat(25));

                ConstantArray<String> table1 = new ConstantArray<String>("qwerty", "asdfg", "zx", "as");
                ConstantArray<ConstantArray<String>> table1out = task1.Transform2(table1);

                System.out.println("Исходная таблица:");
                System.out.println(table1);
                System.out.println("Трансформированная таблица:");
                System.out.println(table1out);
                System.out.println("-".repeat(25));

                ConstantArray<String> table3 = new ConstantArray<String>("qwerty", "asdfg", "qwerty", "as");
                ConstantArray<String> table3out = task1.Transform3(table3);

                System.out.println("Исходная таблица:");
                System.out.println(table3);
                System.out.println("Трансформированная таблица:");
                System.out.println(table3out);
                System.out.println("-".repeat(25));

            }
            else if (inputmenu == 6) {
                if(inputmenuadd == 1){
                    Gun g1 = new Gun(15);
                    Gun g2 = new Gun(15);
                    Gun g3 = new Gun(45);
                    System.out.println(g1 + " -> " + g2 + " | " + g1.compare(g2));
                    System.out.println(g2 + " -> " + g3 + " | " + g2.compare(g3));
                }
                else{
                    System.out.print("Введите количество пуль для 1 пу+шки: ");
                    int ammo = iout.inputInt();
                    System.out.print("Введите размер магазина для 1 пушки: ");
                    int mag = iout.inputInt();
                    Gun g1 = new Gun(ammo, mag);
                    System.out.print("Введите количество пуль для 2 пушки: ");
                    ammo = iout.inputInt();
                    System.out.print("Введите размер магазина для 2 пушки: ");
                    mag = iout.inputInt();
                    Gun g2 = new Gun(ammo, mag);
                    System.out.println(g1 + " -> " + g2 + " | " + g1.compare(g2));
                }
            }
            else{
                System.out.print("Введите число в диапоне [0, 0]: ");   
            }
        } while (inputmenu != 0);
    }
}
