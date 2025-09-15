/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sessional1_;
import java.util.Scanner;
public class Prac6_4 {
    
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of Elements in array:");
        int n=sc.nextInt();
        
        System.out.println("Enter the elements: ");
        int a[]=new int[n];
        
        for(int i=0; i<n; i++){
            a[i]=sc.nextInt();
        }
        int max=a[0];
        for(int i=0; i<a.length; i++){
            if(a[i]>max)
                max=a[i];
        }
        System.out.println("maximum element is: "+max);
        int min=a[0];
        for(int i=0; i<a.length; i++){
            if(a[i]<min)
                min=a[i];
        }
        System.out.println("minimum element is: "+min);
    }
}
