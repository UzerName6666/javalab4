package ru.micrukov.tasks;

import ru.micrukov.cusarray.ConstantArray;

public class CFilter {
    boolean test(Object obj){
        if(obj instanceof Integer){
            if((Integer) obj > 0){
                return true;
            }
            return false;
        }
        else if(obj instanceof String){
            if (((String) obj).length() < 3){
                return false;
            }
            return true;
        }
        for(int i = 0; i < ((ConstantArray<Integer>) obj).size(); i++){
            if(((ConstantArray<Integer>) obj).elementAt(i) > 0){
                return false;
            }
        }
        return true;
    }
    


    public ConstantArray filter(ConstantArray<?> arr){
        if(arr.size() == 0){
            return null;
        }
        int newsize = 0;
        if(arr.elementAt(0) instanceof Integer){
           for(int i = 0; i < arr.size(); i++){
                if(test(arr.elementAt(i))){
                    newsize += 1;
                }
           }
           ConstantArray<Integer> outarray = new ConstantArray<Integer>();
           outarray.setSize(newsize);
           int j = 0;
           for(int i = 0; i < arr.size(); i++){
                if(test(arr.elementAt(i))){
                    outarray.setAt(j, (Integer) arr.elementAt(i));
                    j += 1;
                }
           }
           return outarray;
        }
        else if(arr.elementAt(0) instanceof String){
            for(int i = 0; i < arr.size(); i++){
                if(test(arr.elementAt(i))){
                    newsize += 1;
                }
           }
           ConstantArray<String> outarray = new ConstantArray<String>();
           outarray.setSize(newsize);
           int j = 0;
           for(int i = 0; i < arr.size(); i++){
                if(test(arr.elementAt(i))){
                    outarray.setAt(j, (String) arr.elementAt(i));
                    j += 1;
                }
           }
           return outarray;
        }
        else if(arr.elementAt(0) instanceof ConstantArray){
            if(((ConstantArray)arr.elementAt(0)).size() == 0){
                return null;
            }
            for(int i = 0; i < arr.size(); i++){
                if(((ConstantArray)arr.elementAt(i)).elementAt(0) instanceof Integer){
                   for(int j = 0; j < arr.size(); j++){
                        if(test(arr.elementAt(j))){
                            newsize += 1;
                        }
                    }
                    ConstantArray<ConstantArray<Integer>> outarray = new ConstantArray<ConstantArray<Integer>>();
                    outarray.setSize(newsize);
                    int p = 0;
                    for(int j = 0; j < arr.size(); j++){
                        if(test(arr.elementAt(j))){
                            outarray.setAt(p, (ConstantArray<Integer>) arr.elementAt(j));
                            p += 1;
                        }
                    }
                    return outarray;
                }
            }
            
            return null;
        }
        return null;
    }
}
