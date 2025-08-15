package Lec3_Exercise;

import java.util.Scanner;
public class bai3
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so nguyen thu nhat: ");
        int a = scanner.nextInt();
        System.out.println("Nhap so nguyen thu hai: ");
        int b =  scanner.nextInt();
        
        int tong = a + b;
        System.out.println("Tong 2 so nguyen: " + tong);
    }       
}
