package Lec3_Exercise;

import java.util.Scanner;
public class bai4
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so thu nhat: ");
        double x = scanner.nextDouble();
        System.out.println("Nhap so thu 2: ");
        double y = scanner.nextDouble();
        
        double trungbinh = (x + y)/2;
        System.out.println("Trung binh: " + trungbinh);
    }
  
}