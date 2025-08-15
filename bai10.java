package Lec3_Exercise;

import java.util.Scanner;

public class bai10 {
    public static void main(String[] args) {
        Scanner nhap = new Scanner(System.in);
        nhap.useDelimiter(",");
        System.out.println("Nhap danh sach so cach nhau bang dau phay: ");
        int tong = 0;
        while (nhap.hasNextInt()) {
            int so = nhap.nextInt();
            tong += so;
        }
        System.out.println("Tong cac so: " + tong);
        
    }
}
