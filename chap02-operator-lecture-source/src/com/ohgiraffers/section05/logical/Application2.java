package com.ohgiraffers.section05.logical;

public class Application2 {
    public static void main(String[] args) {

        /* System.out.print("내용") : 출력 후 값이 맞는가? */

        // 1. num이 1 초과, 100 이하의 값이 맞는가?
        int num = 150;
        System.out.println("num이 1 초과, 100 이하의 값이 맞는가? " + (num > 1 && num <= 100));

        // 2. ch가 영어 대문자가 맞는가?
        char ch = 'a';
        System.out.println("ch가 영어 대문자가 맞는가? " + (ch >= 'A' && ch <= 'Z'));

        // 3. ch2가 대소문자 구분 없이 'y'가 맞는가?
        char ch2 = 'x';
        System.out.println("ch2가 대소문자 구분 없이 'y'가 맞는가? " + (ch2 == 'y' || ch2 == 'Y'));

        // 4. ch3가 대소문자 구분 없이 영어 알파벳이 맞는가?
        char ch3 = 'A';
        System.out.println("ch3가 대소문자 구분 없이 영어 알파벳이 맞는가? " + ((ch3 >= 'a' && ch3 <= 'z') || (ch3 >= 'A' && ch3 <= 'Z')));

    }
}
