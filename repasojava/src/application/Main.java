package application;

public class Main {
  static final int BIRTH_YEAR = 1996; //constante usada con alcance para todo el método main
  public static void main(String[] args) {
    System.out.println("Hello, World!");
    int number1;
    String chain;
    Boolean masculino;

    number1 = 18;
    chain = "Mariano";
    masculino = true;

    System.out.println("tengo " + number1 + " años de edad");
    System.out.println("Mi nombre es " + chain);
    System.out.println("Soy hombre? " + masculino);

    int currentYear = 2026;
    int birthYear = 1996;
    int calculateAge = currentYear - BIRTH_YEAR;
    System.out.println("Calculated age: " + calculateAge);

    for (int i = 1; i <= 10; i++) {
      System.out.print(i + " ");
    }
  }
}
