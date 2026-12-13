/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gerenciamento;

import Clientes.Clientes;
import Excecoes.*;

import java.util.ArrayList;

/**
 *
 * @author Marcella
 */
public class GerenciadorClientes implements java.io.Serializable {

    private ArrayList<Clientes> cliLista;

    public GerenciadorClientes() {
        this.cliLista = new ArrayList<>();
    }

    public void adicionarClienteLista(Clientes c) {
        cliLista.add(c);
    }

    public Clientes consultarCliente(Integer pos) throws ListaClientesVazia {
        if (cliLista.isEmpty()) {
            throw new ListaClientesVazia("Não há nenhum cliente cadastrado.");
        }
        if (pos >= 0 && pos < cliLista.size()) {
            return cliLista.get(pos);
        }

        return null;
    }

    public Integer qtdClientes() {
        return cliLista.size();
    }

    public Clientes buscarPorId(Integer id) throws DadosInvalidosException {
        for (Clientes c : cliLista) {
            if (c.getIdCliente() == id) {
                return c;
            }
        }
        throw new DadosInvalidosException("Cliente não encontrado");
    }

    public void excluir(Clientes c, GerenciadorLocacoes gl) throws ExclusaoInvalidaException {
        if (gl.temLocacaoAtiva(c)) {
            throw new ExclusaoInvalidaException("Não é possível excluir: o cliente tem locação ativa.");
        }
        cliLista.remove(c);
    }
}
