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
public class EquipamentoSom extends Equipamento {

    private double potenciaWatts;
    private int quantidadeCanais;

    public EquipamentoSom(String descricao, int codigo, double valorDiaria, double potenciaWatts, int quantidadeCanais) throws DadosInvalidosException {
        super(descricao, codigo, valorDiaria);
         if(potenciaWatts <= 0 || quantidadeCanais <= 0){
            throw new DadosInvalidosException("A potencia e canais precisam ser maiores que 0!!");
        }
        this.potenciaWatts = potenciaWatts;
        this.quantidadeCanais = quantidadeCanais;
    }

    public double getPotenciaWatts() {
        return this.potenciaWatts;
    }

    public int getQuantidadeCanais() {
        return this.quantidadeCanais;
    }

    @Override
    public double calcularValor(int dias) {
        return getValorDiaria() * dias;
    }

    @Override
    public String getEspecificacoes() {
        return "Potência: " + this.potenciaWatts + "W - Canais de áudio: " + this.quantidadeCanais;
    }
    
    @Override
    public String getEspecificadorUm() {
        return this.quantidadeCanais + " canais de aúdio";
    }

    @Override
    public String getEspecificadorDois() {
        return "Potência de " + this.potenciaWatts + " W ";
    }
}
