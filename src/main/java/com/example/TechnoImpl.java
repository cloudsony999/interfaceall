package com.example;

public class TechnoImpl extends  Human implements Techno {



    private Student[]ss;

    @Override
    void see() {
        IO.println("Techno Students can see");
    }

    @Override
    void run() {
        IO.println("Techno Students can run");
    }

    @Override
    public Student[] createStudents() {
     ss=new Student[2];
     for(int i=0;i<ss.length;i++) {
         ss[i] = new Student();
         ss[i].setRoll(Integer.parseInt(IO.readln("enter roll:-")));
         ss[i].setName(IO.readln("enter name:-"));
         ss[i].setCourse(IO.readln("enter course:-"));
         ss[i].setFees(Double.parseDouble(IO.readln("enter fees:-")));
     }
     return ss;
    }

    @Override
    public void displayStudents(Student[] s) {
        for (Student s1 : s) {
           s1.display();
        }

    }

    @Override
    public double fees(Student[] s) {
        double sum=0.0;
        for (Student s1 : s) {
            sum+=s1.getFees();
        }
        return sum;
    }

    @Override
    public void allocateDegree(Student[] s) {
        for(Student f1:s) {

            switch (f1.getCourse()) {
                case "BCA":
                    IO.println("BCA GRADUATION REPORT");
                    break;
                    case "BTECH":
                        IO.println("BTECH GRADUATION REPORT");
                        break;
                default:
                    IO.println("ERROR: INVALID COURSE");
            }

        }

    }
}
