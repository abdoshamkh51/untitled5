package taskEx3;



public class task3 {

public static void convertToUpperCase(String text) {
                System.out.println(text.toUpperCase());
            }

     public static void main(String[] args) {

                try {
                    convertToUpperCase(null);
                } catch (NullPointerException e) {
                    System.out.println("The string cannot be null.");
                }
            }
        }












