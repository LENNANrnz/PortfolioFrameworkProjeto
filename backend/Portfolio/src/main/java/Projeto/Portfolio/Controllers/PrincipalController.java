package Projeto.Portfolio.Controllers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Projeto.Portfolio.DTOs.AdressDTO;
import Projeto.Portfolio.DTOs.UserDTO;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PrincipalController {

	private final String URL = "jdbc:mysql://localhost:3306/projetoportfolio?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
	private final String USER = "admin";
	private final String PASS = "admin";

    @PostMapping("/usuarios")
    public String criarUsuario(@RequestBody UserDTO usuario) {
        Connection conn = null;
        PreparedStatement psEndereco = null;
        PreparedStatement psUsuario = null;

        try {
            // Conexão
            conn = DriverManager.getConnection(URL, USER, PASS);
            conn.setAutoCommit(false); // transação manual

            // 1️⃣ Inserir Endereço
            String sqlEndereco = "INSERT INTO endereco (cep, rua, bairro, cidade, estado, numero, complemento) VALUES (?, ?, ?, ?, ?, ?, ?)";
            psEndereco = conn.prepareStatement(sqlEndereco, Statement.RETURN_GENERATED_KEYS);

            AdressDTO e = usuario.getEndereco();
            psEndereco.setString(1, e.getCep());
            psEndereco.setString(2, e.getRua());
            psEndereco.setString(3, e.getBairro());
            psEndereco.setString(4, e.getCidade());
            psEndereco.setString(5, e.getEstado());
            psEndereco.setString(6, e.getNumero());
            psEndereco.setString(7, e.getComplemento());

            psEndereco.executeUpdate();

            ResultSet rs = psEndereco.getGeneratedKeys();
            Long enderecoId = null;
            if (rs.next()) {
                enderecoId = rs.getLong(1);
            }

            // 2️⃣ Inserir Usuário
            String sqlUsuario = "INSERT INTO usuario (nome, sobrenome, email, senha, endereco_id) VALUES (?, ?, ?, ?, ?)";
            psUsuario = conn.prepareStatement(sqlUsuario);
            psUsuario.setString(1, usuario.getNome());
            psUsuario.setString(2, usuario.getSobrenome());
            psUsuario.setString(3, usuario.getEmail());
            psUsuario.setString(4, usuario.getSenha());
            psUsuario.setLong(5, enderecoId);

            psUsuario.executeUpdate();

            conn.commit(); // confirma a transação

            return "Usuário " + usuario.getNome() + " criado com sucesso!";

        } catch (SQLException ex) {
            try {
                if (conn != null) conn.rollback(); // desfaz se erro
            } catch (SQLException e) {
                e.printStackTrace();
            }
            ex.printStackTrace();
            return "Erro ao criar usuário: " + ex.getMessage();
        } finally {
            try {
                if (psEndereco != null) psEndereco.close();
                if (psUsuario != null) psUsuario.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @GetMapping("/teste")
    public String teste() {
        return "API funcionando!";
    }
}
