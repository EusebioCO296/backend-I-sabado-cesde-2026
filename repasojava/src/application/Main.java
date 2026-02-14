package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

  static final int CURRENT_YEAR = 2026;
  static List<Integer> agesStudentsList = new ArrayList<>();
  public static void main(String[] args) {
    final String GREETING_MESSAGE = "Saludos estudiantes de Java";
    String [] namesStudents = {"Juan", "Maria", "Pedro", "Antonio", "Luis"};
    int [] birthYears = {1990, 1995, 1991, 1994, 1998};
    showMessage(GREETING_MESSAGE);
    listStudents(namesStudents, fillAgesList(birthYears));
  }

  static void showMessage (String message) {
    System.out.println(message);
  }

  static int calculateAge(int birthYear) {
    return CURRENT_YEAR - birthYear;
  }

  static List<Integer> fillAgesList(int[] birthYears) {
    for (int birthYear : birthYears) {
      int age = calculateAge(birthYear);
      agesStudentsList.add(age);
    }
    return agesStudentsList;
  }

  static void listStudents(String[] namesStudents, List<Integer> agesStudents) {
    System.out.println("Lista de estudiantes:");
    for(int i = 0; i < namesStudents.length; i++) {
      System.out.println(namesStudents[i] + " - Edad: " + agesStudents.get(i));
    }
  }

}
