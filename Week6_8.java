/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week66;
import java.util.Scanner;
public class Week6_8 {
    
    public static void main(String[] args){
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
            if(a[i]>max){
                max=a[i];   
            }  
        }
        int seclar=a[0];
        for(int j=1; j<a.length; j++){
            if((a[j]>seclar) && (a[j]<max)){
                seclar=a[j];    
            }
        }
        System.out.println(seclar);
    }
}
