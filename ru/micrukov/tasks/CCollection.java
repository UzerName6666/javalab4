package ru.micrukov.tasks;

import java.util.function.Function;
import ru.micrukov.cusarray.ConstantArray;

public class CCollection {


    public ConstantArray collection(ConstantArray arr, Function<ConstantArray, Boolean> ins, Function<Object, Integer> funcFilter){
        int max1 = 0;
        int objc = 0;
        for(int i = 0; i < arr.size(); i++){
            ConstantArray<Object> temp = new ConstantArray<Object>();
            temp.setSize(i + 1);
            for(int j = 0; j < i + 1; j++){
                temp.setAt(j, arr.elementAt(j));
            }
            if(ins.apply(temp)){
                objc += 1;
                int newmax = funcFilter.apply(arr.elementAt(i)) + 1;
                if(max1 < newmax){
                    max1 = newmax;
                }
            }
        }
        if(max1 == 0){
            return null;
        }
        if(max1 > 1){
            int[] max2 = new int[max1];
            for(int i = 0; i < max1; i++){
                max2[i] = 0;
            }
            for(int i = 0; i < arr.size(); i++){
                ConstantArray<Object> temp = new ConstantArray<Object>();
                temp.setSize(i + 1);
                for(int j = 0; j < i + 1; j++){
                    temp.setAt(j, arr.elementAt(j));
                }
                if(ins.apply(temp)){
                    int value = funcFilter.apply(arr.elementAt(i));
                    max2[value] += 1;
                }
            }

            ConstantArray<ConstantArray> out = new ConstantArray<ConstantArray>();
            out.setSize(max1);
            for(int i = 0; i < max1; i++){
                out.setAt(i, new ConstantArray<Object>());
                out.elementAt(i).setSize(max2[i]);
                max2[i] = 0;
            }
            for(int i = 0; i < arr.size(); i++){
                ConstantArray<Object> temp = new ConstantArray<Object>();
                temp.setSize(i + 1);
                for(int j = 0; j < i + 1; j++){
                    temp.setAt(j, arr.elementAt(j));
                }
                if(ins.apply(temp)){
                    int value = funcFilter.apply(arr.elementAt(i));
                    out.elementAt(value).setAt(max2[value], arr.elementAt(i));
                    max2[value] += 1;
                }
            }
            return out;
        }
        ConstantArray<Object> out = new ConstantArray<Object>();
        out.setSize(objc);
        int j = 0;
        for(int i = 0; i < arr.size(); i++){
            ConstantArray<Object> temp = new ConstantArray<Object>();
            temp.setSize(i + 1);
                for(int k = 0; k < i + 1; k++){
                    temp.setAt(k, arr.elementAt(k));
                }
            if(ins.apply(temp)){
                out.setAt(j, arr.elementAt(i));
                j++;
            }
        }

        return out;
    }

    public ConstantArray<ConstantArray<Integer>> Transform1(ConstantArray<Integer> arr){
        return collection(arr, x -> true, 
            x -> {
                if((Integer) x > 0){
                    return 0;
                }
                return 1;
            });
    }

    public ConstantArray<ConstantArray<String>> Transform2(ConstantArray<String> arr){
        return collection(arr, x -> true, x -> ((String) x).length());
    }

    public ConstantArray<String> Transform3(ConstantArray<String> arr){
        return collection(arr, x -> {
            for (int i = 0; i < x.size() - 1; i++){
                if(x.elementAt(i).equals(x.elementAt(x.size() - 1))){
                    return false;
                }
            }
            return true;
        }, x -> 0);
    }
}
