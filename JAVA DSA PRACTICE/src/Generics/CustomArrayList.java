package Generics;

import java.util.ArrayList;

public class CustomArrayList<T> {

    private T[] data;
    private static int DEFAULT_SIZE = 10;

    private int size = 0;

    public CustomArrayList() {
        this.data = (T[]) new Object[DEFAULT_SIZE];
    }

    public void add(T number) {
        if (isFull()) {
            resize();
        }
        data[size++] = number;
    }

    public T get(int index) {
        return data[index];
    }

    public boolean isFull() {
        return size == data.length;
    }

    public void resize() {
        T [] temp = (T[]) new Object[size * 2];

        for (int i = 0; i < data.length; i++) {
            temp[i] = data[i];
        }
        data = temp;
    }


    public static void main(String[] args) {
        ArrayList list = new ArrayList();

        CustomArrayList<Character> list1 = new CustomArrayList();

//        list1.add(1);
        list1.add('a');


        // Java Provides all this methods;
//        list.add(45);
//        list.add('a');
//        list.remove(0);
//        list.get(0);
//        list.set(1, 6789);
//        list.size();
//        list.isEmpty();



// code to measure
//        for (int i = 0; i < 1000000; i++) {
//            Math.sqrt(i);
//        }

        long start = System.nanoTime();
        long end = System.nanoTime();
        long timeTaken = end - start;
        System.out.println("Time (nanoseconds): " + timeTaken);
        long start2 = System.nanoTime();
        long end2 = System.nanoTime();
        long timeTaken2 = end2 - start2;
        System.out.println("Time 2:" + timeTaken2);
//        System.out.println("Time (milliseconds): " + timeTaken / 1_000_000);
    }
}
