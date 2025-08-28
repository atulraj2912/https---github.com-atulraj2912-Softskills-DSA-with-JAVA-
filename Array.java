import java.util.Scanner;
public class Array {
    public static int[] insert(int arr[],int ele,int pos){
        int res[] = new int[arr.length+1];
        for(int i=0;i<pos;i++){
            res[i]=arr[i];
        }
        res[pos]=ele;
        for(int i=pos+1;i<res.length;i++){
            res[i]=arr[i-1];
        }
        return res;
    }

    public static int[] delete(int arr[],int pos){
        int res[] = new int[arr.length-1];
        for(int i=0;i<pos;i++){
            res[i]=arr[i];
        }
        for(int i=pos;i<res.length;i++){
            res[i]=arr[i+1];
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n =sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array elements are:");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        System.out.println("enter the position on which you want to insert the element in an array: ");
        int pos=sc.nextInt();
        System.out.println("enter the element you want to insert: ");
        int ele=sc.nextInt();
        arr=insert(arr,ele,pos);
        System.out.println("Array elements after insertion are:");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println("enter the positon from which you want to delete the ealement:");
        int del=sc.nextInt();
        arr=delete(arr,del);
        System.out.println("Array elements after deletion are:");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}