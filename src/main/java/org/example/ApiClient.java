package org.example;

import java.net.URL;
import java.net.HttpURLConnection;
import java.io.OutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;


public class ApiClient {

    private final String BASE_URL = "http://98.83.29.187:3000";


    public String login(String username, String password) {
        try {
            URL url = new URL(BASE_URL + "/api/auth/login");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);


            String jsonBody = "{"
                    + "\"username\":\"" + username + "\","
                    + "\"password\":\"" + password + "\""
                    + "}";


            OutputStream os = con.getOutputStream();
            os.write(jsonBody.getBytes());
            os.flush();
            os.close();

            int status = con.getResponseCode();
            System.out.println("Código HTTP login: " + status);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            String responseStr = response.toString();
            System.out.println("Respuesta JSON login:");
            System.out.println(responseStr);


            String token = extraerToken(responseStr);
            System.out.println("accessToken: " + token);

            return token;

        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
            return null;
        }
    }


    private String extraerToken(String json) {
        String clave = "\"accessToken\":\"";
        int inicio = json.indexOf(clave);
        if (inicio == -1) return null;
        inicio += clave.length();
        int fin = json.indexOf("\"", inicio);
        if (fin == -1) return null;
        return json.substring(inicio, fin);
    }

    public void createStudent(String token, String firstName, String lastName, String carnet, String birthDate, boolean isActive) {
        try {
            URL url = new URL(BASE_URL + "/api/students");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestProperty("Authorization", "Bearer " + token.trim());
            con.setDoOutput(true);

            String jsonBody = "{"
                    + "\"firstName\":\"" + firstName + "\","
                    + "\"lastName\":\"" + lastName + "\","
                    + "\"carnet\":\"" + carnet + "\","
                    + "\"birthDate\":\"" + birthDate + "\","
                    + "\"isActive\":" + isActive
                    + "}";

            OutputStream os = con.getOutputStream();
            os.write(jsonBody.getBytes());
            os.flush();
            os.close();

            int status = con.getResponseCode();
            System.out.println("Código HTTP POST: " + status);

            BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            System.out.println("Estudiante creado:");
            System.out.println(response.toString());

        } catch (Exception e) {
            System.out.println("Error creando estudiante: " + e.getMessage());
        }
    }


    public void getAllStudents(String token) {
        try {
            URL url = new URL(BASE_URL + "/api/students");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("GET");
            con.setRequestProperty("Authorization", "Bearer " + token);

            int status = con.getResponseCode();
            System.out.println("Código HTTP GET (all): " + status);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            System.out.println("Listado completo de estudiantes:");
            System.out.println(response.toString());

        } catch (Exception e) {
            System.out.println("Error obteniendo estudiantes: " + e.getMessage());
        }
    }

    public void getStudentById(String token, int id) {
        try {
            URL url = new URL(BASE_URL + "/api/students/" + id);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("GET");
            con.setRequestProperty("Authorization", "Bearer " + token);

            int status = con.getResponseCode();
            System.out.println("Código HTTP GET (por ID): " + status);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            System.out.println("Estudiante con ID " + id + ":");
            System.out.println(response.toString());

        } catch (Exception e) {
            System.out.println("Error obteniendo estudiante por ID: " + e.getMessage());
        }
    }


    public void deleteStudent(String token, int id) {
        try {
            URL url = new URL(BASE_URL + "/api/students/" + id);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("DELETE");
            con.setRequestProperty("Authorization", "Bearer " + token);

            int status = con.getResponseCode();
            System.out.println("Código HTTP DELETE: " + status);

            if (status == 204) {
                System.out.println("Estudiante eliminado correctamente (204 No Content).");
            } else {
                System.out.println("Respuesta del servidor al eliminar:");

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(con.getInputStream())
                );
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                br.close();

                System.out.println(response.toString());
            }

        } catch (Exception e) {
            System.out.println("Error eliminando estudiante: " + e.getMessage());
        }
    }



}