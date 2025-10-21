package Projeto.Portfolio.DTOs;

public class UserDTO {
    private String nome;
    private String sobrenome; // adicionado
    private String email;
    private String senha;
    private AdressDTO endereco; // adicionado

    public UserDTO() {}

    public UserDTO(String nome, String sobrenome, String email, String senha, AdressDTO endereco) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.email = email;
        this.senha = senha;
        this.endereco = endereco;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public AdressDTO getEndereco() { return endereco; }
    public void setEndereco(AdressDTO endereco) { this.endereco = endereco; }
}
