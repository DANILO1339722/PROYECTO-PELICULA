<%@page import="weka.core.converters.ConverterUtils.DataSource"%>
<%@page import="weka.core.Instances"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>PELICULAS SENATI</title>
</head>
<body>
		
	<div>
		<h1>StreamFlix</h1>
		<hr>
		<%
			String ruta= application.getRealPath("/pelicula.arff");
			Instances pelis= DataSource.read(ruta);
			int natributos= pelis.numAttributes();
			int ninstancias= pelis.numInstances();
			//out.print(iris.numAttributes());
			//out.print("<br>");
			//out.print(iris.numInstances());
		%>
		<!-- ITERACIÓN DE ATRIBUTOS EN IRIS -->>
		<table border="1">
			<tr>
				<%
					for(int i=0; i< natributos; i++){
				%>
				<td><%=pelis.attribute(i).name() %></td>
				<%		
					}
				%>
				
				<!-- AGREGAMOS UNA COLUMNA ADICIONAL -->
				<td>MÁS</td>

				
			</tr>

			<!-- ITERACIÓN DE REGISTROS DE IRIS -->
			<%
				for(int i=0; i < ninstancias; i++){
					String genero = pelis.instance(i).toString(0);
					String restriccion = pelis.instance(i).toString(1);
					double calificacion = pelis.instance(i).value(2);
					double duracion = pelis.instance(i).value(3);
					double precio = pelis.instance(i).value(4);

			%>
			
			<tr>
				<td><%= genero %></td>
				<td><%= restriccion %></td>
				<td><%= calificacion %></td>
				<td><%= duracion %></td>
				<td><%= precio %></td>
				
				
				<!-- NUESTRO TARGET -->
				<td><%= pelis.instance(i).toString(natributos - 1) %></td>
				<!-- RELLENAMOS LA COLUMNA ADICIONAL CON UNA RE-DIRECCIÓN -->
				<td>
					<a href="clasificar_peliculas.jsp?
					rest=<%= pelis.instance(i).toString(1) %>
					&
					cali=<%= pelis.instance(i).value(2) %>
					&
					dura=<%= pelis.instance(i).value(3) %>
					&
					prec=<%= pelis.instance(i).value(4) %>
					&
					mira=<%= pelis.instance(i).toString(5) %>
					">VER MÁS</a>
					
					
				</td>
				
			</tr>
			<%		
				}
			%>
		</table>
	</div>


</body>
</html>