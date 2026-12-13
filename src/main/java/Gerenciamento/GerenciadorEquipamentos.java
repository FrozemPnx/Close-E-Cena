/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gerenciamento;

import java.util.ArrayList;
import Equipamentos.*;
import Excecoes.*;

/**
 *
 * @author Khalil
 */
public class GerenciadorEquipamentos implements java.io.Serializable {

    ArrayList<Equipamento> equiLista;

    public GerenciadorEquipamentos() {
        this.equiLista = new ArrayList<>();
    }

    public void cadastrar(Equipamento e) throws CodigoDupInvalidoException {
        for (Equipamento eq : equiLista) {
            if (eq.getCodigo() == e.getCodigo()) {
                throw new CodigoDupInvalidoException("Já existe um equipamento com esse código!!");
            }
        }
        equiLista.add(e);
    }

    public ArrayList<Equipamento> listarTodos() throws ListaEquipamentosVazia {
        if (equiLista.isEmpty()) {
            throw new ListaEquipamentosVazia("A lista está vazia!!");
        }
        return new ArrayList<>(equiLista);
    }

    public Equipamento buscarPorCodigo(int codigo) throws EquipamentoInvalidoException {
        for (Equipamento e : equiLista) {
            if (codigo == e.getCodigo()) {
                return e;
            }
        }
        throw new EquipamentoInvalidoException("Não existe equipamento com esse código!");
    }

    public ArrayList<Equipamento> listarDisponiveis() throws ListaEquipamentosVazia {
        ArrayList<Equipamento> res = new ArrayList<>();
        for (Equipamento e : equiLista) {
            if (e.getDisponivel()) {
                res.add(e);
            }
        }
        if (res.isEmpty()) {
            throw new ListaEquipamentosVazia("Não tem equipamentos disponíveis!");
        }
        return res;
    }

    public void excluir(Equipamento e) throws ExclusaoInvalidaException {
        if (!e.getDisponivel()) {
            throw new ExclusaoInvalidaException("Não é possível excluir: o equipamento está alugado.");
        }
        equiLista.remove(e);
    }
}
