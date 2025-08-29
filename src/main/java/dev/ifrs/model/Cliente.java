package dev.ifrs.model;

import java.util.Date;
import java.util.logging.Logger;

public class Cliente {
    private static final Logger LOGGER = Logger.getLogger(Cliente.class.getName());
    private String nome;
    private String email;
    private int idade;
    private Date cadastro;

    public Cliente(String n, String e, int i) {
        this.nome = n;
        this.email = e;
        this.idade = i;
        cadastro = new Date();
    }

    public boolean valida() {
        if (nome == null || email == null) {
            LOGGER.severe("Dados inválidos");
            return false;
        }
        if (nome.isEmpty()) {
            LOGGER.severe("Nome vazio");
        }
        if (idade < 0 || idade > 200) {
            LOGGER.severe("Idade inválida");
            return false;
        }

        return true;
    }

    public String getEmail() {
        if (email == null) {
            email = "";
        }
        return email.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Cliente c) {
            return this.email != null && this.email.equals(c.getEmail());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return 42;
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Date getCadastro() {
        return cadastro;
    }

    public void setCadastro(Date cadastro) {
        this.cadastro = cadastro;
    }
}
