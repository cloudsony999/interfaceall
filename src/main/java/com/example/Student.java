package com.example;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Student
{
    private int roll;
    private String name;
    private String course;
    private double fees;
void display()
{
    IO.println("Roll Number: " + roll+" Name: "+name+" Course: "+course+" Fees: "+fees);
}

}
