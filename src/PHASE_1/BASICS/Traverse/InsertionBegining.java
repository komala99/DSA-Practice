package PHASE_1.BASICS.Traverse;

public class InsertionBegining {
    public static void main(String[] args){
        //Insertion at beginning means adding new element at beginning of the data structure.
        //algorithm.
        //start.
        //create original array
        //create new array with originalarray.length+1
        //traverse all elements in original array
        //shift all elements in original array to new array one position right.
        //then add new element at 0 index
        //print the new array
        //stop
         //original array
        int[] numbers = {15, 25, 35, 45, 55};
        //new array
        int[] newArray=new int[numbers.length+1];

        //traverse and shift
        for(int i=numbers.length-1;i>=0;i--){
            newArray[i+1]=numbers[i];
        }
        //add new element at beginning
        newArray[0]=5;

        //print new array
        for(int i = 0;i<newArray.length;i++){
            System.out.println(newArray[i]);
        }
    }
}
