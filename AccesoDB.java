import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccesoDB {
	public static ResultSet cargarRs() throws SQLException{
		//workstation id=peliculasdnilo.mssql.somee.com;packet size=4096;user id=adriano26_SQLLogin_1;pwd=e3tbu7y7ck;data source=peliculasdnilo.mssql.somee.com;persist security info=False;initial catalog=peliculasdnilo;TrustServerCertificate=True
		//workstation id=peliculasdnilo.mssql.somee.com;packet size=4096;user id=adriano26_SQLLogin_1;pwd=e3tbu7y7ck;data source=peliculasdnilo.mssql.somee.com;persist security info=False;initial catalog=peliculasdnilo;TrustServerCertificate=True
		//workstation id=peliculasdnilo.mssql.somee.com;packet size=4096;user id=adriano26_SQLLogin_1;pwd=e3tbu7y7ck;data source=peliculasdnilo.mssql.somee.com;persist security info=False;initial catalog=peliculasdnilo;TrustServerCertificate=True
		String cadenaSomee="jdbc:sqlserver://peliculasdnilo.mssql.somee.com; DataBase=peliculasdnilo; User=adriano26_SQLLogin_1; Password=e3tbu7y7ck;TrustServerCertificate=True";
		Connection cn= DriverManager.getConnection(cadenaSomee);	
		PreparedStatement ps= cn.prepareStatement("select nombre_pelicula, genero, restriccion_edad, calificacion_estrellas, duracion_minutos, precio_entrada, mirar_pelicula from Peliculas");
		ResultSet rs= ps.executeQuery();	
		return rs;
		
	}
}
