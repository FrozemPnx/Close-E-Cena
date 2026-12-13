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
public class EquipamentoIluminacao extends Equipamento {

    private double potenciaWatts;
    private String tipoIluminacao;

    public EquipamentoIluminacao(String descricao, int codigo, double valorDiaria, double potenciaWatts, String iluminacao) throws DadosInvalidosException {
        super(descricao, codigo, valorDiaria);
        if (potenciaWatts <= 0) {
            throw new DadosInvalidosException("A potencia precisa ser maior que 0!!");
        }
        if (iluminacao == null || !(iluminacao.equalsIgnoreCase("LED") || iluminacao.equalsIgnoreCase("Refletor") || iluminacao.equalsIgnoreCase("Laser"))) {
            throw new DadosInvalidosException("Escolha o tipo: deve ser LED, Refletor ou Laser.");
        }
        this.potenciaWatts = potenciaWatts;
        this.tipoIluminacao = iluminacao;
    }

    public double getPotenciaWatts() {
        return this.potenciaWatts;
    }

    public String getTipoIluminacao() {
        return this.tipoIluminacao;
    }

    @Override
    public double calcularValor(int dias) {
        return getValorDiaria() * dias * 1.10;
    }

    @Override
    public String getEspecificacoes() {
        return "Tipo: " + this.tipoIluminacao + " - Potência: " + this.potenciaWatts + "W";
    }

    @Override
    public String getEspecificadorUm() {
        return "Iluminação " + this.tipoIluminacao;
    }

    @Override
    public String getEspecificadorDois() {
        return "Potência de " + this.potenciaWatts + " W ";
    }
}
