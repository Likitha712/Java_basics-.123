package com.basics.Oops.pillars.inheritence.Single;

public class Collage {
    static String name = "SNPSU";
    String address;
    int pinCode;

    public Collage(int pinCode, String address) {
        this.pinCode= pinCode;
        this.address = address;
    }
}
class Department extends Collage{
    String block;
    int lecturecount;
    Department(String address,int pinCode,String block,int lecturecount){
        super(pinCode,address);
        this.block = block;
        this.lecturecount = lecturecount;
    }
    void Departmentdetails(){
        System.out.println(block + " " + lecturecount + " " + address + " " + pinCode + " " +Collage.name);
    }

    public static void main(String[] args) {
        Department department  = new Department( "chikkabanavara",570009,"A",30);
        department.Departmentdetails();
        /*
        points to remember:
        ✅ super.something-> variable from parent class
        ☑️super() -> constructor of the parent class
        ❌Don't use super. for constructor
        ℹ️These are important for interviews and vivas

         */

    }
}



