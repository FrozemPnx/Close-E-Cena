package Equipamentos;

import Excecoes.AlugarInvalidoException;
import Excecoes.DadosInvalidosException;
import Excecoes.DevolverInvalidoException;

public abstract class Equipamento implements java.io.Serializable{

    //Aqui são os atributos e metódo que a superclasse Equipamento vai passar para suas filhas
    private String descricao;
    private int codigo;
    private double valorDiaria;
    private boolean disponivel;

    public Equipamento(String descricao, int codigo, double valorDiaria) throws DadosInvalidosException {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DadosInvalidosException("Voce nao escreveu nada!");
        }
        if (valorDiaria <= 0) {
            throw new DadosInvalidosException("Voce colocou um valor invalido!!!");
        }
        this.descricao = descricao;
        this.codigo = codigo;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    //Método base pra calcular os valores da locação dos equip
    public abstract double calcularValor(int dias);

    public void alugarEquipamento() throws AlugarInvalidoException {
        if (this.disponivel == false) {
            throw new AlugarInvalidoException("Esse equipamento ja esta alugado!");
        } else {
            this.disponivel = false;
        }
    }

    public void devolverEquipamento() throws DevolverInvalidoException {
        if (this.disponivel == true) {
            throw new DevolverInvalidoException("Esse equipamento nao foi alugado!");
        } else {
            this.disponivel = true;
        }
    }

    public abstract String getEspecificacoes();
    public abstract String getEspecificadorUm();
    public abstract String getEspecificadorDois();
    
    @Override
    public String toString() {
        return "Código: " + this.codigo + " - Descrição: " + this.descricao + " - Diária: " + String.format("R$ %.2f", this.valorDiaria) + " - " + getEspecificacoes() + " - Disponível: " + (this.disponivel ? "Sim" : "Não");
    }

    public String getDescricao() {
        return this.descricao;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public double getValorDiaria() {
        return this.valorDiaria;
    }

    public boolean getDisponivel() {
        return this.disponivel;
    }
    
    
}
