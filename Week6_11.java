/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week66;
import java.util.Scanner;
public class Week6_11 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        // Input character to find frequency
        System.out.print("Enter the character: ");
        char ch = sc.next().charAt(0);

        // Convert both string and character to lowercase
        s = s.toLowerCase();
        ch = Character.toLowerCase(ch);

        int count = 0;
        int len = s.length();

        // Loop through string
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == ch) {
                count++;
            }
        }
        // Print result
        System.out.println("Frequency of '" + ch + "' = " + count);
    }
}
