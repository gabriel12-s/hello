package javaapplication28;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.List;
import java.util.ArrayList;

public class Persistencia {

    private static final Gson gson = new Gson();

    public static <T> void guardar(String archivo, List<T> lista) {
        try (FileWriter writer = new FileWriter(archivo)) {
            gson.toJson(lista, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <T> List<T> cargar(String archivo, Class<T> clase) {
        try (FileReader reader = new FileReader(archivo)) {
            return gson.fromJson(reader, TypeToken.getParameterized(List.class, clase).getType());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}