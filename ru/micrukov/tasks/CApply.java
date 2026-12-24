package ru.micrukov.tasks;

import ru.micrukov.cusarray.ConstantArray;

public class CApply {
    public ConstantArray apply(ConstantArray<?> arr){
        if(arr.size() == 0){
            return null;
        }
        if(arr.elementAt(0) instanceof Integer){
            ConstantArray<Integer> outArray = new ConstantArray<Integer>();
            outArray.setSize(arr.size());
            for(int i = 0; i < arr.size(); i++){
                if((Integer) arr.elementAt(i) < 0){
                    outArray.setAt(i, (Integer) arr.elementAt(i) * -1);
                }
                else{
                    outArray.setAt(i, (Integer) arr.elementAt(i));
                }
            }
            return outArray;
        }
        else if(arr.elementAt(0) instanceof String){
            ConstantArray<Integer> outArray = new ConstantArray<Integer>();
            outArray.setSize(arr.size());
            for(int i = 0; i < arr.size(); i++){
                outArray.setAt(i, ((String) arr.elementAt(i)).length());
            }
            return outArray;
        }
        else if(arr.elementAt(0) instanceof ConstantArray){
            if(((ConstantArray)arr.elementAt(0)).size() == 0){
                return null;
            }
            for(int i = 0; i < arr.size(); i++){
                if(((ConstantArray)arr.elementAt(i)).elementAt(0) instanceof Integer){
                    ConstantArray<Integer> outArray = new ConstantArray<Integer>();
                    outArray.setSize(arr.size());
                    for(int j = 0; j < arr.size(); j++){
                        if(((ConstantArray) arr.elementAt(j)).size() == 0){
                            outArray.setAt(j, 0);
                            continue;
                        }
                        Integer max = (Integer)((ConstantArray) arr.elementAt(j)).elementAt(0);
                        for(int p = 1; p < ((ConstantArray) arr.elementAt(j)).size(); p++){
                            if((Integer)((ConstantArray) arr.elementAt(j)).elementAt(p) > max){
                                max = (Integer)((ConstantArray) arr.elementAt(j)).elementAt(p);
                            }
                        }
                        outArray.setAt(j, max);
                    }
                    return outArray;
                }
            }
            
            return null;
        }
        return null;
    }
}
