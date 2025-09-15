/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sessional1_;

public class Prac6_5 {
    
    public static void main(String [] args){
        System.out.println("All prime numbers between 0 to 100 are:");
        for(int i=1; i<=100; i++){
            int count=0;
            for(int j=1; j<=i; j++){
                if(i%j==0)
                    count++;
            }
            if(count==2)
                System.out.println(i);
        }
    }
}
