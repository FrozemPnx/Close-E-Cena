/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clientes;

import Excecoes.DadosInvalidosException;

/**
 *
 * @author Marcella
 */
public class Clientes implements java.io.Serializable{
    private Integer id;
    private String nome;
    private String telefone;
    private String email;
    
    public Clientes(){};
    public Clientes(Integer id, String nome, String telefone, String email)throws DadosInvalidosException{
        if(id == null || nome.trim().isEmpty() || telefone.trim().isEmpty() || email == null || email.trim().isEmpty()){
            throw new DadosInvalidosException("Dado inserido vazio\nTente Novamente");
        }
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email; 
    }

    public Integer getIdCliente() {
        return id;
    }

    public void setIdCliente(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
}
