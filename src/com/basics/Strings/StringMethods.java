package com.basics.Strings;

public class StringMethods {
    public static void main(String[] args) {
        String str = "Tripillar Solutions";
        System.out.println( "Length:" + str.length());
        System.out.println("Char at index 2:"+ str.charAt(2));
        System.out.println("Char at last index:"+str.charAt(str.length()-1));
        System.out.println("Uppercase:" + str.toUpperCase());
        System.out.println("Lowercase:"+ str.toLowerCase());
        System.out.println("substring:"+ str.substring(0,6));
        System.out.println("Equals(Tripillar Solutions):" + str.equals("Tripillar Solutions"));
        System.out.println("Equals(Case Doesn't Matter):" +str.equalsIgnoreCase("tripillar Solutions"));
        String jumbled = "likitha1IsFrom1ECESec1B";
        //"Likitha, Is, From,ECE,Sec,B";
        String[] words = jumbled.split("1");//remove soace
        System.out.println(words[3]);
        String name = "          Likitha  B            ";
        System.out.println(name.trim());
        //char[]letters = {'M','a','l','l','i','k','a','r','j','u','n'};
        //String word = letters.toString();//
        //Not Correct Only works for Rapper Classes
        //System.out.println(word);
        char[] letter = {'M','a','l','l','i','k','a','r','j','u','n'};
        String word = new String(letter);
        System.out.println(word);
    }
}
