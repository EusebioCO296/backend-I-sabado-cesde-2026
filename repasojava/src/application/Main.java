package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

  public static final int CURRENT_YEAR = 2026;
  public static void main(String[] args) {
    final String GREETING_MESSAGE = "Saludos estudiantes de Java";
    String [] namesStudents = {"Juan", "Maria", "Pedro", "Antonio", "Luis"};
    String [] birthYears = {"1990", "1995", "1991", "1994", "1998"};
    List<int[]> agesStudents = new ArrayList<>();

    showMessage(GREETING_MESSAGE);

  }

  static void showMessage (String message) {
    System.out.println(message);
  }

  static int calculateAge(int birthYear) {
    return CURRENT_YEAR - birthYear;
  }
}
