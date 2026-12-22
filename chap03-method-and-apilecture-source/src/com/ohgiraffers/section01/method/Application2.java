package com.ohgiraffers.section01.method;

public class Application2 {
    public static void main(String[] args) {
        System.out.println("main() 호출");
        Application1 application2 = new Application1();
        System.out.println("main() 종료");

        application2.methodA();

    }

    public void methodA(){
        System.out.println();
    }
    public void methodB(){
        System.out.println();
    }
    public void methodC(int age){
        System.out.println();
    }
}
