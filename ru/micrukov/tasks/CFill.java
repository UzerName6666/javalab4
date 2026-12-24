package ru.micrukov.tasks;

import ru.micrukov.cusarray.ConstantArray;

public class CFill {
    public void fillArray(ConstantArray arr){
        if(arr.size() == 0){
            return;
        }
        if(arr.elementAt(0) instanceof Integer){
            arr.setSize(100);
            for (int i = 0; i < 100; i++){
                arr.setAt(i, (Integer) (i + 1));
            }
            return;
        }
        if(arr.elementAt(0) instanceof String){
            arr.setSize(100);
            for (int i = 0; i < 100; i++){
                arr.setAt(i, String.valueOf(i + 1));
            }
            return;
        }
    }
}
