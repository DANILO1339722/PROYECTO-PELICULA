import weka.classifiers.Classifier;
import weka.classifiers.trees.J48;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class Ejecutable {
	public static void main(String[] args) throws Exception {

		DataSetUtil util = new DataSetUtil();
		util.generarDataSet();
		System.out.println("---DATASET CREADO CORRECTAMENTE!!!---");

		// --- CLASIFICACIÓN DE PRUEBA ---
		Instances data = DataSource.read("pelicula.arff");
		data.setClassIndex(data.numAttributes() - 1);

		Classifier model = new J48();
		model.buildClassifier(data);

		Instance muestra = new DenseInstance(data.numAttributes());
		muestra.setDataset(data);

		// 0: genero | 1: restriccion_edad | 2: calificacion_estrellas
		// 3: duracion_minutos | 4: precio_entrada | 5: mirar_pelicula (clase)
		muestra.setValue(0, "Comedia");
		muestra.setValue(1, "-18");
		muestra.setValue(2, 3.5);
		muestra.setValue(3, 123);
		muestra.setValue(4, 20.00);
		muestra.setMissing(data.classIndex());

		double indice = model.classifyInstance(muestra);
		String clase = data.classAttribute().value((int) indice);
		System.out.println("Prediccion mirar_pelicula: " + clase);
		System.out.println(model);
	}
}