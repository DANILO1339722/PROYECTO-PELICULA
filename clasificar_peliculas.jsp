<%@page import="weka.core.DenseInstance"%>
<%@page import="weka.core.Instance"%>
<%@page import="weka.classifiers.trees.J48"%>
<%@page import="weka.classifiers.Classifier"%>
<%@page import="weka.core.converters.ConverterUtils.DataSource"%>
<%@page import="weka.core.Instances"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CLASIFICADOR DE PELICULAS</title>
</head>
<body>

	<h1>CLASIFICACIÓN DE LA PELICULA</h1>

	<%
		String gen = request.getParameter("gen"); 
		String rest = request.getParameter("rest"); 
		double cali = Double.parseDouble(request.getParameter("cali"));
		double dura = Double.parseDouble(request.getParameter("dura"));
		double prec = Double.parseDouble(request.getParameter("prec"));
		String miraParam = request.getParameter("mira"); 
	%>

	<ul>
		<% 
			if (gen != null) { 
		%>
			<li>genero: <%= gen %></li>
		<% 
			} 
		%>
		
		<li>restriccion_edad: <%= rest %></li>
		<li>calificacion_estrellas: <%= cali %></li>
		<li>duracion_minutos: <%= dura %></li>
		<li>precio_entrada: <%= prec %></li>
		
		<% if (miraParam != null) { %>
		
			<li>mirar_pelicula (actual): <%= miraParam %></li>
			
		<% 
			} 
		%>
	</ul>

	<%
		String ruta = application.getRealPath("/pelicula.arff");
		Instances pelicula = DataSource.read(ruta);
		pelicula.setClassIndex(pelicula.numAttributes() - 1);

		Classifier model = new J48();
		model.buildClassifier(pelicula);

		Instance muestra = new DenseInstance(pelicula.numAttributes());
		muestra.setDataset(pelicula);

		
		if (gen != null && pelicula.attribute(0).indexOfValue(gen) != -1) {
			muestra.setValue(0, pelicula.attribute(0).indexOfValue(gen));
		} else {
			muestra.setMissing(0);
		}

		
		int idxRest = pelicula.attribute(1).indexOfValue(rest);
		if (idxRest != -1) {
			muestra.setValue(1, idxRest);
		} else {
			muestra.setMissing(1);
		}

		
		muestra.setValue(2, cali);
		muestra.setValue(3, dura);
		muestra.setValue(4, prec);

		
		muestra.setMissing(5);

		double indice = model.classifyInstance(muestra);
		String clase = pelicula.classAttribute().value((int) indice);
	%>

	<hr>
	<h2>PREDICCIÓN DEL MODELO</h2>
	<p><strong>¿MIRAR PELÍCULA?:</strong> <%= clase %></p>
	<pre><%= model %></pre>

</body>
</html>