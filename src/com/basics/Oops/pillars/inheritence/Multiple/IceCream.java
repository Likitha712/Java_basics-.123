package com.basics.oops.pillars.inheritance.multiple;

public interface IceCream {
    String icecream1();
}
interface IceCream2{
    String icecream2();
}
interface IceCream3{
    String icecream3();
}
class Icecreams implements IceCream, IceCream2,IceCream3{

    @Override
    public String icecream1() {
        return "Chocolate";
    }

    @Override
    public String icecream2() {
        return "Vanilla";
    }

    @Override
    public String icecream3() {
        return "Butter Scotch ";
    }

    public static void main(String[] args) {
        Icecreams ice = new Icecreams();
        System.out.println( " Customer likes " + ice.icecream1());
        System.out.println( " Customer likes "+ ice.icecream2());
        System.out.println(" Customer likes " + ice.icecream3());
    }
}