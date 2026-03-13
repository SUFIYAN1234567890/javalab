
import java.util.Scanner;
class Exceptionhandling{
  public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  
    System.out.println("Enter the size of array:");
    int size=sc.nextInt();
    int[] arr=new int[size];
    System.out.println("Enter the elements of array size: " +size);
    for(int i=0;i<size;i++)
    {
    arr[i]=sc.nextInt();
    }
    int index;
    System.out.println("Enter the array index:");
    index=sc.nextInt();
    
    try {
    System.out.println("The value of array index is: " + (arr[index]));
    }
    catch(ArrayIndexOutOfBoundsException e){
      System.out.println("Invalid index! please enter index between 0 to n-1");
    }
    catch(Exception e){
      System.out.println("please enter integers only:");
    }
    
    sc.close();
  }
}




