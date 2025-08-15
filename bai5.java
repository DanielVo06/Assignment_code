package Lec3_Exercise;

import java.util.Scanner;
public class bai5
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap gia tri dung/sai: ");
        boolean giaTri = scanner.nextBoolean();
        
        if(giaTri)
        {
            System.out.println("Ban da nhap gia tri: dung");
        }
        else
        {
            System.out.println("Ban da nhap gia tri:  sai");
        }
    }
}