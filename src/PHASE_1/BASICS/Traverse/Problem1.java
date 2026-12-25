package PHASE_1.BASICS.Traverse;

public class Problem1{
    public static void main(String[] args){
        //Array length is fixed.
        //once we created array we can not change array length.
        //To add new element at last to an existing array.
        // algorithm.
        //start.
        //1.craete original array
        //then create new array.
        //traverse original array
        //copy all elements to new array
        //add new element at last
        //print new array
        //stop

        //original array
        int[] numbers = {15, 25, 35, 45};

        //new array
        int[] newArray=new int[numbers.length+1];

        //traverse original array
        for(int i=0;i<numbers.length;i++){
            //copy that original array elements to new array
            newArray[i]=numbers[i];
        }
        //add new element at last
        newArray[numbers.length]=55;

        //print final new array
        for(int i=0;i< newArray.length;i++){
            System.out.println(newArray[i]);
        }
    }
}
