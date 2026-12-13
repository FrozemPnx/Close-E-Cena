/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gerenciamento;

import Clientes.Clientes;
import Locacoes.Locacoes;
import java.util.ArrayList;
import Equipamentos.Equipamento;
import Excecoes.*;

/**
 *
 * @author Marcella
 */
public class GerenciadorLocacoes implements java.io.Serializable {

    private ArrayList<Locacoes> locLista;

    public GerenciadorLocacoes() {
        this.locLista = new ArrayList<>();
    }

    public Locacoes verLocacoes(int i) throws HistoricoLocacoesVazio, DadosInvalidosException {
        if (locLista.isEmpty()) {
            throw new HistoricoLocacoesVazio("Não há nenhuma locação cadastrada.");
        }
        if (i < 0 || i >= locLista.size()) {
            throw new DadosInvalidosException("Locação não encontrada!!");
        }
        return locLista.get(i);
    }

    public ArrayList<Locacoes> verPorClientes(Integer id) throws HistoricoLocacoesVazio {
        if (locLista.isEmpty()) {
            throw new HistoricoLocacoesVazio("Não há nenhuma locação cadastrada.");
        }
        ArrayList<Locacoes> res = new ArrayList();
        for (Locacoes ll : locLista) {
            if (ll.getCliente().getIdCliente() == id) {
                res.add(ll);
            }
        }
        if (res.isEmpty()) {
            throw new HistoricoLocacoesVazio("Não há nenhuma locação cadastrada para esse cliente.");
        }

        return res;
    }

    public ArrayList<Locacoes> verLocacoesAtivas() throws HistoricoLocacoesVazio {
        if (locLista.isEmpty()) {
            throw new HistoricoLocacoesVazio("Não há nenhuma locação cadastrada.");
        }
        ArrayList<Locacoes> res = new ArrayList<>();
        for (Locacoes la : locLista) {
            if (la.getEstado().equalsIgnoreCase("ativa")) {
                res.add(la);
            }
        }
        if (res.isEmpty()) {
            throw new HistoricoLocacoesVazio("Não há nenhuma locação ativa nesse momento.");
        }
        return res;
    }

    public Locacoes registrarLocacoes(Clientes cli, int dias, ArrayList<Equipamento> escolhidos) throws DadosInvalidosException, EquipamentoDuplicadoException, AlugarInvalidoException {
        if (escolhidos == null || escolhidos.isEmpty()) {
            throw new DadosInvalidosException("Escolha algum equipamento!");
        }
        Locacoes loc = new Locacoes(cli, dias);

        for (Equipamento e : escolhidos) {
            loc.adicionarEquipamento(e);
        }

        for (Equipamento e : escolhidos) {
            e.alugarEquipamento();
        }
        locLista.add(loc);
        return loc;
    }

    public double registrarDevolucao(Locacoes loc, int diasAtraso) throws DevolverInvalidoException {
        if (!loc.getEstado().equalsIgnoreCase("ativa")) {
            throw new DevolverInvalidoException("Essa locação já foi finalizada!");
        }
        for (Equipamento e : loc.getEquipamentos()) {
            e.devolverEquipamento();
        }
        loc.finalizar();
        return loc.calcularMulta(diasAtraso);
    }

    public int qtdLocacoes() {
        return locLista.size();
    }

    public boolean temLocacaoAtiva(Clientes c) {
        for (Locacoes l : locLista) {
            if (l.getCliente().getIdCliente().equals(c.getIdCliente())
                    && l.getEstado().equalsIgnoreCase("ativa")) {
                return true;
            }
        }
        return false;
    }

    public void cancelarLocacao(Locacoes loc) throws DevolverInvalidoException {
        if (!loc.getEstado().equalsIgnoreCase("ativa")) {
            throw new DevolverInvalidoException("Só é possível cancelar locações ativas.");
        }
        for (Equipamento e : loc.getEquipamentos()) {
            e.devolverEquipamento();
        }
        loc.cancelar();
    }
}
