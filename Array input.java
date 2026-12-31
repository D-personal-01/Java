
import java.util.Scanner;

class ArrayInput {
    public static void main(String args[]){
        int arr[]=new int[5];

        Scanner inp = new Scanner(System.in);

        for(int i=0;i<arr.length;i++){
            System.out.print("Enter ages: ");
            int age = inp.nextInt();
            arr[i]=age;
        }

        System.out.print("Array Elements are: [");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("]");

        inp.close();
    }
}