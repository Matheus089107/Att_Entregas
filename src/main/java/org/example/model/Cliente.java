package org.example.model;

public class Cliente {
    private int id;
    private String nome;
    private String CPF_CNPJ;
    private String endereco;
    private String cidade;
    private String estado;

    public Cliente(){
        this.id = id;
        this.nome = nome;
        this.CPF_CNPJ = CPF_CNPJ;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
    }
    public Cliente(String nome, String cpf_cnpj, String endereco, String cidade, String estado){
        this.nome = nome;
        this.CPF_CNPJ = cpf_cnpj;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF_CNPJ() {
        return CPF_CNPJ;
    }

    public void setCPF_CNPJ(String CPF_CNPJ) {
        this.CPF_CNPJ = CPF_CNPJ;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
