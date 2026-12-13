/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipamentos;

import Excecoes.DadosInvalidosException;

/**
 *
 * @author Khali
 */
public class EquipamentoProjecao extends Equipamento {

    private double lumens;
    private String resolucao;

    public EquipamentoProjecao(String descricao, int codigo, double valorDiaria, double lumens, String resolucao) throws DadosInvalidosException {
        super(descricao, codigo, valorDiaria);
        if (lumens <= 0) {
            throw new DadosInvalidosException("A qtd de lumens precisa ser maior que 0!!");
        }
        if (resolucao == null || resolucao.equals("") || !(resolucao.equalsIgnoreCase("HD") || resolucao.equalsIgnoreCase("Full HD") || resolucao.equalsIgnoreCase("4K"))) {
            throw new DadosInvalidosException("Escolha o tipo, HD, Full HD ou 4K!");
        }
        this.lumens = lumens;
        this.resolucao = resolucao;
    }

    public double getLumens() {
        return this.lumens;
    }

    public String getResolucao() {
        return this.resolucao;
    }

    @Override
    public double calcularValor(int dias) {
        if (dias >= 5) {
            return getValorDiaria() * dias * 0.9;
        } else {
            return getValorDiaria() * dias;
        }
    }

    @Override
    public String getEspecificacoes() {
        return "Resolução: " + this.resolucao + " - Luminosidade: " + this.lumens + " lm";
    }

    @Override
    public String getEspecificadorUm() {
        return "Resolução " + this.resolucao;
    }

    @Override
    public String getEspecificadorDois() {
        return this.lumens + " lúmens ";
    }
}
