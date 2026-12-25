package PHASE_1.BASICS.Traverse;

public class Problem2 {
    public static void main(String[] args){
        //original array
        int[] numbers = {12, 24, 36, 48, 60, 72};

        int newElement = 30;
        int index = 2;
        //new array with one extra position
        int[] array=new int[numbers.length+1];

        //before that specific index
        //copies all elements from original array to new array
        //starts from index 0 and ends at index 1
        //when i, become 2 condition becomes false
        for(int i=0;i<index;i++){
            array[i]=numbers[i];
        }
        //after copying
        //the new array is [12,24,0,0,0,0,0]

        //this loop shifts elements of original array to new array one position right.
        //i starts from index 2 and ends at i<numbers.length
        for(int i=index;i<numbers.length;i++){
            array[i+1]=numbers[i];
        }
        //after this loop new array
       // [12,24,0,36, 48, 60, 72]

        //add this ti index 2
        array[index]=newElement;
//print new array

        for(int i=0;i<array.length;i++){
            System.out.println(array[i]);
        }
    }
}
