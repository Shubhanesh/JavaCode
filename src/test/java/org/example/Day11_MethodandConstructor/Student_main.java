package org.example.Day11_MethodandConstructor;

public class Student_main {
    public static void main(String[] args) {
        //Student st =new Student();

        // Access variable
        //1) using object reference variable
       // st.sid=123;
       // st.sname="Radha";
       // st.sgrade='A';
       // st.studentPrintingdata();

        // 2) Using method
       // st.setStudentdata(123,"Ram",'A');
       // st.studentPrintingdata();

        //3) using constructor

        Student st =new Student(121,"rajesh",'B');
        st.studentPrintingdata();



    }

}