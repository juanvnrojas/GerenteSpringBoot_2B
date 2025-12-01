package br.ifpe.funcionarios.model;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class FuncionarioDAO {

    private final JdbcClient jdbcClient;

    public FuncionarioDAO(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Integer create(Gerente gerente) {
        String sql = "INSERT INTO funcionario (nome, idade, email, codigo, cargo, salario, rua, cidade, bonus) " +
                "VALUES (:nome, :idade, :email, :codigo, :cargo, :salario, :rua, :cidade, :bonus)";

        return jdbcClient.sql(sql)
                .param("nome", gerente.getNome())
                .param("idade", gerente.getIdade())
                .param("email", gerente.getEmail())
                .param("codigo", gerente.getCodigo())
                .param("cargo", "Gerente")
                .param("salario", gerente.getSalario())
                .param("rua", gerente.getEndereco().getRua())
                .param("cidade", gerente.getEndereco().getCidade())
                .param("bonus", gerente.getBonus())
                .update();
    }
}