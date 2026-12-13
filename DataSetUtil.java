import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ArffSaver;

public class DataSetUtil {

    public void generarDataSet() throws SQLException, IOException {

        ResultSet rs = AccesoDB.cargarRs();

        ArrayList<Attribute> atributos = new ArrayList<Attribute>();

        // Si deseas incluir nombre_pelicula como atributo String, descomenta ambas líneas
        // (tanto aquí como dentro del while).
        // atributos.add(new Attribute("nombre_pelicula", (ArrayList<String>) null));

        ArrayList<String> generos = new ArrayList<String>();
        generos.add("Ciencia ficción");
        generos.add("Terror");
        generos.add("Animación");
        generos.add("Acción");
        generos.add("Romance");
        generos.add("Aventura");
        generos.add("Comedia");
        generos.add("Suspenso");
        generos.add("Drama");
        generos.add("Misterio");
        generos.add("Documental");
        generos.add("Western");
        generos.add("Fantasía");
        generos.add("Musical");
        generos.add("Crimen");
        atributos.add(new Attribute("genero", generos));

        ArrayList<String> restriccionEdad = new ArrayList<String>();
        restriccionEdad.add("-18");
        restriccionEdad.add("+18");
        atributos.add(new Attribute("restriccion_edad", restriccionEdad));

        atributos.add(new Attribute("calificacion_estrellas"));
        atributos.add(new Attribute("duracion_minutos"));
        atributos.add(new Attribute("precio_entrada"));

        ArrayList<String> mirarPelicula = new ArrayList<String>();
        mirarPelicula.add("Si");
        mirarPelicula.add("No");
        atributos.add(new Attribute("mirar_pelicula", mirarPelicula));

        Instances data = new Instances("peliculas", atributos, 0);
        data.setClassIndex(data.numAttributes() - 1);

        Attribute attGenero = data.attribute("genero");
        Attribute attRestriccion = data.attribute("restriccion_edad");
        Attribute attCalificacion = data.attribute("calificacion_estrellas");
        Attribute attDuracion = data.attribute("duracion_minutos");
        Attribute attPrecio = data.attribute("precio_entrada");
        Attribute attMirar = data.attribute("mirar_pelicula");

        while (rs.next()) {
            Instance instance = new DenseInstance(data.numAttributes());
            instance.setDataset(data);

            // Si activas nombre_pelicula:
            // asignarNominalSeguro(instance, data.attribute("nombre_pelicula"), rs.getString("nombre_pelicula"));

            asignarNominalSeguro(instance, attGenero, rs.getString("genero"));
            asignarNominalSeguro(instance, attRestriccion, rs.getString("restriccion_edad"));

            instance.setValue(attCalificacion, rs.getDouble("calificacion_estrellas"));
            instance.setValue(attDuracion, rs.getInt("duracion_minutos"));
            instance.setValue(attPrecio, rs.getDouble("precio_entrada"));

            asignarNominalSeguro(instance, attMirar, rs.getString("mirar_pelicula"));

            data.add(instance);
        }

        ArffSaver saver = new ArffSaver();
        saver.setInstances(data);
        saver.setFile(new File("pelicula.arff"));
        saver.writeBatch();
    }

    private void asignarNominalSeguro(Instance instance, Attribute attr, String valor) {
        if (valor == null) {
            instance.setMissing(attr);
            return;
        }
        String limpio = valor.trim();
        if (attr.indexOfValue(limpio) != -1) {
            instance.setValue(attr, limpio);
        } else {
            System.err.println("Aviso: valor '" + limpio + "' no definido para el atributo '"
                    + attr.name() + "'. Se marcará como faltante (?).");
            instance.setMissing(attr);
        }
    }
}