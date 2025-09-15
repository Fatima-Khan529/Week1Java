/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sessional1_;
import java.util.Scanner;
public class Week6_9 {
    
    public static void fibonacci(int N){
        int first=0;
        int second=1;
        int next;
        
        for(int i=1; i<=N; i++){
            System.out.println(first+" ");
            next=first+second;
            first=second;
            second=next;
        }
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number N: ");
        int N=sc.nextInt();
        System.out.println("The Fibonacci series is: ");
        fibonacci(N);
    }
}
