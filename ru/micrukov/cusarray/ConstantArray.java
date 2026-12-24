package ru.micrukov.cusarray;
public class ConstantArray<E>{
    private E[] array;

    public ConstantArray(ConstantArray<E> array){
        this.array = array.array.clone();
    }

    @SafeVarargs
    public ConstantArray(E... array){ // Для массивов и через запятую
        this.array = array.clone();
    }

    public ConstantArray(){
        array = (E[]) new Object[0];
    }

    public E elementAt(int i){
        if(i < 0 || i >= array.length){
            throw new Error("Outside of range");
        }
        return this.array[i];
    }

    public void setAt(int i, E value){
        if(i < 0 || i >= array.length){
            throw new Error("Outside of range");
        }
        this.array[i] = value;
    }

    public void setSize(int size){
        array = (E[]) new Object[size];
    }

    public boolean isEmpty(){
        return this.array.length == 0;
    }

    public int size(){
        return this.array.length;
    }

    @Override
    public String toString(){
        if(this.array.length < 1){
            return "[]";
        }
        StringBuilder out = new StringBuilder("["); // Будет много сложений
        out.append(array[0]);
        for(int i = 1; i < this.array.length; i++){
            out.append(", ");
            out.append(array[i]);
        }
        out.append("]");
        return out.toString();
    }

    public E[] toArray(){
        return this.array.clone();
    }
};