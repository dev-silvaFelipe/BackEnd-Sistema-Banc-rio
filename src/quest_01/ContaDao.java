package quest_01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ContaDao {
	public void salvarConta(ContaBancaria conta) {
		String sql = "INSERT INTO contas(nome_cliente, num_conta, saldo, tipo_conta, limite_credito) VALUES(?, ?, ?, ?, ?)";
		try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1, conta.getNomeCliente());
			stmt.setInt(2, conta.getNumConta());
			stmt.setDouble(3, conta.getSaldo());
			if(conta instanceof ContaPoupanca) {
				stmt.setString(4, "poupanca");
				stmt.setNull(5, Types.DOUBLE);
			}
			
			else if (conta instanceof ContaEspecial) {
				stmt.setString(4, "especial");
				stmt.setDouble(5, ((ContaEspecial) conta).getLimiteCredito());
				
			}
			else {
				stmt.setString(4, "comum");
				stmt.setNull(5, Types.DOUBLE);
			}
			stmt.executeUpdate();
			System.out.println("Conta salva com sucesso no banco.");
		}catch (SQLException e) {
			e.printStackTrace();
		}
				
	}
	public List<ContaBancaria> listarContas(){
		List<ContaBancaria> contas = new ArrayList<>();
		String sql = "SELECT * FROM contas";
		try(Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery()
				){
			while(rs.next()) {
				String nome = rs.getString("nome_cliente");
				int numero = rs.getInt("num_conta");
				double saldo = rs.getDouble("saldo");
				String tipo = rs.getString("tipo_conta");
				if("poupanca".equalsIgnoreCase(tipo)) {
					contas.add(new ContaPoupanca(nome, numero, saldo));
				}
				else if("especial".equalsIgnoreCase(tipo)){
					double limite = rs.getDouble("limite_credito");
					contas.add(new ContaEspecial(nome,numero,saldo,limite));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return contas;
	}
	public ContaBancaria buscarContaPorNumero(int numero) {
		String sql = "SELECT * FROM contas WHERE num_conta = ?";
		try(Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setInt(1, numero);
			ResultSet rs = stmt.executeQuery();
			
			if(rs.next()) {
				String nome = rs.getString("nome_cliente");
				double saldo = rs.getDouble("saldo");
				String tipo = rs.getString("tipo_conta");
				
				if("poupanca".equalsIgnoreCase(tipo)) {
					return new ContaPoupanca(nome, numero, saldo);
				}else if ("especial".equalsIgnoreCase(tipo)) {
					double limite = rs.getDouble("limite_credito");
					return new ContaEspecial(nome, numero, saldo, limite);
				}else {
					return new ContaBancaria(nome, numero, saldo);
				}
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public void atualizarSaldo(ContaBancaria conta) {
    	String sql = "UPDATE contas SET saldo = ? WHERE num_conta = ?";
    	try(Connection conn = Conexao.conectar();
    		PreparedStatement stmt = conn.prepareStatement(sql)){
    		stmt.setDouble(1, conta.getSaldo());
    		stmt.setInt(2, conta.getNumConta());
    		stmt.executeUpdate();
    	} catch(SQLException e) {
    		e.printStackTrace();
    	}
    }
}
