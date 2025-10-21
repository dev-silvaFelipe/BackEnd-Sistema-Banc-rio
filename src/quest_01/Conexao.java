package quest_01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	public static Connection conectar() {
		try {
			return DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/sistema_bancario", "root", "123456"
					);
				}catch(SQLException e) {
					throw new RuntimeException("erro ao conectar ao banco de dados", e);
				}
	}
}
