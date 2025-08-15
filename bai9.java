package Lec3_Exercise;

import java.util.Scanner;

public class bai9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap tuoi: ");
        int age = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Nhap ho ten: ");
        String name = scanner.nextLine();

        System.out.println("Tuoi: " + age);
        System.out.println("Ho va ten: " + name);

    }
}
