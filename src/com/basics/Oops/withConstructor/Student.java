package com.basics.Oops.withConstructor;

public class Student {

        // Instance Variables
        int USN;
        String name;
        int marks;
        String college;
        Student(int USN, String name, int marks,String college){
            this.USN =USN;
            this.name =name;
            this.marks =marks;
            this.college =college;

        }
        void evaluateMarks(){
            if (marks < 45){
                System.out.println(name + " has FAILED");
            }else {
                System.out.println(name + " has PASSED");
            }
        }
        void studentDetails(){
            System.out.println(name +"-"+USN +"-"+marks+"-"+college);
        }
        public static void main(String[] args) {
            // Object Creation Syntax: ClassName Obj = new ClassName
            Student s1 = new Student( 101, "Sahana", 42,"SNPSU");

            Student s2 = new Student(  102,  "Jaya",  60,"SNPSU");
            s1.evaluateMarks();
            s2.evaluateMarks();
            s1.studentDetails();
            s2.studentDetails();
        }
}

