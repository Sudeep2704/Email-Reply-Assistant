import java.util.HashMap;

public class second {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int n : arr){
            if(n > largest){
                secondLargest = largest;
                largest = n;
            }
            if(n > secondLargest && n != largest) secondLargest = n;
        }
        System.out.println(secondLargest);
    }
}
