import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        String archivo = "frases.txt";

        List<String> frases = Arrays.asList(
                "La práctica hace al maestro.",
                "Java es un lenguaje orientado a objetos.",
                "Aprender programación requiere constancia.",
                "El éxito es la suma de pequeños esfuerzos.");

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))){
            for (String frase: frases){
                writer.write(frase);
                writer.newLine();
            }
            System.out.println("Frases escritas correctamente");
        } catch (IOException e) {
            System.out.println("Error: "+ e.getMessage());
            return;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(archivo))){
            String linea;
            System.out.println("Contenido:");

            while((linea = reader.readLine())!=null){
                System.out.println(linea);
            }
        }catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}