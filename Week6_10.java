/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week66;
import java.util.Scanner;
public class Week6_10 {
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements: ");
        int n=sc.nextInt();
        System.out.println("Enter elements");
        int a[]=new int[n];
        
        for(int i=0; i<a.length; i++){
            a[i]=sc.nextInt();
        }
        for(int i=a.length-1; i>=0; i--){
            System.out.print(a[i]+",");
        }
    }
}
