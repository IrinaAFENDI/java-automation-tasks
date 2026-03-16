package com.example;
import java.util.*;

public class SecondMaxFinder {
    public static void main(String[] args) {
        int[] numbers = {};

        int result = findSecondMax(numbers);
        System.out.println("Второе максимальное число: " + result);
        int[] numbers1 ={5};

    }

    public static int findSecondMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("array not be null");
        }
        if (arr.length <2) {
            throw new IllegalArgumentException( "array is <2 , it was > 2 elements");
        }

        List <Integer> list = new ArrayList<>();
        for (int num: arr){
            list.add(num);
        }
        Collections.sort(list);
        List <Integer> unicList = new ArrayList<>(new LinkedHashSet<>(list));

        if (unicList.size()<2) {
            throw new IllegalArgumentException(" array is <2 , it was > 2 elements");
        }
        return  list.get(unicList.size()-2);
    }

}
