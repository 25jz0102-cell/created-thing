import java.util.Scanner;

/**
 * キーボードから西暦を入力し、その年がサッカーワールドカップの開催年か判定する
 * 
 * @author 25JZ0102 Imai yamato
 * @version 2025/09/29
 */

public class Ex0205WorldCup {
    public static void main(String[] args) {
        int year;
        Scanner scan = new Scanner(System.in);

        System.out.print("西暦を入力 : ");
        year = scan.nextInt();
        if (year <= 1938 || 1950 <= year) {
            if (year >= 1930 && (year - 1930) % 4 == 0) {
                System.out.println(year + "年はサッカーワールドカップ開催年です");
            } else {
                System.out.println(year + "年はサッカーワールドカップはありません");
            }
        } else {
            System.out.println(year + "年はサッカーワールドカップはありません");
        }

        scan.close();
    }
}

/*
 * PS G:\マイドライブ\PGⅡsrc\Ex02> javac Ex0205WorldCup.java
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 1930
 * 1930年はサッカーワールドカップ開催年です
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 1934
 * 1934年はサッカーワールドカップ開催年です
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 1938
 * 1938年はサッカーワールドカップ開催年です
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 1942
 * 1942年はサッカーワールドカップはありません
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 1950
 * 1950年はサッカーワールドカップ開催年です
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 2014
 * 2014年はサッカーワールドカップ開催年です
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 2015
 * 2015年はサッカーワールドカップはありません
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 2017
 * 2017年はサッカーワールドカップはありません
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 2018
 * 2018年はサッカーワールドカップ開催年です
 * PS G:\マイドライブ\PGⅡsrc\Ex02> java Ex0205WorldCup
 * 西暦を入力 : 1926
 * 1926年はサッカーワールドカップはありません
 * PS G:\マイドライブ\PGⅡsrc\Ex02>
 */
