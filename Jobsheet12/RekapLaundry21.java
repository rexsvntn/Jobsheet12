package Jobsheet12;

import java.util.Scanner;
public class RekapLaundry21 {
    
    static Scanner sc = new Scanner(System.in);
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian (kg) untuk " + layanan[i] + " : ");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(" " + hari[j] + " : ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%15s | %-10s | %-6s | %6s | %-6s | %-6s | %-6s | %-6s\n", "Layanan", "Harga/kg", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%15s | %-8d | %-6d | %-6d | %-6d | %-6d | %-6d | %-6d\n", layanan[i], harga[i], data[i][0], data[i][1], data[i][2], data[i][3], data[i][4], data[i][5]);
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);
        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxBerat) {
                maxBerat = total;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan berat tertinggi : " + layanan[idxMax] + " (" + maxBerat + ") kg");
    }
    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN LAUNDRY ===");
        int totalSemua = 0;
        for (int i = 0; i < layanan.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];
            totalSemua += pendapatan;
            System.out.printf("%-15s (%3d kg) : Rp%,d\n", layanan[i], berat, pendapatan);
        }
        System.out.printf("Total pendapatan 6 hari : Rp%,d\n", totalSemua);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci kering", "Cuci setrika", "Setrika saja", "Express"};
        int [] harga = {6000, 8000, 5000, 12000};
        int[][] data = new int[4][6];

        inputData(data, layanan);
        tampilTabel(data, layanan, harga);
        tampilLayananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk : " + hari[idxSibuk]);

        tampilPendapatan(data, layanan, harga);
    }
}

