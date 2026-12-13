/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Locacoes;

import Clientes.Clientes;
import Equipamentos.Equipamento;
import Excecoes.*;
import java.util.ArrayList;

/**
 *
 * @author Khalil
 */
public class Locacoes implements java.io.Serializable {

    private Clientes cli;
    private int dias;
    private String estado;
    private ArrayList<Equipamento> equi;

    public Locacoes(Clientes cli, int dias) throws DadosInvalidosException {
        if (cli == null) {
            throw new DadosInvalidosException("A locação precisa de um cliente!!");
        }
        if (dias <= 0) {
            throw new DadosInvalidosException("Os dias precisam ser maiores que 0!");

        }
        this.cli = cli;
        this.dias = dias;
        this.estado = "ativa";
        this.equi = new ArrayList<>();
    }

    public int getDias() {
        return dias;
    }

    public Clientes getCliente() {
        return cli;
    }

    public String getEstado() {
        return estado;
    }

    public double valorTotalLocacao() {
        double valorTotal = 0;
        for (Equipamento e : equi) {
            valorTotal += e.calcularValor(dias);
        }

        return valorTotal;
    }

    public double valorIndividual(int i) {
        return equi.get(i).calcularValor(dias);
    }

    public ArrayList<Equipamento> getEquipamentos() {
        return new ArrayList<>(equi);
    }

    public void adicionarEquipamento(Equipamento e) throws EquipamentoDuplicadoException, AlugarInvalidoException {
        if (equi.contains(e)) {
            throw new EquipamentoDuplicadoException("Esse equipamento já está nessa locação!");
        }
        if (!e.getDisponivel()) {
            throw new AlugarInvalidoException("Esse equipamento já está alugado.");
        }
        equi.add(e);
    }

    public void finalizar() {
        this.estado = "finalizada";
    }

    public double calcularMulta(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0;
        }
        double somaDiarias = 0;
        for (Equipamento e : equi) {
            somaDiarias += e.getValorDiaria();
        }
        return somaDiarias * 0.1 * diasAtraso;
    }

    public Integer qtdEqui() {
        return equi.size();
    }

    public void cancelar() {
        this.estado = "Cancelada";
    }
}
