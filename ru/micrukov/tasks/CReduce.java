package ru.micrukov.tasks;

import ru.micrukov.cusarray.ConstantArray;

public class CReduce {
    public Object reduce(ConstantArray<?> arr){
        if(arr.size() == 0){
            return 0;
        }
        if(arr.elementAt(0) instanceof Integer){
            Integer sum = 0;
            for(int i = 0; i < arr.size(); i++){
                sum += (Integer) arr.elementAt(i);
            }
            return sum;
        }
        else if(arr.elementAt(0) instanceof String){
            StringBuilder out = new StringBuilder();
            for(int i = 0; i < arr.size(); i++){
                out.append((String) arr.elementAt(i));
            }
            return out.toString();
        }
        else if(arr.elementAt(0) instanceof ConstantArray){
            if(((ConstantArray)arr.elementAt(0)).size() == 0){
                return 0;
            }
            for(int i = 0; i < arr.size(); i++){
                if(((ConstantArray)arr.elementAt(i)).elementAt(0) instanceof Integer){
                    Integer elem = 0;
                    for(int j = 0; j < arr.size(); j++){
                        elem += (Integer) ((ConstantArray) arr.elementAt(j)).size();
                    }
                    return elem;
                }
            }
            
            return 0;
        }
        return 0;
    }
}
