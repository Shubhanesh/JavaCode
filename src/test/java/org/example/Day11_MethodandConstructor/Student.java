package org.example.Day11_MethodandConstructor;

public class Student {
    int sid;
    String sname;
    char sgrade;
    void studentPrintingdata(){
        System.out.println(sid+ " " +sname+ " " +sgrade);
    }
    void setStudentdata(int id,String name,char grade) {
        sid = id;
        sname = name;
        sgrade = grade;
    }

        Student(int id,String name ,char grade)
        {
            sid=id;
            sname=name;
            sgrade=grade;
        }

    }

