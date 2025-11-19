package com.example;

public class Main {
    static void main() {
      //  AdditionImpl a = new AdditionImpl();
        //a.add(1,2);
      //  a.demo();

        Addition add = new AdditionImpl() ;
        add.add(1,2);

        IO.println("-".repeat(50));

        Techno t=new TechnoImpl();

        Student ts[]=t.createStudents();
        t.displayStudents(ts);
        IO.println("-".repeat(50));
        IO.println("total fees is "+t.fees(ts));
        IO.println("-".repeat(50));
        t.allocateDegree(ts);

        TechnoImpl tt=new TechnoImpl();
        tt.see();
        tt.run();

    }
}
