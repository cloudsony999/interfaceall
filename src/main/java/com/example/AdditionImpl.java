package com.example;

public class AdditionImpl implements Addition {
    @Override
    public void add(int a, int b) {
        IO.println("the sum is "+(a+b));
    }

    void demo()
    {
        IO.println("-----");
    }
}
