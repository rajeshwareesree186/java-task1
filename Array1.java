import java.util.Arrays;
import java.util.Scanner;
public class Array1
{
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);


        //print array elements
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter array elements:");

        for(int i =0; i<n ; i++)
        {
            arr[i]= sc.nextInt();  // tc = O(n) , sc = O(n)
        }
        for(int i =0 ; i<n ; i++)
        {
            System.out.println(arr[i]);
        }



        //sum of array elements

        System.out.println("sum of array elements:");

        int arr1 [] = {10,20,30,40};
        int sum = 0;

        for(int i = 0 ; i <arr1.length ; i++) // tc =o(n) , sc = o(1)
        {
            sum = sum +arr1[i];
        }
        System.out.println(sum);


        //Average of elements

        System.out.println("averge of elements:");

        int total = 0;

        for(int i=0 ; i <arr1.length ; i++)
        {
            total =total+ arr1[i];   //tc =o(n) , sc = o(1)
        }

        int avg = total/arr.length;

        System.out.println(avg);


        //count even and odd

        int evencount =0;
        int oddcount =0;

        for(int i =0; i<arr1.length ; i++)
        {
            if(i%2==0)
            {
             evencount++;         //tc =o(n) , sc = o(1)
            }
            else
            {
                oddcount++;
            }
        }
    
        System.out.println("evencount:"+evencount);
        System.out.println("oddcount:"+oddcount);


        //largest

        int largest=arr1[0];

        for(int i =1 ; i < arr1.length ; i++)
        {
            if(arr[i]>largest)                 //tc =o(n) , sc = o(1)
                largest = arr[i];
        }
        System.out.println("largest:"+largest);


        //smallest

        int smallest = arr[0];

        for(int i =1 ; i < arr1.length ; i++)
        {
            if(arr[i]<smallest)                 //tc =o(n) , sc = o(1)
                smallest = arr[i];
        }

        System.out.println("smallest:"+smallest);



        //search of an element  // linear search

        int target =20;
        for(int i =1 ; i < arr1.length ; i++)
        {

            if(arr1[i]==target)
            {
                System.out.println("element found");
            }
        }

        //count positive, negetive and zeros

        int positive =0;
        int negative =0;
        int zeros = 0;

        for(int i =1 ; i < arr1.length ; i++)
        {
            if(arr[i]>0)
            {
                positive ++;
            }
            else if(arr[i]<0)
            {
                negative ++;
            }
            else
            {
                zeros++;
            }
        }
        System.out.println("positive count:"+ positive);
        System.out.println("negative count:"+ negative);
        System.out.println("zeros count:"+ zeros);


        //reverse array

        System.out.println("reverse array:");
        for(int i =arr.length-1 ; i >0 ; i--)
        {
           System.out.println(arr[i]);

        }

        //copy of array
        System.out.println("copy of an array:");
        int [] copy = Arrays.copyOf(arr1,7);
        System.out.println(Arrays.toString(copy));


    }
}