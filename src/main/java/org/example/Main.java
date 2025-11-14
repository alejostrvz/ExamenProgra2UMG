package org.example;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        ApiClient api = new ApiClient();
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== PREGUNTA 1: LOGIN =====");
        System.out.print("Username (ej: user01): ");
        String username = scanner.nextLine();

        System.out.print("Password (ej: pass1234): ");
        String password = scanner.nextLine();

        String accessToken = api.login(username, password);

        if (accessToken != null) {
            System.out.println("Login exitoso. Token guardado en variable accessToken.");
        } else {
            System.out.println("Login fallido.");
        }

        System.out.println("TOKEN EXACTO QUE SE ENVÍA:");
        System.out.println("[" + accessToken + "]");


       System.out.println("\n 2: crear estudiante ");
        api.createStudent(
                accessToken,
                "Alejandro",
                "Estrada",
                "0902416721",
                "2003-07-17",
                true
        );

        System.out.println("\n  3: listar estudiantes ");
        api.getAllStudents(accessToken);

        System.out.println("\n 4: listar por su id ");
        api.getStudentById(accessToken, 8);

        System.out.println("\n 5: eliminar estudiante por su id ");
        api.deleteStudent(accessToken, 8);

        api.getStudentById(accessToken, 8);
    }
}