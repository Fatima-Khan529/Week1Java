/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sessional1_;
import java.util.Scanner;
public class Prac6_2 {
    
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        int count=0;
        for(int i=1; i<=n; i++){
            if(n%i==0)
                count++;
        }
        if(count==2)
            System.out.println(n+" is a prime number");
        else
            System.out.println(n+" is not a prime number");
    }
}
