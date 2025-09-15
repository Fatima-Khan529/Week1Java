/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week66;
import java.util.Scanner;
public class Week66 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to search: ");
        int x=sc.nextInt();
        int n[]={10, 20, 30, 40, 50};
        for(int i=0; i<n.length; i++){
            if(x==n[i])
                System.out.println(i);
        }
    }
}
