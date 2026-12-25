package PHASE_1.BASICS.Traverse;

import java.util.Arrays;

public class SpecificIndex {
    public static void main(String[] args){
        //Insertion at specific index means inserting particular element at specific index.
        //algorithm.
        //start.
        //first create original array
        //declare and initialize the value we want to add.
        //declare and initialize one variable to store index we want to  new element.
        //create new array with  one extra position .
        // [before that specific index]index 0 and 1 elements copy from original array to new array
        //[after that specific index]from last-index to index 2 shift element one position right.
        //then add new element at specific index
        //print new array
        //stop.
        int[] numbers = {15, 25, 35, 45, 55};

        int[] newArray=new int[numbers.length+1];

        int newElement=30;
        int index=2;

        for(int i=0;i<index;i++){
            newArray[i]=numbers[i];
        }


        for(int i=index;i< numbers.length;i++){
            newArray[i+1]=numbers[i];
        }
        newArray[index]=newElement;

        for(int i=0;i<newArray.length;i++){
            System.out.println(newArray[i]);
        }
    }
}
//time complexity =O(n)
//space complexicity=O(n)[we're considering n is an array original length]