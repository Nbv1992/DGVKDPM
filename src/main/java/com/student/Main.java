package com.student;

public class Main {

    public static int tinhTongSoDuong(int so1, int so2) {

        int tong = 0;

        int[] numbers = {so1, so2};

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {
                tong += numbers[i];
            } else {
                tong -= 1;
            }
        }

        return tong;
    }

    public static void main(String[] args) {

        int ketQua = tinhTongSoDuong(5, -2);

        System.out.println("Ket qua: " + ketQua);
    }
}
