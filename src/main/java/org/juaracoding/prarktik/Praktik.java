package org.juaracoding.prarktik;

import java.util.Scanner;

public class Praktik {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan Kata : ");
        String teks = scanner.nextLine();

        int totalAscii = 0;
        int totalHurufKecil = 0;

        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);
            totalAscii += (int) c;

            if (Character.isLowerCase(c)) {
                totalHurufKecil += (int) c;
            }
        }

        int hasil = (totalHurufKecil != 0) ? (totalAscii % totalHurufKecil) : 0;

        System.out.println(hasil);
    }
}
